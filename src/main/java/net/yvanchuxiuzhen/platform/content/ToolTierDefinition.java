package net.yvanchuxiuzhen.platform.content;

import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.yvanchuxiuzhen.platform.ModId;

/**
 * 模组工具的材料等级定义：保存耐久、挖掘速度、攻击加成、采掘等级、附魔值与修复材料，
 * 并将等级对应到 1.21.1 原版“不可正确采掘”方块标签（0 木、1 石、2 铁、3 钻石、4 及以上下界合金）。
 */
public record ToolTierDefinition(int uses, float speed, float damageBonus, int level, int enchantability, List<String> repair) implements Tier {
    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return damageBonus;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return switch (Math.min(level, 4)) {
            case 0 -> BlockTags.INCORRECT_FOR_WOODEN_TOOL;
            case 1 -> BlockTags.INCORRECT_FOR_STONE_TOOL;
            case 2 -> BlockTags.INCORRECT_FOR_IRON_TOOL;
            case 3 -> BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
            default -> BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
        };
    }

    @Override
    public int getEnchantmentValue() {
        return enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return ingredient(repair);
    }

    /** 内容表中的修复材料短名默认属于本模组，带命名空间的完整 ID 按声明解析。 */
    static Ingredient ingredient(List<String> ids) {
        return ids.isEmpty() ? Ingredient.EMPTY
                : Ingredient.of(ids.stream()
                        .map(id -> id.contains(":") ? ResourceLocation.parse(id) : ResourceLocation.fromNamespaceAndPath(ModId.VALUE, id))
                        .map(BuiltInRegistries.ITEM::get).toArray(ItemLike[]::new));
    }

    public static ToolTierDefinition of(ItemRow.ToolTierRow row) {
        return new ToolTierDefinition(row.uses(), row.speed(), row.damageBonus(), row.level(), row.enchantability(), row.repair().orElse(List.of()));
    }
}
