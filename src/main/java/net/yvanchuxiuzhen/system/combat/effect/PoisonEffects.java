package net.yvanchuxiuzhen.system.combat.effect;

import java.util.List;
import java.util.function.IntUnaryOperator;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Evoker;
import net.minecraft.world.entity.monster.Illusioner;
import net.minecraft.world.entity.monster.Pillager;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.entity.monster.Witch;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.content.ContentTables;
import net.yvanchuxiuzhen.platform.content.EffectBehavior;
import net.yvanchuxiuzhen.system.attribute.api.EntityAttributes;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.combat.api.DamageCategory;
import net.yvanchuxiuzhen.system.combat.api.StatusEffects;
import net.yvanchuxiuzhen.system.combat.damage.Shanghai;
import net.yvanchuxiuzhen.system.combat.data.CombatData;
import net.yvanchuxiuzhen.system.combat.data.CombatEntityState;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;

/**
 * 毒药类状态效果（{@code duyao_01}–{@code duyao_21}）。周期结算只作用于存活的生物和不在创造、旁观模式的玩家；
 * 到达周期后玩家按体质 {@code PoisonLoseEfficacyPercentage} 的概率免疫本周期（只有周期型的伤害类毒药检查），
 * 伤害按体质 {@code PoisonEffectPercentage} 放大，再直接扣减当前生命（不经伤害结算）。
 * 周期计数、累积层数存在实体持久化数据（玩家的累积层数存在体质物品，即 xiulian 的体质键）。
 * {@code duyao_16}、{@code duyao_18} 是标记，等级由伤害结算读取；结束行为随原生属性移除钩子执行。
 */
final class PoisonEffects {
    private PoisonEffects() {
    }

