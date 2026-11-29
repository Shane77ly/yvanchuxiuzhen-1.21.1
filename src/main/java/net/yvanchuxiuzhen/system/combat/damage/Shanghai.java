package net.yvanchuxiuzhen.system.combat.damage;

import java.util.Locale;
import java.util.UUID;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.common.NeoForge;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.attribute.api.EntityAttributes;
import net.yvanchuxiuzhen.system.attribute.api.PlayerAttributes;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.combat.api.ArmorStatEvent;
import net.yvanchuxiuzhen.system.combat.api.DamageCategory;
import net.yvanchuxiuzhen.system.combat.api.DamageImmunityEvent;
import net.yvanchuxiuzhen.system.combat.api.Enchants;
import net.yvanchuxiuzhen.system.combat.api.LethalDamageEvent;
import net.yvanchuxiuzhen.system.combat.api.StatusEffects;
import net.yvanchuxiuzhen.system.particle.api.Particles;
import net.yvanchuxiuzhen.system.relation.api.Relations;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;
import net.yvanchuxiuzhen.system.xiulian.api.KillElement;

/**
 * 灵力与神识伤害的结算（来源 {@code ShanghaiGo}、{@code Zhilingdamage}、{@code Zhilingdefence}），其他系统以
 * {@link Request} 造成这类伤害，来源中经 {@code /shanghai} 命令发起的 209 处调用都对应一次 {@link #deal}。
 *
 * <p>流程：敌友与免伤 → 闪避 → 攻击量（非固定且有来源时按攻击方属性、五行、功法、附魔计算）→ 防御 → 总量
 * （神识类 {@code 攻击 − 防御}，其余 {@code 攻击² / (攻击 + 防御)}）→ 手下留情限制 → 以 {@code linglidamage} 或
 * {@code jinglidamage}（绕过护甲）扣血。已按阶段 4 裁定修正 Q18、Q29 与 Q30。
 */
public final class Shanghai {
    private Shanghai() {
    }

    /**
     * 一次伤害请求。{@code attacker} 为空表示无来源（命令里写“无”）；{@code fixed} 为真时攻击量就是 {@code base}，
     * 不再叠加攻击方的属性；{@code multiplier} 是攻击量的倍率基数。
     */
    public record Request(DamageCategory category, UUID attacker, boolean fixed, double base, double multiplier) {
    }

    public static void deal(ServerLevel level, LivingEntity target, Request request) {
        if (!target.isAlive() || !(target instanceof Mob || target instanceof Player) || !(request.base() > 0)) {
            return;
        }
        Entity attacker = null;
        if (request.attacker() != null) {
            attacker = level.getEntity(request.attacker());
            if (attacker == null) {
                // 来源在这里对空来源读取玩家变量而抛出异常，命令失败，没有伤害。
                return;
            }
            if (friendly(target, attacker)) {
                return;
            }
        }
        // Q30 修正：改为 1–100，消除 dodge == 0 时约 1/101 的无附魔闪避。
        if (Mth.nextInt(target.getRandom(), 1, 100) <= Enchants.armorSum(target, Enchants.key("dodge"))) {
            return;
        }
        DamageCategory category = request.category();
        double damage = request.base();
        if (attacker != null && !request.fixed()) {
            damage = attack(level, target, attacker, request);
        }
        if (!(damage > 0)) {
            return;
        }
        double defence = defence(level, target, category);
        double total = category.isSoul() ? damage - defence : Math.pow(damage, 2) / (damage + defence);
        if (StatusEffects.has(target, StatusEffects.MERCY) && total >= target.getHealth()) {
            total = target.getHealth() - 1;
        }
        if (!(total > 0)) {
            return;
        }
        DamageSource source = CombatDamageTypes.source(level, category.isSoul(), attacker);
        if (target.getHealth() < total) {
            LethalDamageEvent lethal = new LethalDamageEvent(target, total);
            NeoForge.EVENT_BUS.post(lethal);
            if (lethal.survived()) {
                return;
            }
            target.hurt(source, (float) total);
            ServerPlayer player = CombatAttribution.player(source);
            if (player != null) {
                recordKill(player, target, category);
            }
        } else {
            target.hurt(source, (float) total);
        }
    }

