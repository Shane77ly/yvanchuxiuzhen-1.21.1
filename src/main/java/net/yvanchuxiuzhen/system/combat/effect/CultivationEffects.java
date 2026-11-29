package net.yvanchuxiuzhen.system.combat.effect;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.NeoForge;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.content.ContentTables;
import net.yvanchuxiuzhen.platform.content.EffectBehavior;
import net.yvanchuxiuzhen.system.attribute.api.PlayerAttributes;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.combat.api.EffectExperienceEvent;
import net.yvanchuxiuzhen.system.combat.api.StatusEffects;
import net.yvanchuxiuzhen.system.combat.data.CombatData;
import net.yvanchuxiuzhen.system.combat.data.CombatEntityState;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;

/**
 * 修炼类状态效果：永久加点机会、灵力与精力恢复、提高修为。数值写入走 xiulian 的公开操作；
 * 来源的过程对非玩家实体读写的是 PlayerVariables 的默认值，等于没有作用，这里只处理玩家（妖兽的修为经事件交给 creature）。
 * 瞬时类效果在第一刻生效后立即移除。
 */
final class CultivationEffects {
    private static final TagKey<EntityType<?>> YAOSHOU = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "yaoshou"));

    private CultivationEffects() {
    }

    static void register(ContentTables tables) {
        tables.effectBehavior(StatusEffects.PERM_HEALTH, new SkillChance(StatusEffects.PERM_HEALTH, CultivationValue.SKILL_POINTS_HEALTH_MAX));
        tables.effectBehavior(StatusEffects.PERM_ATTACK, new SkillChance(StatusEffects.PERM_ATTACK, CultivationValue.SKILL_POINTS_ATTACK));
        tables.effectBehavior(StatusEffects.PERM_POWER_MAX, new SkillChance(StatusEffects.PERM_POWER_MAX, CultivationValue.SKILL_POINTS_POWER_MAX));
        tables.effectBehavior(StatusEffects.PERM_MANA_BOOST, new SkillChance(StatusEffects.PERM_MANA_BOOST, CultivationValue.SKILL_POINTS_MANA));
        tables.effectBehavior(StatusEffects.PERM_SOUL, new SkillChance(StatusEffects.PERM_SOUL, CultivationValue.SKILL_POINTS_SOUL_MAX));
        tables.effectBehavior(StatusEffects.PERM_SOUL_DAMAGE, new SkillChance(StatusEffects.PERM_SOUL_DAMAGE, CultivationValue.SKILL_POINTS_SOUL));
        tables.effectBehavior(StatusEffects.POWER_REGEN, new Restore(StatusEffects.POWER_REGEN, CombatEntityState.TickCounter.POWER_REGEN, 20, CultivationValue.POWER, Stat.POWER_MAX, false));
        tables.effectBehavior(StatusEffects.INSTANT_POWER, new Restore(StatusEffects.INSTANT_POWER, null, 0, CultivationValue.POWER, Stat.POWER_MAX, true));
        tables.effectBehavior(StatusEffects.SOUL_REGEN, new Restore(StatusEffects.SOUL_REGEN, CombatEntityState.TickCounter.SOUL_REGEN, 20, CultivationValue.SOUL, Stat.SOUL_MAX, false));
        tables.effectBehavior(StatusEffects.INSTANT_SOUL, new Restore(StatusEffects.INSTANT_SOUL, null, 0, CultivationValue.SOUL, Stat.SOUL_MAX, true));
        tables.effectBehavior(StatusEffects.EXP_BOOST, new Experience(StatusEffects.EXP_BOOST, CombatEntityState.TickCounter.EXP_BOOST, 40, 5, false));
        tables.effectBehavior(StatusEffects.INSTANT_EXP, new Experience(StatusEffects.INSTANT_EXP, null, 0, 20, true));
    }

    /** 永久加点机会：把对应的已加点次数减 (等级 + 1)，使可再加点的次数增加，提示后移除效果。 */
    private record SkillChance(String effect, CultivationValue counter) implements EffectBehavior {
        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (entity instanceof ServerPlayer player) {
                Cultivation.add(player, counter, -(amplifier + 1));
                player.displayClientMessage(Component.translatable("message.yvanchuxiuzhen.combat.skill_chance." + effect, amplifier + 1), false);
            }
            StatusEffects.remove(entity, effect);
            return true;
        }
    }

    /**
     * 灵力或精力恢复。持续型每 {@code period} 刻恢复 10 × (等级 + 1)，瞬时型一次恢复 (等级 + 1)² × 100 并移除效果；
     * 当前值低于最终上限时才恢复，恢复量不按上限截断。
     */
    private record Restore(String effect, CombatEntityState.TickCounter counter, int period, CultivationValue value, Stat limit, boolean instant) implements EffectBehavior {
        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (instant) {
                restore(entity, Math.pow(amplifier + 1, 2) * 100);
                StatusEffects.remove(entity, effect);
            } else if (advanceCounter(entity, counter, period)) {
                restore(entity, (amplifier + 1) * 10);
                clearCounter(entity, counter);
            }
            return true;
        }

        private void restore(LivingEntity entity, double amount) {
            if (entity instanceof ServerPlayer player && Cultivation.get(player, value) < PlayerAttributes.value(player, limit)) {
                Cultivation.add(player, value, amount);
            }
        }
    }

    /** 来源先写入本刻计数，执行恢复或修为结算后再清零。 */
    private static boolean advanceCounter(LivingEntity entity, CombatEntityState.TickCounter counter, int period) {
        CombatEntityState state = entity.getData(CombatData.ENTITY_STATE);
        double count = state.tick(counter) + 1;
        entity.setData(CombatData.ENTITY_STATE, state.withTick(counter, count));
        return count >= period;
    }

    private static void clearCounter(LivingEntity entity, CombatEntityState.TickCounter counter) {
        entity.setData(CombatData.ENTITY_STATE, entity.getData(CombatData.ENTITY_STATE).withTick(counter, 0));
    }

    /** 提高修为：玩家增加待吸收修为，妖兽发出事件；持续型每 40 刻增加 ((等级 + 1) × 5)²，瞬时型一次增加 ((等级 + 1) × 20)² 并提示。 */
    private record Experience(String effect, CombatEntityState.TickCounter counter, int period, int factor, boolean instant) implements EffectBehavior {
        @Override
        public boolean tick(LivingEntity entity, int amplifier) {
            if (instant) {
                grant(entity, Math.pow((amplifier + 1) * factor, 2), true);
                StatusEffects.remove(entity, effect);
            } else if (advanceCounter(entity, counter, period)) {
                grant(entity, Math.pow((amplifier + 1) * factor, 2), false);
                clearCounter(entity, counter);
            }
            return true;
        }

        private static void grant(LivingEntity entity, double amount, boolean announce) {
            if (entity instanceof ServerPlayer player) {
                Cultivation.add(player, CultivationValue.EXPERIENCE_STAND, amount);
                if (announce) {
                    player.displayClientMessage(Component.translatable("message.yvanchuxiuzhen.combat.experience_gain", amount), false);
                }
            } else if (entity.getType().is(YAOSHOU)) {
                NeoForge.EVENT_BUS.post(new EffectExperienceEvent(entity, amount));
            }
        }
    }
}
