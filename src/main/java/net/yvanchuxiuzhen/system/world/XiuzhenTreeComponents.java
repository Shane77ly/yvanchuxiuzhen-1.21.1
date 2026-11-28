package net.yvanchuxiuzhen.system.world;

import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yvanchuxiuzhen.platform.ModId;

/** 四组来源原版树闭包使用的树干、树冠和叶藤序列化类型。 */
public final class XiuzhenTreeComponents {
    private static final DeferredRegister<TrunkPlacerType<?>> TRUNKS =
            DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, ModId.VALUE);
    private static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, ModId.VALUE);
    private static final DeferredRegister<TreeDecoratorType<?>> DECORATORS =
            DeferredRegister.create(Registries.TREE_DECORATOR_TYPE, ModId.VALUE);

    static final Supplier<TrunkPlacerType<?>> STRAIGHT_TRUNK = TRUNKS.register("xiuzhen_straight_trunk_placer",
            () -> new TrunkPlacerType<>(XiuzhenStraightTrunkPlacer.CODEC));
    static final Supplier<TrunkPlacerType<?>> FANCY_TRUNK = TRUNKS.register("xiuzhen_fancy_trunk_placer",
            () -> new TrunkPlacerType<>(XiuzhenFancyTrunkPlacer.CODEC));
    static final Supplier<TrunkPlacerType<?>> MEGA_JUNGLE_TRUNK = TRUNKS.register("xiuzhen_mega_jungle_trunk_placer",
            () -> new TrunkPlacerType<>(XiuzhenMegaJungleTrunkPlacer.CODEC));
    static final Supplier<TrunkPlacerType<?>> BENDING_TRUNK = TRUNKS.register("xiuzhen_bending_trunk_placer",
            () -> new TrunkPlacerType<>(XiuzhenBendingTrunkPlacer.CODEC));
    static final Supplier<FoliagePlacerType<?>> BLOB_FOLIAGE = FOLIAGE.register("xiuzhen_blob_foliage_placer",
            () -> new FoliagePlacerType<>(XiuzhenBlobFoliagePlacer.CODEC));
    static final Supplier<FoliagePlacerType<?>> FANCY_FOLIAGE = FOLIAGE.register("xiuzhen_fancy_foliage_placer",
            () -> new FoliagePlacerType<>(XiuzhenFancyFoliagePlacer.CODEC));
    static final Supplier<FoliagePlacerType<?>> BUSH_FOLIAGE = FOLIAGE.register("xiuzhen_bush_foliage_placer",
            () -> new FoliagePlacerType<>(XiuzhenBushFoliagePlacer.CODEC));
    static final Supplier<FoliagePlacerType<?>> MEGA_JUNGLE_FOLIAGE = FOLIAGE.register("xiuzhen_mega_jungle_foliage_placer",
            () -> new FoliagePlacerType<>(XiuzhenMegaJungleFoliagePlacer.CODEC));
    static final Supplier<FoliagePlacerType<?>> RANDOM_SPREAD_FOLIAGE = FOLIAGE.register("xiuzhen_random_spread_foliage_placer",
            () -> new FoliagePlacerType<>(XiuzhenRandomSpreadFoliagePlacer.CODEC));
    static final Supplier<TreeDecoratorType<?>> LEAVE_VINE = DECORATORS.register("xiuzhen_leave_vine",
            () -> new TreeDecoratorType<>(XiuzhenLeaveVineDecorator.CODEC));

    private XiuzhenTreeComponents() {
    }

    public static void register(IEventBus modBus) {
        TRUNKS.register(modBus);
        FOLIAGE.register(modBus);
        DECORATORS.register(modBus);
    }
}