    /** 攻击方是否把受击方视为友方；与物理流程对齐（Q30），涉及非玩家实体或空团队时不判为友方。 */
    private static boolean friendly(LivingEntity target, Entity attacker) {
        boolean targetTeam = !Relations.team(target).isEmpty();
        if (attacker instanceof Player) {
            boolean listed = targetTeam && Relations.isFriendly(attacker, target)
                    && (target instanceof Player || !Relations.team(attacker).isEmpty());
            if (target instanceof Player) {
                return listed;
            }
            return listed || immune(target, attacker);
        }
        if (target instanceof Player) {
            // 来源读受击玩家持久化数据里的友方集合与攻击者的玩家变量团队，两者都是空，不会判为友方。
            return false;
        }
        boolean listed = targetTeam && !Relations.team(attacker).isEmpty() && Relations.isFriendly(target, attacker);
        return listed || immune(target, attacker);
    }

    private static boolean immune(LivingEntity target, Entity attacker) {
        DamageImmunityEvent event = new DamageImmunityEvent(target, attacker);
        NeoForge.EVENT_BUS.post(event);
        return event.immune();
    }

    /** {@code Zhilingdamage}：攻击量 = (基础量 + 各项加成) × 倍率 + 功法伤害，附魔暴击再乘。 */
    private static double attack(ServerLevel level, LivingEntity target, Entity attacker, Request request) {
        DamageCategory category = request.category();
        double base = request.base();
        double multiplier = request.multiplier();
        double techniqueDamage = category.element() != null
                ? PlayerAttributes.receivedElementBonus(target, category.element())
                : 0;
        if (attacker instanceof Player player) {
            if (category.isSoul()) {
                base += PlayerAttributes.value(player, Stat.SOUL_ATT);
            } else {
                base = (base + PlayerAttributes.value(player, Stat.MANA_ATT))
                        * (Cultivation.modifier(player, ConstitutionModifier.MANA_ATT_CORRECT_PERCENTAGE) + 1);
            }
            if (category.element() != null) {
                multiplier += PlayerAttributes.elementCoefficient(player, category.element());
                base = (base + Cultivation.modifier(player, category.attackCorrection()))
                        * (Cultivation.modifier(player, category.attackPercentage()) + 1);
            } else if (category == DamageCategory.SOUND) {
                multiplier += Cultivation.modifier(player, ConstitutionModifier.SOUL_ATT_YIN_PERCENTAGE);
            } else if (category == DamageCategory.SOUL) {
                multiplier += Cultivation.modifier(player, ConstitutionModifier.SOUL_ATT_JING_PERCENTAGE);
            }
        } else if (attacker instanceof Mob) {
            base += EntityAttributes.stat(attacker, category.isSoul() ? Stat.SOUL_ATT : Stat.MANA_ATT);
        }
        if (attacker instanceof LivingEntity living) {
            for (String enchantment : category.attackEnchantments()) {
                int enchantLevel = Enchants.mainHand(living, Enchants.key(enchantment));
                if (enchantLevel != 0) {
                    base += Math.pow(enchantLevel, category.attackExponent());
                }
            }
            if (category == DamageCategory.FIRE && StatusEffects.has(target, StatusEffects.POISON_HUODU)) {
                base += (StatusEffects.amplifier(target, StatusEffects.POISON_HUODU) + 1) * 10;
            }
            if (category.family() != null) {
                multiplier += Restraint.adjustment(category.family(), target);
            }
            if (category.isSoul()) {
                base += Math.pow(Enchants.mainHand(living, Enchants.key("soulatt")), 2);
                if (StatusEffects.has(living, StatusEffects.SOUL_DAMAGE_BOOST)) {
                    base += Math.pow(StatusEffects.amplifier(living, StatusEffects.SOUL_DAMAGE_BOOST) + 1, 2);
                }
            } else {
                base += Enchants.mainHand(living, Enchants.key("manaatt")) * 2;
                if (StatusEffects.has(living, StatusEffects.MANA_BOOST)) {
                    base += Math.pow(StatusEffects.amplifier(living, StatusEffects.MANA_BOOST) + 1, 2);
                }
            }
        }
        if (multiplier <= 0) {
            multiplier = 0.1;
        }
        base = base * multiplier + techniqueDamage;
        if (attacker instanceof LivingEntity living) {
            int critical = Enchants.mainHand(living, Enchants.key("critical"));
            if (critical != 0 && Mth.nextInt(target.getRandom(), 0, 100) < critical * 2) {
                level.sendParticles(ParticleTypes.ENCHANTED_HIT, target.getX(), target.getY() + target.getBbHeight() / 2, target.getZ(), 10,
                        target.getBbWidth(), target.getBbHeight(), target.getBbWidth(), 1);
                base *= 1.5 + Enchants.mainHand(living, Enchants.key("criticalatt")) * 0.2;
            }
        }
        return base;
    }