    static void register(ContentTables tables) {
        tables.effectBehavior(StatusEffects.POISON_DUANCHANG, new Periodic(CombatEntityState.TickCounter.POISON_DUANCHANG, amp -> 100) {
            @Override
            double damage(LivingEntity entity, int amplifier) {
                return 4 * (1 + amplifier);
            }
        });
        tables.effectBehavior(StatusEffects.POISON_LUOCHA, new Periodic(CombatEntityState.TickCounter.POISON_LUOCHA, amp -> 200) {
            @Override
            void apply(LivingEntity entity, int amplifier) {
                if (entity instanceof ServerPlayer player) {
                    double soul = Cultivation.get(player, CultivationValue.SOUL) - scale(entity, 100 * (amplifier + 1));
                    Cultivation.set(player, CultivationValue.SOUL, Math.max(soul, 0));
                }
            }
        });
        tables.effectBehavior(StatusEffects.POISON_LEIGONGTENG, new Instant(StatusEffects.POISON_LEIGONGTENG) {
            @Override
            void apply(LivingEntity entity, int amplifier) {
                double damage = scale(entity, 3 * Math.pow(1 + amplifier, 2));
                if (damage != 0) {
                    hurt(entity, damage);
                }
            }
        });
        tables.effectBehavior(StatusEffects.POISON_HEDINGHONG, new Periodic(CombatEntityState.TickCounter.POISON_HEDINGHONG, amp -> 200 - (1 + amp) * 20) {
            @Override
            double damage(LivingEntity entity, int amplifier) {
                return 4;
            }
        });
        tables.effectBehavior(StatusEffects.POISON_ZHANGQI, new Miasma());
        tables.effectBehavior(StatusEffects.POISON_HANXIAOBANBUDIAN, new Step());
        tables.effectBehavior(StatusEffects.POISON_YIRISANGMINGSAN, new DayDeath());
        tables.effectBehavior(StatusEffects.POISON_PISHUANG, new Periodic(CombatEntityState.TickCounter.POISON_PISHUANG, amp -> 20) {
            @Override
            double damage(LivingEntity entity, int amplifier) {
                return 2 * (1 + amplifier);
            }
        });
        tables.effectBehavior(StatusEffects.POISON_FANMUBIE, new MaxHealthDrain());
        tables.effectBehavior(StatusEffects.POISON_FENGDU, new Instant(StatusEffects.POISON_FENGDU) {
            @Override
            void apply(LivingEntity entity, int amplifier) {
                hurt(entity, scale(entity, 4 * (1 + amplifier)));
                entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 20));
                entity.addEffect(new MobEffectInstance(StatusEffects.holder(StatusEffects.TREMOR), 20, 1));
            }
        });
        tables.effectBehavior(StatusEffects.POISON_QINGTENG, new Periodic(CombatEntityState.TickCounter.POISON_QINGTENG, amp -> 20) {
            @Override
            void apply(LivingEntity entity, int amplifier) {
                hurt(entity, scale(entity, 1 + amplifier));
                if (entity instanceof ServerPlayer player) {
                    double power = Cultivation.get(player, CultivationValue.POWER) - (1 + amplifier) * 10;
                    Cultivation.set(player, CultivationValue.POWER, Math.max(power, 0));
                }
            }
        });
        tables.effectBehavior(StatusEffects.POISON_HANDU, new ColdPoison());
        tables.effectBehavior(StatusEffects.POISON_CHILIAN, new Periodic(CombatEntityState.TickCounter.POISON_CHILIAN, amp -> 40) {
            @Override
            double damage(LivingEntity entity, int amplifier) {
                return 4 * (1 + amplifier);
            }
        });
        tables.effectBehavior(StatusEffects.POISON_LAODU, new Periodic(CombatEntityState.TickCounter.POISON_LAODU, amp -> 1200) {
            @Override
            double damage(LivingEntity entity, int amplifier) {
                return 20 * (1 + amplifier);
            }
        });
        tables.effectBehavior(StatusEffects.POISON_SHEWEN, new Periodic(CombatEntityState.TickCounter.POISON_SHEWEN, amp -> 100) {
            @Override
            double damage(LivingEntity entity, int amplifier) {
                return entity.getMaxHealth() * 0.01 * (1 + amplifier);
            }
        });
        tables.effectBehavior(StatusEffects.POISON_BAOZI, new Spore());
        tables.effectBehavior(StatusEffects.POISON_DUEDAN, new EffectBehavior() {
            @Override
            public void started(LivingEntity entity, int amplifier) {
                for (String effect : new String[] {StatusEffects.STUN, StatusEffects.PAIN, StatusEffects.WEAKNESS, StatusEffects.TREMOR}) {
                    entity.addEffect(new MobEffectInstance(StatusEffects.holder(effect), 1200, 2));
                }
            }

            @Override
            public void ended(LivingEntity entity, int amplifier) {
                transformZombie(entity);
            }
        });
        tables.effectBehavior(StatusEffects.POISON_SHIDU, new Corpse());
        tables.effectBehavior(StatusEffects.POISON_MANTUOLUO, new Mandrake());
    }

    /** 毒厄丹移除属性时转换指定生物，先转交装备和设置基础值，再执行原生生成初始化。 */
    private static void transformZombie(LivingEntity entity) {
        if (!(entity instanceof Animal || entity instanceof Villager || entity instanceof Witch
                || entity instanceof Pillager || entity instanceof Vindicator || entity instanceof Evoker
                || entity instanceof Illusioner)) return;
        ServerLevel level = (ServerLevel) entity.level();
        Zombie zombie = new Zombie(EntityType.ZOMBIE, level);
        zombie.moveTo(entity.getX(), entity.getY(), entity.getZ(), level.getRandom().nextFloat() * 360, 0);
        for (EquipmentSlot slot : List.of(EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.HEAD,
                EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET)) {
            zombie.setItemSlot(slot, entity.getItemBySlot(slot));
        }
        zombie.getAttribute(Attributes.MAX_HEALTH).setBaseValue(130);
        zombie.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(6);
        EntityAttributes.setStat(zombie, Stat.ATTACK_DEF, 6);
        EntityAttributes.setStat(zombie, Stat.MANA_DEF, 4);
        EntityAttributes.setStat(zombie, Stat.SOUL_DEF, 10);
        EntityAttributes.setLevel(zombie, 1);
        zombie.finalizeSpawn(level, level.getCurrentDifficultyAt(zombie.blockPosition()), MobSpawnType.MOB_SUMMONED, null);
        level.addFreshEntity(zombie);
        entity.discard();
    }

    /** 伤害按体质 {@code PoisonEffectPercentage} 放大（只对玩家，该项为 0 时不放大）。 */
    static double scale(LivingEntity entity, double damage) {
        if (entity instanceof Player player) {
            double percentage = Cultivation.modifier(player, ConstitutionModifier.POISON_EFFECT_PERCENTAGE);
            if (percentage != 0) {
                return damage * (percentage + 1);
            }
        }
        return damage;
    }

    /** 体质 {@code PoisonLoseEfficacyPercentage} 非零的玩家以该概率免疫本周期。 */
    static boolean resisted(LivingEntity entity) {
        if (entity instanceof Player player) {
            double percentage = Cultivation.modifier(player, ConstitutionModifier.POISON_LOSE_EFFICACY_PERCENTAGE);
            return percentage != 0 && Math.random() < percentage;
        }
        return false;
    }

    /** 直接扣减当前生命，不经伤害结算。 */
    static void hurt(LivingEntity entity, double damage) {
        entity.setHealth((float) (entity.getHealth() - damage));
    }

    /** 周期型：计数到周期后结算一次，计数每刻增加，到达周期即清零。 */
    private abstract static class Periodic implements EffectBehavior {
        private final CombatEntityState.TickCounter counter;
        private final IntUnaryOperator period;

        Periodic(CombatEntityState.TickCounter counter, IntUnaryOperator period) {
            this.counter = counter;
            this.period = period;
        }

        double damage(LivingEntity entity, int amplifier) {
            return 0;
        }

        void apply(LivingEntity entity, int amplifier) {
            hurt(entity, scale(entity, damage(entity, amplifier)));
        }

        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (EffectSupport.eligible(entity) && EffectSupport.every(entity, counter, period.applyAsInt(amplifier)) && !resisted(entity)) {
                apply(entity, amplifier);
            }
            return true;
        }
    }

    /** 瞬时型：第一刻结算，被体质免疫时保留效果，下一刻重新判定。 */
    private abstract static class Instant implements EffectBehavior {
        private final String effect;

        Instant(String effect) {
            this.effect = effect;
        }

        abstract void apply(LivingEntity entity, int amplifier);

        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (EffectSupport.eligible(entity) && !resisted(entity)) {
                apply(entity, amplifier);
                StatusEffects.remove(entity, effect);
            }
            return true;
        }
    }

    /** 瘴气：每 40 刻累积层数（玩家 +0.1，首次 1），伤害为 层数 × (1 + 等级)，并清除一批增益效果。 */
    private static final class Miasma implements EffectBehavior {
        private static final List<Holder<MobEffect>> CLEARED = List.of(MobEffects.MOVEMENT_SPEED, MobEffects.DAMAGE_BOOST,
                MobEffects.HEAL, MobEffects.JUMP, MobEffects.REGENERATION, MobEffects.FIRE_RESISTANCE, MobEffects.WATER_BREATHING,
                MobEffects.HEALTH_BOOST, MobEffects.ABSORPTION, MobEffects.LUCK);

        @Override
        public void ended(LivingEntity entity, int amplifier) {
            if (!(entity instanceof Player)) {
                entity.setData(CombatData.ENTITY_STATE, entity.getData(CombatData.ENTITY_STATE).withMiasmaLevel(0));
            }
        }

        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (EffectSupport.eligible(entity) && EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_ZHANGQI, 40) && !resisted(entity)) {
                double level;
                if (entity instanceof ServerPlayer player) {
                    double stored = Cultivation.tizhi(player).effects().miasmaLevel();
                    level = stored == 0 ? 1 : stored + 0.1;
                    double nextLevel = level;
                    Cultivation.setEffects(player, e -> e.withMiasmaLevel(nextLevel));
                    hurt(entity, scale(entity, level * (1 + amplifier)));
                } else {
                    CombatEntityState state = entity.getData(CombatData.ENTITY_STATE);
                    double stored = state.miasmaLevel();
                    level = stored == 0 ? 1 : stored + 0.1;
                    entity.setData(CombatData.ENTITY_STATE, state.withMiasmaLevel(level));
                    hurt(entity, level * (1 + amplifier));
                }
                CLEARED.forEach(entity::removeEffect);
            }
            return true;
        }
    }

    /** 含笑半步颠：每 5 刻检查，站定后再移动一格（取整坐标变化）即受 100 点凋零伤害并爆炸；游泳、跳跃、骑乘、岩浆中清除记录。 */
    private static final class Step implements EffectBehavior {
        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (!EffectSupport.eligible(entity) || !EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_HANXIAOBANBUDIAN, 5)) {
                return true;
            }
            CombatEntityState state = entity.getData(CombatData.ENTITY_STATE);
            long x = Math.round(entity.getX());
            long z = Math.round(entity.getZ());
            if (entity.isInLava() || entity.isInWaterOrBubble() || entity.isPassenger() || !entity.onGround()) {
                entity.setData(CombatData.ENTITY_STATE, state.withStep(0, 0));
            } else if (state.stepX() + state.stepZ() != 0) {
                if (state.stepX() != x || state.stepZ() != z) {
                    entity.hurt(entity.damageSources().wither(), 100);
                    entity.level().playSound(null, entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(),
                            SoundEvents.GENERIC_EXPLODE, SoundSource.NEUTRAL, 1, 1);
                    if (entity.level() instanceof ServerLevel level) {
                        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(), 1, 0, 0, 0, 0);
                    }
                    entity.setData(CombatData.ENTITY_STATE, state.withStep(0, 0));
                } else {
                    entity.setData(CombatData.ENTITY_STATE, state.withStep(x, z));
                }
            } else {
                entity.setData(CombatData.ENTITY_STATE, state.withStep(x, z));
            }
            return true;
        }

        @Override
        public void clientTick(LivingEntity entity, int amplifier) {
            if (!entity.isAlive() || (entity instanceof Player player && (player.isCreative() || player.isSpectator()))
                    || !EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_HANXIAOBANBUDIAN_CLIENT, 5)) {
                return;
            }
            CombatEntityState state = entity.getData(CombatData.ENTITY_STATE);
            long x = Math.round(entity.getX());
            long z = Math.round(entity.getZ());
            if (entity.isInLava() || entity.isInWaterOrBubble() || entity.isPassenger() || !entity.onGround()) {
                entity.setData(CombatData.ENTITY_STATE, state.withClientStep(0, 0));
            } else if (state.clientStepX() + state.clientStepZ() != 0
                    && (state.clientStepX() != x || state.clientStepZ() != z)) {
                entity.level().playLocalSound(entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(),
                        SoundEvents.GENERIC_EXPLODE.value(), SoundSource.NEUTRAL, 1, 1, false);
                entity.setData(CombatData.ENTITY_STATE, state.withClientStep(0, 0));
            } else {
                entity.setData(CombatData.ENTITY_STATE, state.withClientStep(x, z));
            }
        }
    }

    /** 一日丧命散：每 20 刻累积 1 层，满 1200 层（20 分钟）毙命；玩家的灵力每次被压到 1，生物则被沉默 2 秒。 */
    private static final class DayDeath implements EffectBehavior {
        @Override
        public void ended(LivingEntity entity, int amplifier) {
            if (entity instanceof ServerPlayer player) Cultivation.setEffects(player, e -> e.withDayDeathLevel(0));
            else entity.setData(CombatData.ENTITY_STATE, entity.getData(CombatData.ENTITY_STATE).withDayDeathLevel(0));
        }

        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (!EffectSupport.eligible(entity) || !EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_YIRISANGMINGSAN, 20)) {
                return true;
            }
            if (entity instanceof ServerPlayer player) {
                Cultivation.set(player, CultivationValue.POWER, 1);
                double level = Cultivation.tizhi(player).effects().dayDeathLevel() + 1;
                if (level >= 1200) {
                    Cultivation.setEffects(player, e -> e.withDayDeathLevel(0));
                    entity.kill();
                } else {
                    Cultivation.setEffects(player, e -> e.withDayDeathLevel(level));
                }
            } else {
                CombatEntityState state = entity.getData(CombatData.ENTITY_STATE);
                double level = state.dayDeathLevel() + 1;
                if (level >= 1200) {
                    entity.setData(CombatData.ENTITY_STATE, state.withDayDeathLevel(0));
                    entity.kill();
                } else {
                    entity.setData(CombatData.ENTITY_STATE, state.withDayDeathLevel(level));
                }
                entity.addEffect(new MobEffectInstance(StatusEffects.holder(StatusEffects.SILENCE), 40, 0, false, false));
            }
            return true;
        }
    }

    /** 番木鳖：每刻把当前生命压到 最大生命 − 经体质放大的 10 × (1 + 等级)（至少 1，Q33 已改为放大扣血量）。 */
    private static final class MaxHealthDrain implements EffectBehavior {
        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (EffectSupport.eligible(entity)) {
                double target = Math.max(entity.getMaxHealth() - scale(entity, 10 * (1 + amplifier)), 1);
                if (entity.getHealth() > target) {
                    entity.setHealth((float) target);
                }
            }
            return true;
        }
    }

    /** 寒毒：每刻累积冷冻值，每 80 刻发抖 1 秒。 */
    private static final class ColdPoison implements EffectBehavior {
        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (EffectSupport.eligible(entity)) {
                entity.setTicksFrozen(entity.getTicksFrozen() + 1);
                if (EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_HANDU, 80)) {
                    entity.addEffect(new MobEffectInstance(StatusEffects.holder(StatusEffects.TREMOR), 20, 1));
                }
            }
            return true;
        }
    }

    /** 孢子：每 100 刻随机获得缓慢、中毒、霉运、发光、虚弱、失明、隐身之一，持续 5 秒，等级同孢子。 */
    private static final class Spore implements EffectBehavior {
        private static final List<Holder<MobEffect>> POOL = List.of(MobEffects.MOVEMENT_SLOWDOWN, MobEffects.POISON,
                MobEffects.UNLUCK, MobEffects.GLOWING, MobEffects.WEAKNESS, MobEffects.BLINDNESS, MobEffects.INVISIBILITY);

        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (EffectSupport.eligible(entity) && EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_BAOZI, 100)) {
                entity.addEffect(new MobEffectInstance(POOL.get(Mth.nextInt(entity.getRandom(), 1, 7) - 1), 100, StatusEffects.amplifier(entity, StatusEffects.POISON_BAOZI)));
            }
            return true;
        }
    }

    /**
     * 尸毒：每次感染累积 1 层（开始时增加），每 80 刻受 经体质放大的 (等级 + 1 + 层数) 点伤害；
     * 身上有瞬间治疗或生命恢复时层数清零（Q33 已恢复体质毒伤放大）。
     */
    private static final class Corpse implements EffectBehavior {
        @Override
        public void started(LivingEntity entity, int amplifier) {
            if (entity instanceof ServerPlayer player) {
                Cultivation.setEffects(player, e -> e.withCorpsePoisonLevel(e.corpsePoisonLevel() + 1));
            } else {
                CombatEntityState state = entity.getData(CombatData.ENTITY_STATE);
                entity.setData(CombatData.ENTITY_STATE, state.withCorpsePoisonLevel(state.corpsePoisonLevel() + 1));
            }
        }

        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (!EffectSupport.eligible(entity) || !EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_SHIDU, 80)) {
                return true;
            }
            if (entity.hasEffect(MobEffects.HEAL) || entity.hasEffect(MobEffects.REGENERATION)) {
                if (entity instanceof ServerPlayer player) {
                    Cultivation.setEffects(player, e -> e.withCorpsePoisonLevel(0));
                } else {
                    entity.setData(CombatData.ENTITY_STATE, entity.getData(CombatData.ENTITY_STATE).withCorpsePoisonLevel(0));
                }
            }
            if (!resisted(entity)) {
                double level = entity instanceof Player player ? Cultivation.tizhi(player).effects().corpsePoisonLevel()
                        : entity.getData(CombatData.ENTITY_STATE).corpsePoisonLevel();
                hurt(entity, scale(entity, amplifier + 1 + level));
            }
            return true;
        }
    }

    /**
     * 曼陀罗：使用独立计数 {@code duyao21tick}（Q33），每 40 刻受 (自身等级 + 1) × 12 点阴属性固定伤害
     * （伤害量按 {@code DecimalFormat("0")} 取整），并把自己身上的毒药与部分原版负面效果按剩余时长和等级传给
     * 周围边长 12 的方体内没有伤害吸收的生物。
     */
    private static final class Mandrake extends Periodic {
        private static final List<Holder<MobEffect>> VANILLA = List.of(MobEffects.MOVEMENT_SLOWDOWN, MobEffects.DIG_SLOWDOWN, MobEffects.CONFUSION,
                MobEffects.BLINDNESS, MobEffects.HUNGER, MobEffects.WEAKNESS, MobEffects.POISON, MobEffects.WITHER);

        Mandrake() {
            super(CombatEntityState.TickCounter.POISON_MANTUOLUO, amp -> 40);
        }

        @Override
        void apply(LivingEntity entity, int amplifier) {
            if (!(entity.level() instanceof ServerLevel level)) {
                return;
            }
            double damage = scale(entity, (amplifier + 1) * 12);
            level.sendParticles(ParticleTypes.REVERSE_PORTAL, entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(), 40, 0, 0, 0, 1);
            level.playSound(null, entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(),
                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "yaoshou033skill01")), SoundSource.NEUTRAL, 1, 1);
            Shanghai.deal(level, entity, new Shanghai.Request(DamageCategory.YIN, null, true, Math.rint(damage), 1));
            Vec3 center = entity.position();
            for (LivingEntity other : level.getEntitiesOfClass(LivingEntity.class, new AABB(center, center).inflate(6))) {
                if (!other.hasEffect(MobEffects.ABSORPTION)) {
                    spread(entity, other);
                }
            }
        }

        @Override
        public void clientTick(LivingEntity entity, int amplifier) {
            if (!entity.isAlive() || (entity instanceof Player player && (player.isCreative() || player.isSpectator()))
                    || !EffectSupport.every(entity, CombatEntityState.TickCounter.POISON_MANTUOLUO_CLIENT, 40)) {
                return;
            }
            entity.level().playLocalSound(entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(),
                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "yaoshou033skill01")),
                    SoundSource.NEUTRAL, 1, 1, false);
        }

        private static void spread(LivingEntity from, LivingEntity to) {
            for (int number = 1; number <= 20; number++) {
                copy(from, to, StatusEffects.holder(String.format("duyao_%02d", number)));
            }
            VANILLA.forEach(effect -> copy(from, to, effect));
        }

        private static void copy(LivingEntity from, LivingEntity to, Holder<MobEffect> effect) {
            MobEffectInstance instance = from.getEffect(effect);
            if (instance != null) {
                to.addEffect(new MobEffectInstance(effect, instance.getDuration(), instance.getAmplifier()));
            }
        }
    }
}
