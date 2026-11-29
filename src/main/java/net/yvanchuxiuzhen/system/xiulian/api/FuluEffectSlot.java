package net.yvanchuxiuzhen.system.xiulian.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * 玩家单个持续效果符的运行槽位。
 */
public record FuluEffectSlot(boolean active, double level, double tick, double volleyTick) {
    public static final FuluEffectSlot EMPTY = new FuluEffectSlot(false, 0, 0, 0);
    public static final Codec<FuluEffectSlot> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.optionalFieldOf("active", false).forGetter(FuluEffectSlot::active),
            Codec.DOUBLE.optionalFieldOf("level", 0.0).forGetter(FuluEffectSlot::level),
            Codec.DOUBLE.optionalFieldOf("tick", 0.0).forGetter(FuluEffectSlot::tick),
            Codec.DOUBLE.optionalFieldOf("volley_tick", 0.0).forGetter(FuluEffectSlot::volleyTick)
    ).apply(instance, FuluEffectSlot::new));

    public boolean isEmpty() {
        return !active && level == 0 && tick == 0 && volleyTick == 0;
    }
}
