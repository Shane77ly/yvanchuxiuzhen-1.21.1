package net.yvanchuxiuzhen.system.lianqi;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement;
import net.yvanchuxiuzhen.system.lianqi.api.Lianqi;
import net.yvanchuxiuzhen.system.lianqi.api.LianqiBlueprint;
import net.yvanchuxiuzhen.system.lianqi.content.BlueprintTableBlockEntity;
import net.yvanchuxiuzhen.system.material.api.MaterialDefinition;
import net.yvanchuxiuzhen.system.material.api.MaterialInstance;
import net.yvanchuxiuzhen.system.material.api.Materials;

/** 天道图纸台按九个实际材料栈计算预览，再把材料清单写入原槽载体。 */
public final class BlueprintTableRuntime {
    private BlueprintTableRuntime() {
    }

    /** 每次开窗重置来源指定的一百九十一栈材料，保留目录末尾十九槽。 */
    public static void populate(BlueprintTableBlockEntity table) {
        int slot = 13;
        for (int[] range : new int[][] {{1, 146}, {181, 189}, {201, 209}, {211, 219}, {221, 229}, {231, 239}}) {
            for (int material = range[0]; material <= range[1]; material++) {
                ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ModId.VALUE,
                        String.format(Locale.ROOT, "cailiao_%03d", material));
                table.setItem(slot++, new ItemStack(BuiltInRegistries.ITEM.get(id), 64));
            }
        }
        table.changed();
    }

    /** 预览逐条处理完整材料定义并逐次截断整数，不消耗输入，也不写附魔总数字段。 */
    public static void refresh(BlueprintTableBlockEntity table) {
        EquipmentRefinement.Mutable raw = EquipmentRefinement.mutable();
        Accumulator accumulator = new Accumulator(raw);
        double weight = 0;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack input = table.getItem(slot);
            MaterialDefinition definition = Materials.definition(input);
            if (definition == null) continue;
            int unitWeight = definition.fixedWeight().orElse(0);
            weight += unitWeight * input.getCount();
            accumulator.add(definition, Materials.instance(input), input.getCount());
        }
        raw.setWeightNum((int) weight);
        derive(raw);
        type(raw, table.getItem(10));
        grade(raw);
        table.setPreviewData(raw.toImmutable());
        table.changed();
    }

    /** 保存沿用载体原有组件，将九槽配方写入根字段，并把载体栈数量设为一。 */
    public static void save(BlueprintTableBlockEntity table, String inputName) {
        refresh(table);
        EquipmentRefinement.Mutable raw = table.previewData().toMutable();
        ItemStack template = table.getItem(10);
        type(raw, template);
        ItemStack result = table.getItem(9).copy();
        String nameText = inputName.isEmpty() ? template.getDisplayName().getString() : inputName;
        Component name = inputName.isEmpty() ? template.getHoverName().copy()
                : Component.literal(inputName.replace("[", "").replace("]", ""));
        String nameComponentJson = Component.Serializer.toJson(name, table.getLevel().registryAccess());
        String itemDescription = table.getItem(11).getDisplayName().getString();
        String itemDescriptionJson = Component.Serializer.toJson(
                Component.literal("[").append(table.getItem(11).getHoverName().copy()).append("]"), table.getLevel().registryAccess());
        List<LianqiBlueprint.Ingredient> ingredients = new ArrayList<>(9);
        for (int slot = 0; slot < 9; slot++) {
            ItemStack ingredient = table.getItem(slot);
            String componentJson = Component.Serializer.toJson(
                    Component.literal("[").append(ingredient.getHoverName().copy()).append("]"), table.getLevel().registryAccess());
            ingredients.add(new LianqiBlueprint.Ingredient(BuiltInRegistries.ITEM.getKey(ingredient.getItem()).toString(),
                    ingredient.getDisplayName().getString(), componentJson, ingredient.getCount()));
        }
        String sourceCarrierId = Lianqi.blueprint(result).map(LianqiBlueprint::sourceCarrierId).orElse("");
        Lianqi.setBlueprint(result, new LianqiBlueprint(nameText, nameComponentJson, "",
                BuiltInRegistries.ITEM.getKey(template.getItem()).toString(), itemDescription, itemDescriptionJson,
                raw.type(), raw.itemLevel(), raw.itemLevelNum(),
                sourceCarrierId, ingredients));
        result.setCount(1);
        table.setItem(9, result);
        table.changed();
    }

    private static void type(EquipmentRefinement.Mutable raw, ItemStack template) {
        String type;
        if (template.getItem() instanceof SwordItem || tagged(template, ModId.VALUE, "wuqi")) type = "武器";
        else if (tagged(template, ModId.VALUE, "fabao")) type = "法宝";
        else if (tagged(template, ModId.VALUE, "toukui") || tagged(template, "minecraft", "head_armor")) type = "头盔";
        else if (tagged(template, ModId.VALUE, "xiongjia") || tagged(template, "minecraft", "chest_armor")) type = "胸甲";
        else if (tagged(template, ModId.VALUE, "kuzi") || tagged(template, "minecraft", "leg_armor")) type = "裤子";
        else if (tagged(template, ModId.VALUE, "zhanxve") || tagged(template, "minecraft", "foot_armor")) type = "战靴";
        else if (tagged(template, ModId.VALUE, "headornaments")) type = "头饰";
        else if (tagged(template, ModId.VALUE, "necklaceornaments")) type = "项坠";
        else if (tagged(template, ModId.VALUE, "handornaments")) type = "手饰";
        else if (tagged(template, ModId.VALUE, "beltornaments")) type = "腰饰";
        else return;
        raw.setType(type);
    }

    private static boolean tagged(ItemStack stack, String namespace, String path) {
        return stack.is(ItemTags.create(ResourceLocation.fromNamespaceAndPath(namespace, path)));
    }

    private static void grade(EquipmentRefinement.Mutable raw) {
        int grade = 41;
        for (int value = 41; value >= 0; value--) {
            if ((int) raw.expNum() >= (value == 0 ? 1 : value * 100)) {
                grade = value;
                break;
            }
        }
        String name;
        if (grade == 41) name = "超品";
        else if (grade == 0) name = "不入品";
        else name = new String[] {"黄阶", "玄阶", "地阶", "天阶"}[(grade - 1) / 10]
                    + new String[] {"一", "二", "三", "四", "五", "六", "七", "八", "九", "十"}[(grade - 1) % 10] + "级";
        raw.setItemLevel(name);
        raw.setItemLevelNum(grade);
    }

    private static void derive(EquipmentRefinement.Mutable raw) {
        int weight = raw.weightNum();
        double factor = weight > 150 ? 0 : weight >= 140 ? .1 : weight >= 130 ? .4
                : weight >= 120 ? .65 : weight >= 110 ? .85 : weight > 100 ? .95 : 1;
        if (raw.heaNum() > 0) raw.setHealthMax((int) (Math.floor(raw.heaNum() * factor / 100) * 10));
        if (raw.heaRecNum() > 0) raw.setHealthRec((int) Math.floor(raw.heaRecNum() * factor / 100));
        if (raw.powerNum() > 0) raw.setPowerMax((int) (Math.floor(raw.powerNum() * factor / 100) * 40));
        if (raw.powerRecNum() > 0) raw.setPowerRec((int) Math.floor(raw.powerRecNum() * factor / 100));
        if (raw.jingNum() > 0) raw.setSoulMax((int) (Math.floor(raw.jingNum() * factor / 100) * 40));
        if (raw.jingRecNum() > 0) raw.setSoulRec((int) Math.floor(raw.jingRecNum() * factor / 100));
        if (raw.attNum() > 0) raw.setPhysicalAttack((int) Math.floor(raw.attNum() / 100));
        if (raw.attDefNum() > 0) raw.setPhysicalDefense((int) Math.floor(raw.attDefNum() * factor / 100));
        if (raw.manaNum() > 0) raw.setSpellAttack((int) Math.floor(raw.manaNum() * factor / 100));
        if (raw.manaDefNum() > 0) raw.setSpellDefense((int) Math.floor(raw.manaDefNum() * factor / 100));
        if (raw.soulNum() > 0) raw.setSoulAttack((int) Math.floor(raw.soulNum() * factor / 100));
        if (raw.soulDefNum() > 0) raw.setSoulDefense((int) Math.floor(raw.soulDefNum() * factor / 100));
        if (raw.armorNum() > 0) raw.setArmor((int) Math.floor(raw.armorNum() / 100));
        if (raw.armorToughness() > 0) raw.setToughness((int) Math.floor(raw.armorToughness() / 100));
        if (raw.speNum() > 0) raw.setMoveSpeed(Math.floor(raw.speNum() / 100) * .05);
        if (raw.attSpeedNum() > 0) raw.setAttackSpeed(Math.floor(raw.attSpeedNum() / 100) * .05);
        if (raw.knockbackNum() > 0) raw.setKnockbackResistance(Math.floor(raw.knockbackNum() / 100) * .05);
        double penalty = weight > 150 ? 1 : weight >= 140 ? .9 : weight >= 130 ? .6
                : weight >= 120 ? .35 : weight >= 110 ? .15 : weight > 100 ? .05 : 0;
        if (weight >= 110) {
            raw.setAttackSpeed(-penalty);
            raw.setMoveSpeed(-penalty);
        } else if (weight > 100) {
            raw.setAttackSpeed(raw.attackSpeed() - penalty);
            raw.setMoveSpeed(raw.moveSpeed() - penalty);
        }
        if (weight > 100) raw.setKnockbackResistance(raw.knockbackResistance() + penalty);
    }

    /** 未识别属性沿用上次工作值；附魔只按名称合并，命名空间保留首次出现值。 */
    private static final class Accumulator {
        private final EquipmentRefinement.Mutable raw;
        private int enchantments;
        private double attribute;

        private Accumulator(EquipmentRefinement.Mutable raw) {
            this.raw = raw;
        }

        private void add(MaterialDefinition definition, MaterialInstance instance, int count) {
            int level = Math.max(1, instance.level());
            int quality = instance.quality();
            // 2026-11-23 负责人裁定：中品(quality=2)系数由来源 0.85 调整为 1.00
            double multiplier = quality == 4 ? 1.15 : quality == 3 ? 1.05 : quality == 2 ? 1.0 : quality == 1 ? .95 : .85;
            for (MaterialDefinition.Entry entry : definition.entries()) {
                String name = entry.name();
                if (entry.namespace().equals("attribute")) {
                    attribute = switch (name) {
                        case "heanum" -> 3 * level + 5 * Math.floor(level / 10.0);
                        case "powernum", "jingnum" -> 10 * level + 10 * Math.floor(level / 10.0) + 8;
                        case "attnum", "mananum", "soulnum" -> 6 * level + 4 * Math.floor(level / 10.0) + 22;
                        case "attdefnum", "manadefnum", "souldefnum" -> 1.5 * level + Math.floor(level / 10.0) + 6;
                        case "spenum", "expnum" -> 5 * level;
                        case "attspeednum", "knockbacknum" -> 2 * level + 8;
                        case "armortoughness", "armnum" -> level;
                        default -> attribute;
                    };
                    attribute *= multiplier;
                    attribute *= definition.fixedWeight().orElse(0);
                    attribute *= .2;
                    raw.setRawAttribute(name, (int) ((int) raw.rawAttribute(name) + attribute * count));
                } else if (entry.namespace().equals("teshu")) {
                    raw.addTrait(name);
                } else if (!entry.namespace().isEmpty()) {
                    double amount = (level + 5) * multiplier;
                    amount *= definition.fixedWeight().orElse(0);
                    amount *= .2;
                    for (int group = 0; group <= enchantments; group++) {
                        EquipmentRefinement.EnchantmentSlot existing = raw.enchantment(group);
                        if (existing.name().isEmpty()) {
                            raw.setEnchantment(group, name, entry.namespace(), (int) (amount * count));
                            enchantments++;
                            break;
                        } else if (existing.name().equals(name)) {
                            raw.setEnchantment(group, existing.name(), existing.namespace(),
                                    (int) ((int) existing.levelValue() + amount * count));
                            break;
                        }
                    }
                } else break;
            }
        }
    }
}