    /**
     * {@code Zhilingdefence}：护甲附魔 + 玩家体质防御修正（Q29）+ 受击方的防御属性与体质百分比 + 护甲炼器数值（Q30 改读 {@code mana_Def}）+ 玄武岩。
     */
    private static double defence(ServerLevel level, LivingEntity target, DamageCategory category) {
        double defence = 0;
        for (DamageCategory.Term term : category.defenseSums()) {
            defence += Enchants.armorSum(target, Enchants.key(term.enchantment())) * term.factor();
        }
        for (String enchantment : category.defenseSquares()) {
            defence += Enchants.armorSquares(target, Enchants.key(enchantment));
        }
        if (category == DamageCategory.THUNDER && StatusEffects.has(target, StatusEffects.THUNDER_RESIST)) {
            defence += Math.pow(StatusEffects.amplifier(target, StatusEffects.THUNDER_RESIST) + 1, 2);
        }
        if (target instanceof Player player && !category.isSoul() && category.defenseCorrection() != null) {
            defence = (defence + Cultivation.modifier(player, category.defenseCorrection()))
                    * (Cultivation.modifier(player, category.defensePercentage()) + 1);
        }
        if (category.isSoul()) {
            if (target instanceof Player player) {
                ConstitutionModifier pctModifier = category == DamageCategory.SOUND
                        ? ConstitutionModifier.SOUL_DEF_YIN_PERCENTAGE : ConstitutionModifier.SOUL_DEF_JING_PERCENTAGE;
                defence = (defence + PlayerAttributes.value(player, Stat.SOUL_DEF))
                        * (Cultivation.modifier(player, pctModifier) + 1);
            } else if (target instanceof Mob) {
                defence += EntityAttributes.stat(target, Stat.SOUL_DEF);
            }
            defence += armorStat(target, "soul_Def");
        } else {
            if (target instanceof Player player) {
                defence = (defence + PlayerAttributes.value(player, Stat.MANA_DEF))
                        * (Cultivation.modifier(player, ConstitutionModifier.MANA_DEF_CORRECT_PERCENTAGE) + 1);
            } else if (target instanceof Mob) {
                defence += EntityAttributes.stat(target, Stat.MANA_DEF);
            }
            defence += armorStat(target, "mana_Def");
            defence += Enchants.armorSquares(target, Enchants.key("manadef"));
        }
        int basalt = Enchants.armorSum(target, Enchants.key("basalt"));
        if (basalt != 0 && Mth.nextInt(target.getRandom(), 1, 100) <= basalt) {
            level.playSound(null, target.getX(), target.getY() + 1, target.getZ(),
                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "basalt")), SoundSource.NEUTRAL, 1, 1);
            level.sendParticles(Particles.type("basaltlizi"), target.getX(), target.getY() + 1, target.getZ(), 10, 1, 1, 1, 0);
            defence += basalt * 2;
        }
        return defence;
    }

    private static double armorStat(LivingEntity entity, String key) {
        ArmorStatEvent event = new ArmorStatEvent(entity, key);
        NeoForge.EVENT_BUS.post(event);
        return event.sum();
    }

    /**
     * 击杀统计：受击方当前生命低于伤害总量时（不等于确实死亡，Q13），攻击方玩家的体质对应五行的击杀数加 1，
     * 击杀积分加受击方的境界层数（玩家）或实体属性 {@link EntityAttributes#level}。只统计金水木火土。
     */
    private static void recordKill(ServerPlayer player, LivingEntity target, DamageCategory category) {
        KillElement element = switch (category) {
            case GOLD -> KillElement.GOLD;
            case WATER -> KillElement.WATER;
            case TREE -> KillElement.TREE;
            case FIRE -> KillElement.FIRE;
            case SOIL -> KillElement.SOIL;
            default -> null;
        };
        if (element == null) {
            return;
        }
        double points = target instanceof ServerPlayer victim
                ? Cultivation.get(victim, CultivationValue.LEVEL_NUMBER)
                : EntityAttributes.level(target);
        Cultivation.recordKillStats(player, element, 1, points);
    }
}
