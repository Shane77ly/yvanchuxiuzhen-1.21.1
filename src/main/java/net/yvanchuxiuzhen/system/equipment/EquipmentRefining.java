package net.yvanchuxiuzhen.system.equipment;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.equipment.api.BenmingData;
import net.yvanchuxiuzhen.system.equipment.api.Equipment;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentProduct;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentProduct.Enchantment;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentProduct.Materials;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentProperties;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentProperties.Value;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement.EnchantmentSlot;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement.Identity;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement.RawCombat;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentRefinement.RawPools;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentStats;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentStats.Recovery;
import net.yvanchuxiuzhen.system.equipment.data.EquipmentData;

/** 自然炼器结果的数值转换、原生属性与实例写入；炉次和材料消费由炼器系统负责。 */
public final class EquipmentRefining {
    private static final int[] REVERSED_EXPERIENCE = {50, 80, 96, 112, 128, 144, 160, 176, 192, 208, 224,
            256, 288, 320, 352, 384, 416, 448, 480, 512, 544, 592, 640, 688, 736, 784, 832, 880, 928,
            976, 1024, 1088, 1152, 1216, 1280, 1344, 1408, 1472, 1536, 1600, 1664, 1728};

    private EquipmentRefining() {
    }

    public static ItemStack create(HolderLookup.Provider registries, EquipmentRefinement recipe,
                                   EquipmentRefinement raw, ItemStack previous) {
        EquipmentRefinement.Mutable data = raw.toMutable();
        Identity recipeId = recipe.identity();
        data.setRecipeName(recipeId.recipeName());
        data.setItemId(recipeId.itemId());
        data.setDescription(recipeId.description());
        data.setType(recipeId.type());
        data.setRecipeNameComponent(recipeId.recipeNameComponent());
        data.setDescriptionComponent(recipeId.descriptionComponent());
        convert(data);
        Item item = BuiltInRegistries.ITEM.get(targetId(data.itemId().toLowerCase(Locale.ENGLISH)));
        if (item == Items.AIR) return ItemStack.EMPTY;
        ItemStack stack = new ItemStack(item);
        boolean weapon = stack.is(tag("wuqi")) || stack.is(tag("fabao"));
        EquipmentSlotGroup slot = weapon ? EquipmentSlotGroup.MAINHAND : switch (data.type()) {
            case "头盔" -> EquipmentSlotGroup.HEAD;
            case "胸甲" -> EquipmentSlotGroup.CHEST;
            case "裤子" -> EquipmentSlotGroup.LEGS;
            case "战靴" -> EquipmentSlotGroup.FEET;
            default -> null;
        };
        if (slot == null && (data.healthMax() > 0 || data.moveSpeed() != 0
                || data.attackSpeed() != 0 || (int) data.knockbackResistance() > 0
                || data.armor() > 0 || data.toughness() > 0)) return ItemStack.EMPTY;
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS, modifiers(data, weapon, slot));

