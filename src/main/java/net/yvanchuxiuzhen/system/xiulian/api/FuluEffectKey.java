package net.yvanchuxiuzhen.system.xiulian.api;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

/**
 * 玩家可维持的持续效果符类型，供符箓系统记录与逐刻推进。
 */
public enum FuluEffectKey implements StringRepresentable {
    FLAME_JET("02"),
    WIND_PRESSURE("03"),
    FIREBALL_VOLLEY("13"),
    METEOR_VOLLEY("17"),
    SWORD_VOLLEY("19"),
    CLEANSE_RING("21"),
    FLAME_WHIRL("24"),
    FAST_TIME("31"),
    WATER_BREATH_RING("39");

    public static final Codec<FuluEffectKey> CODEC = StringRepresentable.fromEnum(FuluEffectKey::values);

    private final String suffix;

    FuluEffectKey(String suffix) {
        this.suffix = suffix;
    }

    public String suffix() {
        return suffix;
    }

    @Override
    public String getSerializedName() {
        return suffix;
    }

    public static FuluEffectKey bySuffix(String suffix) {
        for (FuluEffectKey key : values()) {
            if (key.suffix.equals(suffix)) {
                return key;
            }
        }
        return null;
    }
}
