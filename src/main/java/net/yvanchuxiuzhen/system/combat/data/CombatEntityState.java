package net.yvanchuxiuzhen.system.combat.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.util.StringRepresentable;

/** 非持久化键堆砌的战斗与状态效果运行时实体状态，随 NeoForge 实体附件保存。 */
public record CombatEntityState(
        boolean foundEnemy,
        boolean noAi,
        boolean flightBlocked,
        double stepX,
        double stepZ,
        double clientStepX,
        double clientStepZ,
        double miasmaLevel,
        double dayDeathLevel,
        double corpsePoisonLevel,
        Map<TickCounter, Double> ticks
) {
    /** 状态效果周期计数字段。 */
    public enum TickCounter implements StringRepresentable {
        PAIN,
        BLEED,
        POWER_REGEN,
        EXP_BOOST,
        SOUL_REGEN,
        ILLUSION,
        ILLUSION_CLIENT,
        POISON_DUANCHANG,
        POISON_LUOCHA,
        POISON_HEDINGHONG,
        POISON_ZHANGQI,
        POISON_HANXIAOBANBUDIAN,
        POISON_HANXIAOBANBUDIAN_CLIENT,
        POISON_YIRISANGMINGSAN,
        POISON_PISHUANG,
        POISON_QINGTENG,
        POISON_HANDU,
        POISON_CHILIAN,
        POISON_LAODU,
        POISON_SHEWEN,
        POISON_BAOZI,
        POISON_SHIDU,
        POISON_MANTUOLUO,
        POISON_MANTUOLUO_CLIENT;

        public static final Codec<TickCounter> CODEC = StringRepresentable.fromEnum(TickCounter::values);

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public static final CombatEntityState EMPTY = new CombatEntityState(
            false, false, false, 0, 0, 0, 0, 0, 0, 0, Map.of());

    public static final Codec<CombatEntityState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("found_enemy", false).forGetter(CombatEntityState::foundEnemy),
            Codec.BOOL.optionalFieldOf("no_ai", false).forGetter(CombatEntityState::noAi),
            Codec.BOOL.optionalFieldOf("flight_blocked", false).forGetter(CombatEntityState::flightBlocked),
            Codec.DOUBLE.optionalFieldOf("step_x", 0.0).forGetter(CombatEntityState::stepX),
            Codec.DOUBLE.optionalFieldOf("step_z", 0.0).forGetter(CombatEntityState::stepZ),
            Codec.DOUBLE.optionalFieldOf("client_step_x", 0.0).forGetter(CombatEntityState::clientStepX),
            Codec.DOUBLE.optionalFieldOf("client_step_z", 0.0).forGetter(CombatEntityState::clientStepZ),
            Codec.DOUBLE.optionalFieldOf("miasma_level", 0.0).forGetter(CombatEntityState::miasmaLevel),
            Codec.DOUBLE.optionalFieldOf("day_death_level", 0.0).forGetter(CombatEntityState::dayDeathLevel),
            Codec.DOUBLE.optionalFieldOf("corpse_poison_level", 0.0).forGetter(CombatEntityState::corpsePoisonLevel),
            Codec.unboundedMap(TickCounter.CODEC, Codec.DOUBLE).optionalFieldOf("ticks", Map.of()).forGetter(CombatEntityState::ticks)
    ).apply(instance, CombatEntityState::new));

    public CombatEntityState withFoundEnemy(boolean value) {
        return new CombatEntityState(value, noAi, flightBlocked, stepX, stepZ, clientStepX, clientStepZ, miasmaLevel, dayDeathLevel, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withNoAi(boolean value) {
        return new CombatEntityState(foundEnemy, value, flightBlocked, stepX, stepZ, clientStepX, clientStepZ, miasmaLevel, dayDeathLevel, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withFlightBlocked(boolean value) {
        return new CombatEntityState(foundEnemy, noAi, value, stepX, stepZ, clientStepX, clientStepZ, miasmaLevel, dayDeathLevel, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withStep(double x, double z) {
        return new CombatEntityState(foundEnemy, noAi, flightBlocked, x, z, clientStepX, clientStepZ, miasmaLevel, dayDeathLevel, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withClientStep(double x, double z) {
        return new CombatEntityState(foundEnemy, noAi, flightBlocked, stepX, stepZ, x, z, miasmaLevel, dayDeathLevel, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withMiasmaLevel(double value) {
        return new CombatEntityState(foundEnemy, noAi, flightBlocked, stepX, stepZ, clientStepX, clientStepZ, value, dayDeathLevel, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withDayDeathLevel(double value) {
        return new CombatEntityState(foundEnemy, noAi, flightBlocked, stepX, stepZ, clientStepX, clientStepZ, miasmaLevel, value, corpsePoisonLevel, ticks);
    }

    public CombatEntityState withCorpsePoisonLevel(double value) {
        return new CombatEntityState(foundEnemy, noAi, flightBlocked, stepX, stepZ, clientStepX, clientStepZ, miasmaLevel, dayDeathLevel, value, ticks);
    }

    public double tick(TickCounter counter) {
        return ticks.getOrDefault(counter, 0.0);
    }

    public CombatEntityState withTick(TickCounter counter, double value) {
        Map<TickCounter, Double> next = ticks.isEmpty() ? new EnumMap<>(TickCounter.class) : new EnumMap<>(ticks);
        if (value == 0) next.remove(counter);
        else next.put(counter, value);
        return new CombatEntityState(foundEnemy, noAi, flightBlocked, stepX, stepZ, clientStepX, clientStepZ, miasmaLevel, dayDeathLevel, corpsePoisonLevel, Map.copyOf(next));
    }
}
