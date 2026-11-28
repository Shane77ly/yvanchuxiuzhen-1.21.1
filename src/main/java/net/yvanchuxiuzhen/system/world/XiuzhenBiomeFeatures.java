package net.yvanchuxiuzhen.system.world;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yvanchuxiuzhen.platform.ModId;

/** 群系默认生成中需要保留来源算法的独立地物类型。 */
public final class XiuzhenBiomeFeatures {
    private static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, ModId.VALUE);

    static {
        FEATURES.register("xiuzhen_bamboo", XiuzhenBambooFeature::new);
        FEATURES.register("xiuzhen_desert_well", XiuzhenDesertWellFeature::new);
        FEATURES.register("xiuzhen_forest_rock", XiuzhenBlockBlobFeature::new);
        FEATURES.register("xiuzhen_large_dripstone", XiuzhenLargeDripstoneFeature::new);
        FEATURES.register("xiuzhen_lake", XiuzhenLakeFeature::new);
        FEATURES.register("xiuzhen_geode", XiuzhenGeodeFeature::new);
        FEATURES.register("world_tree", WorldTreeFeature::new);
        FEATURES.register("xiuzhen_root_system", XiuzhenRootSystemFeature::new);
        FEATURES.register("world_tree_groundcover", XiuzhenTreeGroundcoverFeature::new);
    }

    private XiuzhenBiomeFeatures() {
    }

    public static void register(IEventBus modBus) {
        FEATURES.register(modBus);
        XiuzhenTreeComponents.register(modBus);
    }
}
