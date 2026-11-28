package net.yvanchuxiuzhen.system.fulu.content;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.combat.api.StatusEffects;

/** 10 号符的 23 种随机负面状态（来源 {@code Itemfulu10DangTouZhiWuJiZhongShiTiShi}）：序号对应的效果与持续刻数，等级统一取品阶。 */
final class RangedEffects {
    private static final String[] EFFECTS = {StatusEffects.STUN, StatusEffects.SILENCE, StatusEffects.PAIN, StatusEffects.BLEED, StatusEffects.WEAKNESS, StatusEffects.TREMOR, StatusEffects.HEAVY_WOUND,
            StatusEffects.POISON_DUANCHANG, StatusEffects.POISON_LUOCHA, StatusEffects.POISON_LEIGONGTENG, StatusEffects.POISON_HEDINGHONG, StatusEffects.POISON_ZHANGQI, StatusEffects.POISON_PISHUANG, StatusEffects.POISON_FANMUBIE, StatusEffects.POISON_FENGDU, StatusEffects.POISON_QINGTENG, StatusEffects.POISON_HANDU, StatusEffects.POISON_CHILIAN,
            StatusEffects.POISON_LAODU, StatusEffects.POISON_SHEWEN, StatusEffects.POISON_HUODU, "", StatusEffects.POISON_JIANXUEFENGHOU};
    private static final int[] TICKS = {200, 400, 1200, 1200, 600, 1200, 1200, 600, 1200, 1, 1200, 1200, 1200, 1200, 1, 1200, 1200, 1200, 1200, 1200, 1200, 1200, 1200};

    private RangedEffects() {
    }

    /** 序号 1 至 23；22 为原版缓慢。 */
    static void apply(LivingEntity target, int number, int amplifier) {
        Holder<MobEffect> effect = EFFECTS[number - 1].isEmpty() ? MobEffects.MOVEMENT_SLOWDOWN
                : BuiltInRegistries.MOB_EFFECT.getHolder(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, EFFECTS[number - 1])).orElseThrow();
        target.addEffect(new MobEffectInstance(effect, TICKS[number - 1], amplifier));
    }
}
