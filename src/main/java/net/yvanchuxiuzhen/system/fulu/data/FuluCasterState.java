package net.yvanchuxiuzhen.system.fulu.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.util.StringRepresentable;

/** 实体上的符箓施法品阶、持续效果与焚烧知识标记的持久化载体。 */
public record FuluCasterState(
        boolean burnedKnowledge,
        double pendingLevel,
        double level05,
        double level29,
        double level32,
        boolean splitFirst32,
        double level41,
        double level45,
        double level46,
        double activeCount,
        Map<ActiveEffect, EffectSlot> effects
) {
    /** 实体可同时维持的持续效果符类型。 */
    public enum ActiveEffect implements StringRepresentable {
        FLAME_JET("02"),
        WIND_PRESSURE("03"),
        FIREBALL_VOLLEY("13"),
        METEOR_VOLLEY("17"),
        SWORD_VOLLEY("19"),
        CLEANSE_RING("21"),
        FLAME_WHIRL("24"),
        FAST_TIME("31"),
        WATER_BREATH_RING("39");

        public static final Codec<ActiveEffect> CODEC = StringRepresentable.fromEnum(ActiveEffect::values);
        private final String suffix;

        ActiveEffect(String suffix) {
            this.suffix = suffix;
        }

        public String suffix() {
            return suffix;
        }

        @Override
        public String getSerializedName() {
            return suffix;
        }

        public static ActiveEffect bySuffix(String suffix) {
            for (ActiveEffect effect : values()) {
                if (effect.suffix.equals(suffix)) {
                    return effect;
                }
            }
            return null;
        }
    }

    /** 单个持续效果符的运行状态槽位。 */
    public record EffectSlot(boolean active, double level, double tick, double volleyTick) {
        public static final EffectSlot EMPTY = new EffectSlot(false, 0, 0, 0);
        public static final Codec<EffectSlot> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.BOOL.optionalFieldOf("active", false).forGetter(EffectSlot::active),
                Codec.DOUBLE.optionalFieldOf("level", 0.0).forGetter(EffectSlot::level),
                Codec.DOUBLE.optionalFieldOf("tick", 0.0).forGetter(EffectSlot::tick),
                Codec.DOUBLE.optionalFieldOf("volley_tick", 0.0).forGetter(EffectSlot::volleyTick)
        ).apply(instance, EffectSlot::new));

        public boolean isEmpty() {
            return !active && level == 0 && tick == 0 && volleyTick == 0;
        }
    }

    public static final FuluCasterState EMPTY = new FuluCasterState(
            false, 0, 0, 0, 0, false, 0, 0, 0, 0, Map.of());
    public static final Codec<FuluCasterState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("burned_knowledge", false).forGetter(FuluCasterState::burnedKnowledge),
            Codec.DOUBLE.optionalFieldOf("pending_level", 0.0).forGetter(FuluCasterState::pendingLevel),
            Codec.DOUBLE.optionalFieldOf("level_05", 0.0).forGetter(FuluCasterState::level05),
            Codec.DOUBLE.optionalFieldOf("level_29", 0.0).forGetter(FuluCasterState::level29),
            Codec.DOUBLE.optionalFieldOf("level_32", 0.0).forGetter(FuluCasterState::level32),
            Codec.BOOL.optionalFieldOf("split_first_32", false).forGetter(FuluCasterState::splitFirst32),
            Codec.DOUBLE.optionalFieldOf("level_41", 0.0).forGetter(FuluCasterState::level41),
            Codec.DOUBLE.optionalFieldOf("level_45", 0.0).forGetter(FuluCasterState::level45),
            Codec.DOUBLE.optionalFieldOf("level_46", 0.0).forGetter(FuluCasterState::level46),
            Codec.DOUBLE.optionalFieldOf("active_count", 0.0).forGetter(FuluCasterState::activeCount),
            Codec.unboundedMap(ActiveEffect.CODEC, EffectSlot.CODEC).optionalFieldOf("effects", Map.of()).forGetter(FuluCasterState::effects)
    ).apply(instance, FuluCasterState::new));

    public FuluCasterState {
        effects = Map.copyOf(effects);
    }

    public EffectSlot effectSlot(ActiveEffect effect) {
        return effects.getOrDefault(effect, EffectSlot.EMPTY);
    }

    public boolean isEffectActive(ActiveEffect effect) {
        return effectSlot(effect).active();
    }

    public double effectLevel(ActiveEffect effect) {
        return effectSlot(effect).level();
    }

    public double effectTick(ActiveEffect effect) {
        return effectSlot(effect).tick();
    }

    public double volleyTick(ActiveEffect effect) {
        return effectSlot(effect).volleyTick();
    }

    public FuluCasterState withBurnedKnowledge(boolean next) {
        return new FuluCasterState(next, pendingLevel, level05, level29, level32, splitFirst32, level41, level45, level46,
                activeCount, effects);
    }

    public FuluCasterState withPendingLevel(double next) {
        return new FuluCasterState(burnedKnowledge, next, level05, level29, level32, splitFirst32, level41, level45, level46,
                activeCount, effects);
    }

    public FuluCasterState withLevel05(double next) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, next, level29, level32, splitFirst32, level41, level45, level46,
                activeCount, effects);
    }

    public FuluCasterState withLevel29(double next) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, next, level32, splitFirst32, level41, level45, level46,
                activeCount, effects);
    }

    public FuluCasterState withCluster32(double level, boolean splitFirst) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, level29, level, splitFirst, level41, level45, level46,
                activeCount, effects);
    }

    public FuluCasterState withLevel41(double next) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, level29, level32, splitFirst32, next, level45, level46,
                activeCount, effects);
    }

    public FuluCasterState withLevel45(double next) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, level29, level32, splitFirst32, level41, next, level46,
                activeCount, effects);
    }

    public FuluCasterState withLevel46(double next) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, level29, level32, splitFirst32, level41, level45, next,
                activeCount, effects);
    }

    public FuluCasterState withActiveCount(double next) {
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, level29, level32, splitFirst32, level41, level45, level46,
                next, effects);
    }

    public FuluCasterState withEffect(ActiveEffect effect, boolean active, double level, double tick) {
        EffectSlot current = effectSlot(effect);
        return putSlot(effect, new EffectSlot(active, level, tick, current.volleyTick()));
    }

    public FuluCasterState withVolleyTick(ActiveEffect effect, double next) {
        EffectSlot current = effectSlot(effect);
        return putSlot(effect, new EffectSlot(current.active(), current.level(), current.tick(), next));
    }

    private FuluCasterState putSlot(ActiveEffect effect, EffectSlot slot) {
        Map<ActiveEffect, EffectSlot> nextEffects = effects.isEmpty() ? new EnumMap<>(ActiveEffect.class) : new EnumMap<>(effects);
        if (slot.isEmpty()) nextEffects.remove(effect);
        else nextEffects.put(effect, slot);
        return new FuluCasterState(burnedKnowledge, pendingLevel, level05, level29, level32, splitFirst32, level41, level45, level46,
                activeCount, nextEffects);
    }
}
