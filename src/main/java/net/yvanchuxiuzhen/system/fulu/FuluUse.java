package net.yvanchuxiuzhen.system.fulu;

import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.fulu.api.Fulu;
import net.yvanchuxiuzhen.system.fulu.data.FuluCasterState;
import net.yvanchuxiuzhen.system.fulu.data.FuluData;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionState;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;
import net.yvanchuxiuzhen.system.xiulian.api.FuluEffectKey;
import net.yvanchuxiuzhen.system.xiulian.api.FuluEffectSlot;

/**
 * 符箓施用的共享前半段：精力付款（来源 {@code Fulujinglineed}）与持续效果的激活登记
 * （来源 {@code Itemfulu02DangYouJianDianJiKongQiShiShiTiDeWeiZhi}，02、03、13、17、19、24、31 号符共用）。
 *
 * <p>玩家效果状态保存在体质强类型状态，非玩家实体保存在 {@link FuluData#CASTER}；逐刻推进与结束见 {@link FuluTick}。
 */
public final class FuluUse {
    private static final double BASE_COST_PER_SQUARE = 10;

    private FuluUse() {
    }

    /** 符箓状态键的当前值：玩家在体质强类型槽位，其他实体在 {@link FuluData#CASTER}（弹体读取发射者的品阶用）。 */
    public static double stateValue(Entity owner, String key) {
        if (owner instanceof Player player) {
            ConstitutionState.FuluPlayerState fulu = Cultivation.tizhi(player).fulu();
            return switch (key) {
                case "fululevel46" -> fulu.fireballLevel();
                case "fulunumber" -> fulu.activeCount();
                default -> {
                    if (key.startsWith("fulu") && key.endsWith("level") && key.length() == 11) {
                        FuluEffectKey effect = FuluEffectKey.bySuffix(key.substring(4, 6));
                        yield fulu.slot(effect).level();
                    }
                    yield 0;
                }
            };
        }
        FuluCasterState state = owner.getData(FuluData.CASTER);
        return switch (key) {
            case "fululevel46" -> state.level46();
            case "fulunumber" -> state.activeCount();
            default -> {
                if (key.startsWith("fulu") && key.endsWith("level") && key.length() == 11) {
                    FuluCasterState.ActiveEffect effect = FuluCasterState.ActiveEffect.bySuffix(key.substring(4, 6));
                    yield effect == null ? 0 : state.effectLevel(effect);
                }
                yield 0;
            }
        };
    }

    /** 成品组件 {@code fululevel}；低于 1 按 1 计，品阶与付款共用。 */
    static double grade(ItemStack stack) {
        return Fulu.talisman(stack).effectiveGrade();
    }

    /**
     * 精力付款：非创造玩家扣除 {@code 品阶² × 10}，体质 {@code FuluConsumeJingli} 非 0 时加上固定值；
     * {@code FuluConsumeJingliPercentage} 非 0 时乘以 {@code (FuluConsumeJingliPercentage + 1)}（Q64 已修正）。
     * 精力不足返回 false 且不扣；创造模式与非玩家直接通过。
     */
    static boolean pay(Entity entity, ItemStack stack) {
        if (!(entity instanceof Player player) || player.isCreative()) {
            return true;
        }
        double fixed = Cultivation.modifier(player, ConstitutionModifier.FULU_CONSUME_JINGLI);
        double cost = Math.pow(grade(stack), 2) * BASE_COST_PER_SQUARE;
        if (fixed != 0) {
            cost += fixed;
        }
        double percentage = Cultivation.modifier(player, ConstitutionModifier.FULU_CONSUME_JINGLI_PERCENTAGE);
        if (percentage != 0) {
            cost *= percentage + 1;
        }
        double soul = Cultivation.get(player, CultivationValue.SOUL);
        if (soul < cost) {
            return false;
        }
        if (player instanceof ServerPlayer serverPlayer) {
            Cultivation.set(serverPlayer, CultivationValue.SOUL, soul - cost);
        }
        return true;
    }

    /**
     * 按编号分派成品施用；持续效果符先付款，再判断该编号是否已生效。已生效时精力已经扣除而符不消耗（来源顺序）；
     * 未生效时登记品阶、计入生效数、播放释放声并消耗一张。21 号符另清除低于 {@code 2×品阶−1} 的负面状态，
     * 生效数与其余持续符同样按玩家体质的 {@code activeCount + 1} 累计（Q65 已修正）；39 号符释放声先于判断，已生效时仍续水下呼吸并消耗符。
     */
    public static void activate(ServerPlayer player, ItemStack stack, int number) {
        if (number == 30) {
            FuluRipening.use(player, stack);
            return;
        }
        if (FuluInstant.handles(number)) {
            FuluInstant.use(player, stack, number);
            return;
        }
        if (!pay(player, stack)) {
            return;
        }
        FuluEffectKey key = FuluEffectKey.bySuffix("%02d".formatted(number));
        double grade = grade(stack);
        boolean breath = number == 39;
        boolean active = Cultivation.tizhi(player).fulu().slot(key).active();
        if (active && !breath) {
            return;
        }
        if (breath) {
            cast(player);
        }
        if (!active && key != null) {
            Cultivation.editTizhi(player, tizhi -> {
                ConstitutionState.FuluPlayerState fulu = tizhi.fulu();
                FuluEffectSlot current = fulu.slot(key);
                tizhi.setFulu(fulu
                        .withSlot(key, new FuluEffectSlot(true, grade, current.tick(), current.volleyTick()))
                        .withActiveCount(Math.round(fulu.activeCount() + 1)));
            });
        }
        if (breath) {
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, (int) (12000 * Math.pow(grade, 2)), 0));
        } else {
            cast(player);
            if (number == 21) {
                cleanse(player, 2 * grade - 1);
            }
        }
        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }
    }

    /** 在玩家位置上方一格播放释放声。 */
    static void cast(ServerPlayer player) {
        player.serverLevel().playSound(null, BlockPos.containing(player.getX(), player.getY() + 1, player.getZ()),
                BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "fulushifang")), SoundSource.NEUTRAL, 1, 1);
    }

    /** 21 号符的清除清单（来源顺序）：毒药 01–17、效果 001–007，以及原版的缓慢、挖掘疲劳、反胃、失明、饥饿、虚弱、中毒、凋零、霉运。 */
    private static void cleanse(ServerPlayer player, double level) {
        for (int index = 1; index <= 17; index++) {
            remove(player, level, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "duyao_%02d".formatted(index)));
        }
        for (int index = 1; index <= 7; index++) {
            remove(player, level, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "effect_%03d".formatted(index)));
        }
        for (Holder<MobEffect> effect : List.of(MobEffects.MOVEMENT_SLOWDOWN, MobEffects.DIG_SLOWDOWN, MobEffects.CONFUSION, MobEffects.BLINDNESS,
                MobEffects.HUNGER, MobEffects.WEAKNESS, MobEffects.POISON, MobEffects.WITHER, MobEffects.UNLUCK)) {
            remove(player, level, effect);
        }
    }

    private static void remove(ServerPlayer player, double level, ResourceLocation id) {
        remove(player, level, BuiltInRegistries.MOB_EFFECT.getHolder(id).orElseThrow());
    }

    /** 状态等级（无则按 0）不超过符箓清除等级时移除。 */
    private static void remove(ServerPlayer player, double level, Holder<MobEffect> effect) {
        MobEffectInstance active = player.getEffect(effect);
        if (level >= (active == null ? 0 : active.getAmplifier())) {
            player.removeEffect(effect);
        }
    }
}