        Map<String, Value> root = new LinkedHashMap<>();
        // 来源先在放置结果时写顶层等级，随后才计算嵌套等级；升级保留旧等级，首次制作通常为0。
        root.put("item_level_num", Value.integer(data.itemLevelNum()));
        if (!previous.isEmpty()) copyBenming(previous, stack, root);
        List<Enchantment> enchantments = enchant(registries, stack, data);
        String name = data.recipeName();
        if (previous.isEmpty() || !name.isEmpty()) {
            name = name.replace("[", "").replace("]", "");
            if (!previous.isEmpty()) data.setRecipeName(name);
            Component displayName = !data.recipeNameComponent().isEmpty()
                    ? Component.Serializer.fromJson(data.recipeNameComponent(), registries)
                    : Component.literal(name);
            stack.set(DataComponents.CUSTOM_NAME, withoutNameBrackets(displayName));
        }
        int level = sourceLevel((int) data.expNum());
        data.setItemLevelNum(level);
        data.setItemLevel(grade(level));
        EquipmentRefinement refinement = data.toImmutable();
        stack.set(EquipmentData.REFINEMENT.get(), refinement);
        stack.set(EquipmentData.PROPERTIES.get(), new EquipmentProperties(root));
        stack.set(EquipmentData.STATS.get(), refinement.stats());
        stack.set(EquipmentData.PRODUCT.get(), new EquipmentProduct(data.itemId(), data.recipeName(),
                data.description(), data.type(), data.itemLevel(),
                level, (int) data.expNum(), data.weightNum(), materialProjection(refinement.rawPools(), refinement.rawCombat()),
                data.enchantmentCount(), enchantments));
        return stack;
    }

    /** 成品名称沿来源移除文本方括号，保留翻译键、参数结构及各段样式供客户端解析。 */
    private static Component withoutNameBrackets(Component component) {
        ComponentContents contents = component.getContents();
        if (contents instanceof PlainTextContents text) {
            contents = PlainTextContents.create(text.text().replace("[", "").replace("]", ""));
        } else if (contents instanceof TranslatableContents translation) {
            Object[] arguments = translation.getArgs().clone();
            for (int index = 0; index < arguments.length; index++) {
                if (arguments[index] instanceof Component argument) arguments[index] = withoutNameBrackets(argument);
                else if (arguments[index] instanceof String text) arguments[index] = text.replace("[", "").replace("]", "");
            }
            String fallback = translation.getFallback();
            contents = new TranslatableContents(translation.getKey(),
                    fallback == null ? null : fallback.replace("[", "").replace("]", ""), arguments);
        }
        MutableComponent result = MutableComponent.create(contents).setStyle(component.getStyle());
        for (Component sibling : component.getSiblings()) result.append(withoutNameBrackets(sibling));
        return result;
    }

    /** 新炉次读取完整累计量，宝箱实例按已有字段重建；两种来源均执行升级前的整数反推。 */
    public static EquipmentRefinement materials(ItemStack stack) {
        EquipmentRefinement.Mutable data = storedRecord(stack);
        if (!stack.has(EquipmentData.REFINEMENT.get()) && !stack.has(EquipmentData.PRODUCT.get())) return data.toImmutable();
        data.setStats(stack.getOrDefault(EquipmentData.STATS.get(), EquipmentStats.EMPTY));
        return prepareUpgrade(data).toImmutable();
    }

    /** 淬毒沿来源先增加总数再写该序号，保留已有累计量、编号空缺与其他实例字段。 */
    public static void recordPoisonEnchantment(ItemStack stack, String enchantmentPath) {
        EquipmentRefinement.Mutable data = storedRecord(stack);
        int slot = data.enchantmentCount() + 1;
        data.setEnchantmentCount(slot);
        data.setEnchantment(slot, enchantmentPath, ModId.VALUE, 100);
        stack.set(EquipmentData.REFINEMENT.get(), data.toImmutable());
        EquipmentProduct product = stack.get(EquipmentData.PRODUCT.get());
        if (product != null) {
            List<Enchantment> enchantments = new ArrayList<>(product.enchantments());
            enchantments.removeIf(enchantment -> enchantment.slot() == slot);
            enchantments.add(new Enchantment(slot, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, enchantmentPath), 1));
            stack.set(EquipmentData.PRODUCT.get(), new EquipmentProduct(product.itemId(), product.name(), product.description(),
                    product.type(), product.grade(), product.level(), product.experience(), product.weight(), product.materials(),
                    slot, enchantments));
        }
    }

    /** 从持久实例读取完整记录；宝箱成品的投影只还原已有字段，不执行升级反推。 */
    private static EquipmentRefinement.Mutable storedRecord(ItemStack stack) {
        EquipmentRefinement refinement = stack.get(EquipmentData.REFINEMENT.get());
        if (refinement != null) return refinement.toMutable();
        EquipmentProduct product = stack.get(EquipmentData.PRODUCT.get());
        if (product == null) return EquipmentRefinement.mutable();
        EquipmentRefinement.Mutable data = EquipmentRefinement.mutable();
        data.setRecipeName(product.name());
        data.setItemId(product.itemId());
        data.setDescription(product.description());
        data.setType(product.type());
        data.setItemLevel(product.grade());
        data.setItemLevelNum(product.level());
        data.setExpNum(product.experience());
        data.setWeightNum(product.weight());
        Materials material = product.materials();
        data.setAttNum((int) material.physicalAttack());
        data.setManaNum((int) material.spellAttack());
        data.setSoulNum((int) material.soulAttack());
        data.setHeaNum((int) material.health());
        data.setPowerNum((int) material.power());
        data.setJingNum((int) material.soul());
        data.setArmorNum((int) material.armor());
        data.setAttDefNum((int) material.physicalDefense());
        data.setManaDefNum((int) material.spellDefense());
        data.setSoulDefNum((int) material.soulDefense());
        data.setKnockbackNum(material.knockbackResistance());
        data.setAttSpeedNum(material.attackSpeed());
        data.setSpeNum(material.moveSpeed());
        data.setEnchantmentCount(product.enchantmentCount());
        for (Enchantment enchantment : product.enchantments()) {
            data.setEnchantment(enchantment.slot(), enchantment.id().getPath(),
                    enchantment.id().getNamespace(), enchantment.level() * 100);
        }
        data.setStats(stack.getOrDefault(EquipmentData.STATS.get(), EquipmentStats.EMPTY));
        return data;
    }

    /** 本命培养同时推进最终攻击与对应原料，原料沿用来源getInt后加100的取整。 */
    static void cultivateAttack(ItemStack stack, boolean spell) {
        EquipmentStats current = stack.getOrDefault(EquipmentData.STATS.get(), EquipmentStats.EMPTY);
        EquipmentStats next = spell ? current.addSpellAttack(1) : current.addSoulAttack(1);
        stack.set(EquipmentData.STATS.get(), next);
        EquipmentRefinement refinement = stack.get(EquipmentData.REFINEMENT.get());
        if (refinement != null) {
            stack.set(EquipmentData.REFINEMENT.get(), refinement.withCultivatedAttack(
                    spell, spell ? next.spellAttack() : next.soulAttack()));
        }
        EquipmentProduct product = stack.get(EquipmentData.PRODUCT.get());
        if (product != null) {
            Materials raw = product.materials();
            Materials materials = new Materials(raw.physicalAttack(), spell ? Mth.floor(raw.spellAttack()) + 100 : raw.spellAttack(),
                    spell ? raw.soulAttack() : Mth.floor(raw.soulAttack()) + 100, raw.health(), raw.power(), raw.soul(),
                    raw.armor(), raw.physicalDefense(), raw.spellDefense(), raw.soulDefense(),
                    raw.knockbackResistance(), raw.attackSpeed(), raw.moveSpeed());
            stack.set(EquipmentData.PRODUCT.get(), new EquipmentProduct(product.itemId(), product.name(), product.description(),
                    product.type(), product.grade(), product.level(), product.experience(), product.weight(), materials,
                    product.enchantmentCount(), product.enchantments()));
        }
    }

    private static EquipmentRefinement.Mutable prepareUpgrade(EquipmentRefinement.Mutable data) {
        if ((int) data.expNum() == 0) {
            data.setExpNum(REVERSED_EXPERIENCE[Math.min(data.itemLevelNum(), 41)]);
        }
        if ((int) data.heaNum() == 0) data.setHeaNum(data.healthMax() / 5 * 100);
        if ((int) data.heaRecNum() == 0) data.setHeaRecNum(data.healthRec() * 100);
        if ((int) data.powerNum() == 0) data.setPowerNum(data.powerMax() / 40 * 100);
        if ((int) data.powerRecNum() == 0) data.setPowerRecNum(data.powerRec() * 100);
        if ((int) data.jingNum() == 0) data.setJingNum(data.soulMax() / 40 * 100);
        if ((int) data.jingRecNum() == 0) data.setJingRecNum(data.soulRec() * 100);
        if ((int) data.attNum() == 0) data.setAttNum(data.physicalAttack() * 100);
        if ((int) data.attDefNum() == 0) data.setAttDefNum(data.physicalDefense() * 100);
        if ((int) data.manaNum() == 0) data.setManaNum(data.spellAttack() * 100);
        if ((int) data.manaDefNum() == 0) data.setManaDefNum(data.spellDefense() * 100);
        if ((int) data.soulNum() == 0) data.setSoulNum(data.soulAttack() * 100);
        if ((int) data.soulDefNum() == 0) data.setSoulDefNum(data.soulDefense() * 100);
        if ((int) data.speNum() == 0) data.setSpeNum((int) ((int) data.moveSpeed() / .05 * 100));
        if ((int) data.armorNum() == 0) data.setArmorNum(data.armor() * 100);
        if ((int) data.armorToughness() == 0) data.setArmorToughness(data.toughness() * 100);
        if ((int) data.attSpeedNum() == 0) data.setAttSpeedNum((int) ((int) data.attackSpeed() / .05 * 100));
        if ((int) data.knockbackNum() == 0) data.setKnockbackNum((int) ((int) data.knockbackResistance() / .05 * 100));
        return data;
    }

    private static void convert(EquipmentRefinement.Mutable data) {
        int weight = data.weightNum();
        double scale = weight > 150 ? 0 : weight >= 140 ? .1 : weight >= 130 ? .4 : weight >= 120 ? .65
                : weight >= 110 ? .85 : weight > 100 ? .95 : 1;
        if (data.heaNum() > 0) data.setHealthMax((int) (Math.floor(data.heaNum() * scale / 100) * 5));
        if (data.heaRecNum() > 0) data.setHealthRec((int) Math.floor(data.heaRecNum() * scale / 100));
        if (data.powerNum() > 0) data.setPowerMax((int) (Math.floor(data.powerNum() * scale / 100) * 40));
        if (data.powerRecNum() > 0) data.setPowerRec((int) Math.floor(data.powerRecNum() * scale / 100));
        if (data.jingNum() > 0) data.setSoulMax((int) (Math.floor(data.jingNum() * scale / 100) * 40));
        if (data.jingRecNum() > 0) data.setSoulRec((int) Math.floor(data.jingRecNum() * scale / 100));
        if (data.attNum() > 0) data.setPhysicalAttack((int) Math.floor(data.attNum() / 100));
        if (data.attDefNum() > 0) data.setPhysicalDefense((int) Math.floor(data.attDefNum() * scale / 100));
        if (data.manaNum() > 0) data.setSpellAttack((int) Math.floor(data.manaNum() * scale / 100));
        if (data.manaDefNum() > 0) data.setSpellDefense((int) Math.floor(data.manaDefNum() * scale / 100));
        if (data.soulNum() > 0) data.setSoulAttack((int) Math.floor(data.soulNum() * scale / 100));
        if (data.soulDefNum() > 0) data.setSoulDefense((int) Math.floor(data.soulDefNum() * scale / 100));
        if (data.speNum() > 0) data.setMoveSpeed(Math.floor(data.speNum() / 100) * .05);
        if (data.armorNum() > 0) data.setArmor((int) Math.floor(data.armorNum() / 100));
        if (data.armorToughness() > 0) data.setToughness((int) Math.floor(data.armorToughness() / 100));
        if (data.attSpeedNum() > 0) data.setAttackSpeed(Math.floor(data.attSpeedNum() / 100) * .05);
        if (data.knockbackNum() > 0) data.setKnockbackResistance(Math.floor(data.knockbackNum() / 100) * .05);
        if (weight > 100) {
            double penalty = weight > 150 ? 1 : weight >= 140 ? .9 : weight >= 130 ? .6
                    : weight >= 120 ? .35 : weight >= 110 ? .15 : .05;
            data.setAttackSpeed(weight >= 110 ? -penalty : data.attackSpeed() - penalty);
            data.setMoveSpeed(weight >= 110 ? -penalty : data.moveSpeed() - penalty);
            data.setKnockbackResistance(data.knockbackResistance() + penalty);
        }
    }

    private static ItemAttributeModifiers modifiers(EquipmentRefinement.Mutable data, boolean weapon, EquipmentSlotGroup slot) {
        ItemAttributeModifiers.Builder builder = ItemAttributeModifiers.builder();
        if (weapon) add(builder, Attributes.ATTACK_SPEED, "attack_speed_base", -2.6, AttributeModifier.Operation.ADD_VALUE, slot);
        if (data.attackSpeed() != 0) add(builder, Attributes.ATTACK_SPEED, "attack_speed", data.attackSpeed(), AttributeModifier.Operation.ADD_MULTIPLIED_BASE, slot);
        if (data.moveSpeed() != 0) add(builder, Attributes.MOVEMENT_SPEED, "move_speed", data.moveSpeed(), AttributeModifier.Operation.ADD_MULTIPLIED_BASE, slot);
        if ((int) data.knockbackResistance() > 0) add(builder, Attributes.KNOCKBACK_RESISTANCE, "knockback",
                weapon ? (int) data.knockbackResistance() : data.knockbackResistance(), AttributeModifier.Operation.ADD_MULTIPLIED_BASE, slot);
        if (data.armor() > 0) add(builder, Attributes.ARMOR, "armor", data.armor(), AttributeModifier.Operation.ADD_VALUE, slot);
        if (data.toughness() > 0) add(builder, Attributes.ARMOR_TOUGHNESS, "toughness", data.toughness(), AttributeModifier.Operation.ADD_VALUE, slot);
        // Q17：生命与物攻由统一最终值写入原生基础属性，只计算一次。
        return builder.build();
    }

    private static void add(ItemAttributeModifiers.Builder builder, Holder<Attribute> attribute, String name, double amount,
                            AttributeModifier.Operation operation, EquipmentSlotGroup slot) {
        builder.add(attribute, new AttributeModifier(ResourceLocation.fromNamespaceAndPath(ModId.VALUE,
                "equipment/refining/" + slot.getSerializedName() + "/" + name), amount, operation), slot);
    }

    private static List<Enchantment> enchant(HolderLookup.Provider registries, ItemStack stack, EquipmentRefinement.Mutable data) {
        double weight = data.weightNum();
        double scale = weight >= 150 ? 0 : weight >= 140 ? .2 : weight >= 130 ? .5 : weight >= 120 ? .75 : weight >= 110 ? .9 : 1;
        List<Enchantment> enchantments = new ArrayList<>();
        for (int index = 0; index < data.enchantmentCount(); index++) {
            EnchantmentSlot entry = data.enchantment(index);
            int level = (int) Math.floor(entry.levelValue() * scale / 100);
            if (level < 1) continue;
            int slot = index;
            ResourceLocation sourceId = ResourceLocation.fromNamespaceAndPath(entry.namespace(), entry.name());
            registries.lookupOrThrow(Registries.ENCHANTMENT)
                    .get(ResourceKey.create(Registries.ENCHANTMENT, targetId(sourceId)))
                    .ifPresent(holder -> {
                        stack.enchant(holder, level);
                        enchantments.add(new Enchantment(slot, sourceId, level));
                    });
        }
        return enchantments;
    }

    private static void copyBenming(ItemStack previous, ItemStack stack, Map<String, Value> root) {
        EquipmentProperties properties = Equipment.properties(previous);
        BenmingData progress = previous.get(EquipmentData.BENMING.get());
        int level = progress == null ? (int) properties.number("benminglevel") : progress.level();
        int experience = progress == null ? (int) properties.number("benmingexp") : Mth.floor(progress.experience());
        int maximum = progress == null ? (int) properties.number("benmingexpmax") : Mth.floor(progress.experienceMax());
        root.put("belongToMasterUUID", Value.text(Equipment.ownerId(previous)));
        root.put("benminglevel", Value.integer(level));
        root.put("benmingexpmax", Value.integer(maximum));
        root.put("benmingexp", Value.integer(experience));
        stack.set(EquipmentData.BENMING.get(), new BenmingData(level, experience, maximum));
    }

    private static Materials materialProjection(RawPools pools, RawCombat combat) {
        return new Materials(combat.attNum(), combat.manaNum(), combat.soulNum(),
                pools.heaNum(), pools.powerNum(), pools.jingNum(), combat.armorNum(),
                combat.attDefNum(), combat.manaDefNum(), combat.soulDefNum(),
                combat.knockbackNum(), combat.attSpeedNum(), combat.speNum());
    }

    private static int sourceLevel(int experience) {
        if (experience <= 0 || experience >= 4100) return 41;
        return experience / 100;
    }

    private static String grade(int level) {
        if (level == 41) return "超品";
        if (level == 0) return "不入品";
        return List.of("黄阶", "玄阶", "地阶", "天阶").get((level - 1) / 10)
                + List.of("十", "一", "二", "三", "四", "五", "六", "七", "八", "九").get(level % 10) + "级";
    }

    private static ResourceLocation targetId(String id) {
        return targetId(ResourceLocation.parse(id));
    }

    private static ResourceLocation targetId(ResourceLocation id) {
        return id.getNamespace().equals("yvanchuxitong") ? ResourceLocation.fromNamespaceAndPath(ModId.VALUE, id.getPath()) : id;
    }

    private static TagKey<Item> tag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, path));
    }
}
