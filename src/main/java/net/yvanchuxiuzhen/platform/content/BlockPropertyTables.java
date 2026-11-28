package net.yvanchuxiuzhen.platform.content;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.Tier;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;

/**
 * 方块内容表的 1.21.1 原生属性查表：地图颜色、方块音效、衍生 BlockSetType 与工具等级映射。
 */
final class BlockPropertyTables {
    static final Map<String, MapColor> MAP_COLORS = Map.ofEntries(
            Map.entry("NONE", MapColor.NONE), Map.entry("PLANT", MapColor.PLANT), Map.entry("SNOW", MapColor.SNOW),
            Map.entry("WOOD", MapColor.WOOD), Map.entry("STONE", MapColor.STONE), Map.entry("GRASS", MapColor.GRASS),
            Map.entry("GOLD", MapColor.GOLD), Map.entry("ICE", MapColor.ICE), Map.entry("WOOL", MapColor.WOOL),
            Map.entry("CLAY", MapColor.CLAY), Map.entry("SAND", MapColor.SAND), Map.entry("DIRT", MapColor.DIRT),
            Map.entry("METAL", MapColor.METAL), Map.entry("WATER", MapColor.WATER),
            Map.entry("TERRACOTTA_ORANGE", MapColor.TERRACOTTA_ORANGE), Map.entry("COLOR_RED", MapColor.COLOR_RED),
            Map.entry("COLOR_GREEN", MapColor.COLOR_GREEN), Map.entry("COLOR_GRAY", MapColor.COLOR_GRAY),
            Map.entry("COLOR_BROWN", MapColor.COLOR_BROWN), Map.entry("COLOR_BLACK", MapColor.COLOR_BLACK),
            Map.entry("COLOR_BLUE", MapColor.COLOR_BLUE), Map.entry("COLOR_YELLOW", MapColor.COLOR_YELLOW),
            Map.entry("YELLOW", MapColor.COLOR_YELLOW),
            Map.entry("COLOR_PINK", MapColor.COLOR_PINK), Map.entry("COLOR_PURPLE", MapColor.COLOR_PURPLE),
            Map.entry("COLOR_CYAN", MapColor.COLOR_CYAN));

    static final Map<String, SoundType> SOUND_TYPES = Map.ofEntries(
            Map.entry("WOOD", SoundType.WOOD), Map.entry("GRASS", SoundType.GRASS), Map.entry("STONE", SoundType.STONE),
            Map.entry("GLASS", SoundType.GLASS), Map.entry("METAL", SoundType.METAL),
            Map.entry("AZALEA_LEAVES", SoundType.AZALEA_LEAVES), Map.entry("WOOL", SoundType.WOOL),
            Map.entry("GRAVEL", SoundType.GRAVEL), Map.entry("NETHER_WART", SoundType.NETHER_WART),
            Map.entry("SHROOMLIGHT", SoundType.SHROOMLIGHT), Map.entry("SCAFFOLDING", SoundType.SCAFFOLDING),
            Map.entry("VINE", SoundType.VINE), Map.entry("SLIME_BLOCK", SoundType.SLIME_BLOCK),
            Map.entry("SNOW", SoundType.SNOW));

    private BlockPropertyTables() {
    }

    static SoundType customSound(Map<String, String> events) {
        return new SoundType(1.0F, 1.0F, event(events, "break"), event(events, "step"), event(events, "place"),
                event(events, "hit"), event(events, "fall"));
    }

    private static SoundEvent event(Map<String, String> events, String key) {
        return SoundEvent.createVariableRangeEvent(ResourceLocation.parse(events.get(key)));
    }

    /**
     * 方块 {@code harvest.level} 判定使用的工具采掘等级：自定义 {@link ToolTierDefinition} 直接读声明等级，
     * 其余原版及外部 {@link Tier} 按 {@code getIncorrectBlocksForDrops()} 对应到 0–4 档位。
     */
    static int toolLevel(Tier tier) {
        if (tier instanceof ToolTierDefinition defined) {
            return defined.level();
        }
        if (tier.getIncorrectBlocksForDrops() == BlockTags.INCORRECT_FOR_NETHERITE_TOOL) {
            return 4;
        }
        if (tier.getIncorrectBlocksForDrops() == BlockTags.INCORRECT_FOR_DIAMOND_TOOL) {
            return 3;
        }
        if (tier.getIncorrectBlocksForDrops() == BlockTags.INCORRECT_FOR_IRON_TOOL) {
            return 2;
        }
        if (tier.getIncorrectBlocksForDrops() == BlockTags.INCORRECT_FOR_STONE_TOOL) {
            return 1;
        }
        return 0;
    }

    /** 按声音类型与方块组合派生的 BlockSetType：1.21.1 的门、活板门与按钮构造器会用它的声音覆盖 Properties 的声音。 */
    static BlockSetType setType(String name, BlockSetType base, SoundType sound, BlockSetType.PressurePlateSensitivity sensitivity) {
        return BlockSetType.register(new BlockSetType(name, base.canOpenByHand(), base.canOpenByWindCharge(),
                base.canButtonBeActivatedByArrows(), sensitivity, sound, base.doorClose(), base.doorOpen(),
                base.trapdoorClose(), base.trapdoorOpen(), base.pressurePlateClickOff(), base.pressurePlateClickOn(),
                base.buttonClickOff(), base.buttonClickOn()));
    }
}
