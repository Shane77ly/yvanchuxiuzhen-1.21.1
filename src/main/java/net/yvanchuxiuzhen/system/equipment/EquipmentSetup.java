package net.yvanchuxiuzhen.system.equipment;

import java.util.function.Supplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.yvanchuxiuzhen.platform.content.ContentFiles;
import net.yvanchuxiuzhen.platform.content.ContentTables;
import net.yvanchuxiuzhen.platform.content.ItemRow;
import net.yvanchuxiuzhen.platform.content.ToolTierDefinition;
import net.yvanchuxiuzhen.platform.content.block.ContentBlock;
import net.yvanchuxiuzhen.platform.content.entity.EntityModelRow;
import net.yvanchuxiuzhen.system.equipment.content.BowWeaponItem;
import net.yvanchuxiuzhen.system.equipment.content.CustomArmorItem;
import net.yvanchuxiuzhen.system.equipment.content.DemonArmorItem;
import net.yvanchuxiuzhen.system.equipment.content.EquipmentGeoArmorItem;
import net.yvanchuxiuzhen.system.equipment.content.Fabao010Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao010huoyanItem;
import net.yvanchuxiuzhen.system.equipment.content.Fabao011Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao012Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao013Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao014Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao016Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao017Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao01701Entity;
import net.yvanchuxiuzhen.system.equipment.content.Fabao021Item;
import net.yvanchuxiuzhen.system.equipment.content.Fabao022Item;
import net.yvanchuxiuzhen.system.equipment.content.FabaoProjectileItem;
import net.yvanchuxiuzhen.system.equipment.content.FuchenItem;
import net.yvanchuxiuzhen.system.equipment.content.Gongjv001Item;
import net.yvanchuxiuzhen.system.equipment.content.Gongjv008Item;
import net.yvanchuxiuzhen.system.equipment.content.GongjvshechuItem;
import net.yvanchuxiuzhen.system.equipment.content.EquipmentMenus;
import net.yvanchuxiuzhen.system.equipment.content.EquipmentBlockEntities;
import net.yvanchuxiuzhen.system.equipment.content.JingxveItem;
import net.yvanchuxiuzhen.system.equipment.content.JewelryTableBlock;
import net.yvanchuxiuzhen.system.equipment.content.FlyingInstrumentEntity;
import net.yvanchuxiuzhen.system.equipment.content.FlyingInstrumentItem;
import net.yvanchuxiuzhen.system.equipment.content.HossuItem;
import net.yvanchuxiuzhen.system.equipment.content.ToolMachineEntity;
import net.yvanchuxiuzhen.system.equipment.data.EquipmentData;
import net.yvanchuxiuzhen.system.equipment.network.JewelryTableButtonPayload;
import net.yvanchuxiuzhen.system.equipment.projectile.Fabao010huoyan;
import net.yvanchuxiuzhen.system.equipment.projectile.Fuchen;
import net.yvanchuxiuzhen.system.equipment.projectile.KailingProjectile;
import net.yvanchuxiuzhen.system.equipment.projectile.Fabao014;
import net.yvanchuxiuzhen.system.equipment.projectile.FabaoProjectile;
import net.yvanchuxiuzhen.system.equipment.projectile.FabaoPoisonFields;
import net.yvanchuxiuzhen.system.skill.api.MountToggleFlightEvent;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationSecondEvent;

/**
 * 装备系统的启动装配，只在 Mod 构造时调用一次。
 */
public final class EquipmentSetup {
    private static final ContentTables CONTENT = new ContentTables("equipment")
            .blockFactory("equipment:shipintai", traits -> ContentBlock.create(traits, JewelryTableBlock::new));

    private EquipmentSetup() {
    }

    public static void register(IEventBus modBus) {
        EquipmentData.register(modBus);
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGH, false, CultivationSecondEvent.class, EquipmentRecalculation::onSecond);
        NeoForge.EVENT_BUS.addListener((MountToggleFlightEvent event) -> {
            if (event.vehicle() instanceof FlyingInstrumentEntity instrument) {
                instrument.setFlying(!instrument.flying());
            }
        });
        EquipmentMenus.register(modBus);
        EquipmentBlockEntities.register(modBus);
        modBus.addListener(EquipmentSetup::registerPayloads);
        CONTENT.itemFactory("equipment:fuchen", FuchenItem::new);
        CONTENT.itemFactory("equipment:fabao_010", Fabao010Item::new);
        CONTENT.itemFactory("equipment:fabao_010huoyan", Fabao010huoyanItem::new);
        CONTENT.itemFactory("equipment:fabao_017", Fabao017Item::new);
        CONTENT.itemFactory("equipment:jingxve", JingxveItem::new);
        CONTENT.itemFactory("equipment:gongjvshechu", GongjvshechuItem::new);
        for (FabaoProjectile.Kind kind : FabaoProjectile.Kind.values()) {
            CONTENT.itemFactory("equipment:" + kind.itemId(), (properties, tooltip) ->
                    new FabaoProjectileItem(kind, properties, tooltip));
        }
        for (String itemId : new String[]{"flyinginstrument_0101", "flyinginstrument_0201", "flyinginstrument_0301", "flyinginstrument_0401",
                "flyinginstrument_0501", "flyinginstrument_0601", "flyinginstrument_0701", "flyinginstrument_0801"}) {
            CONTENT.itemFactory("equipment:" + itemId, (properties, tooltip) ->
                    new FlyingInstrumentItem(FlyingInstrumentItem.definition(itemId), properties, tooltip));
        }
        for (ItemRow row : ContentFiles.read("content/equipment/items.json", ItemRow.CODEC)) {
            if (row.factory().equals("equipment:fabao_011")) {
                ToolTierDefinition tier = ToolTierDefinition.of(row.tool().orElseThrow().tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new Fabao011Item(tier, properties, tooltip));
            }
            if (row.factory().equals("equipment:fabao_012")) {
                ToolTierDefinition tier = ToolTierDefinition.of(row.tool().orElseThrow().tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new Fabao012Item(tier, properties, tooltip));
            }
            if (row.factory().equals("equipment:fabao_013")) {
                ToolTierDefinition tier = ToolTierDefinition.of(row.tool().orElseThrow().tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new Fabao013Item(tier, properties, tooltip));
            }
            if (row.factory().equals("equipment:fabao_014")) {
                CONTENT.itemFactory(row.factory(), Fabao014Item::new);
            }
            if (row.factory().equals("equipment:fabao_016")) {
                ToolTierDefinition tier = ToolTierDefinition.of(row.tool().orElseThrow().tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new Fabao016Item(tier, properties, tooltip));
            }
            if (row.factory().equals("equipment:fabao_021")) {
                CONTENT.itemFactory(row.factory(), Fabao021Item::new);
            }
            if (row.factory().equals("equipment:fabao_022")) {
                CONTENT.itemFactory(row.factory(), Fabao022Item::new);
            }
            if (row.factory().equals("equipment:gongjv_001")) {
                ToolTierDefinition tier = ToolTierDefinition.of(row.tool().orElseThrow().tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new Gongjv001Item(tier, properties, tooltip));
            }
            if (row.factory().equals("equipment:gongjv_008")) {
                ItemRow.Tool tool = row.tool().orElseThrow();
                ToolTierDefinition tier = ToolTierDefinition.of(tool.tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new Gongjv008Item(tier,
                        properties.attributes(ShovelItem.createAttributes(tier, tool.damage().orElseThrow(), tool.attackSpeed().orElseThrow())), tooltip));
            }
            if (row.factory().startsWith("equipment:weaponspeedbow_") || row.factory().startsWith("equipment:weaponlongbow_")) {
                ItemRow.Tool tool = row.tool().orElseThrow();
                ToolTierDefinition tier = ToolTierDefinition.of(tool.tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new BowWeaponItem(tier,
                        properties.attributes(SwordItem.createAttributes(tier, tool.damage().orElseThrow(), tool.attackSpeed().orElseThrow())),
                        tooltip));
            }
            if (row.factory().startsWith("equipment:weaponhossu_")) {
                ToolTierDefinition tier = ToolTierDefinition.of(row.tool().orElseThrow().tier());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new HossuItem(tier, properties, tooltip));
            }
            if (row.factory().startsWith("equipment:yaohua_0101_")) {
                ItemRow.Armor armor = row.armor().orElseThrow();
                ArmorItem.Type type = ArmorItem.Type.valueOf(armor.slot());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new DemonArmorItem(CONTENT.armorMaterial(armor.material()), type,
                        properties.durability(type.getDurability(row.durabilityMultiplier().orElseThrow()))));
            }
            if (row.factory().startsWith("equipment:armor_") || row.factory().startsWith("equipment:clothes_05_")
                    || row.factory().startsWith("equipment:clothes_19_")) {
                ItemRow.Armor armor = row.armor().orElseThrow();
                ArmorItem.Type type = ArmorItem.Type.valueOf(armor.slot());
                CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new EquipmentGeoArmorItem(CONTENT.armorMaterial(armor.material()), type,
                        properties.durability(type.getDurability(row.durabilityMultiplier().orElseThrow())), armor.material(), tooltip));
            }
            if (row.factory().equals("equipment:" + row.id()) && row.armor().isPresent()) {
                ItemRow.Armor armor = row.armor().get();
                CustomArmorItem.ModelSpec customSpec = CustomArmorItem.findSpec(row.id(), armor.material());
                if (customSpec != null) {
                    ArmorItem.Type type = ArmorItem.Type.valueOf(armor.slot());
                    CONTENT.itemFactory(row.factory(), (properties, tooltip) -> new CustomArmorItem(
                            CONTENT.armorMaterial(armor.material()), type,
                            properties.durability(type.getDurability(row.durabilityMultiplier().orElseThrow())),
                            customSpec, tooltip));
                }
            }
        }
        CONTENT.entity(Fuchen.ID, Fuchen::new);
        CONTENT.entity(Fabao010huoyan.ID, Fabao010huoyan::new);
        for (EntityModelRow model : ContentFiles.read("content/equipment/entity_models.json", EntityModelRow.CODEC)) {
            if (model.id().equals("fabao_01701")) {
                CONTENT.<Fabao01701Entity>livingEntity(model.id(), (type, level) -> new Fabao01701Entity(type, level, model),
                        () -> Fabao01701Entity.attributes(model));
                continue;
            }
            if (model.id().startsWith("flyinginstrument_")) {
                FlyingInstrumentItem.Definition definition = FlyingInstrumentItem.definitionByEntity(model.id());
                CONTENT.<FlyingInstrumentEntity>livingEntity(model.id(), (type, level) -> new FlyingInstrumentEntity(type, level, model, definition),
                        () -> FlyingInstrumentEntity.attributes(model));
                continue;
            }
            ToolMachineEntity.Kind kind = switch (model.id()) {
                case "gongjvfu" -> ToolMachineEntity.Kind.AXE;
                case "gongjvgao" -> ToolMachineEntity.Kind.PICKAXE;
                case "gongjvchan" -> ToolMachineEntity.Kind.HOE;
                case "gongjvchu" -> ToolMachineEntity.Kind.SHOVEL;
                default -> null;
            };
            if (kind != null) {
                CONTENT.<ToolMachineEntity>livingEntity(model.id(), (type, level) -> new ToolMachineEntity(type, level, model, kind), () -> ToolMachineEntity.attributes(model));
            }
        }
        CONTENT.<KailingProjectile>entity(KailingProjectile.ID, KailingProjectile::new);
        CONTENT.<Fabao014>entity(Fabao014.ID, Fabao014::new);
        for (FabaoProjectile.Kind kind : FabaoProjectile.Kind.values()) {
            CONTENT.<FabaoProjectile>entity(kind.entityId(), (type, level) -> new FabaoProjectile(type, level, kind));
        }
        CONTENT.register(modBus);
        NeoForge.EVENT_BUS.addListener(EquipmentAnimations::tickItems);
        NeoForge.EVENT_BUS.addListener(EquipmentAnimations::tickArmor);
        NeoForge.EVENT_BUS.addListener(EquipmentWeapons::tick);
        NeoForge.EVENT_BUS.addListener(EquipmentWeapons::rightClick);
        NeoForge.EVENT_BUS.addListener(AccessoryCommand::register);
        NeoForge.EVENT_BUS.addListener(Accessories::tick);
        NeoForge.EVENT_BUS.addListener(Accessories::flight);
        NeoForge.EVENT_BUS.addListener(EquipmentWeapons::swing);
        NeoForge.EVENT_BUS.addListener(DemonTransformation::request);
        NeoForge.EVENT_BUS.addListener(DemonTransformation::tick);
        NeoForge.EVENT_BUS.addListener(DemonTransformation::endTick);
        NeoForge.EVENT_BUS.addListener(DemonTransformation::stopped);
        NeoForge.EVENT_BUS.addListener(EquipmentAttributes::tick);
        NeoForge.EVENT_BUS.addListener(EquipmentAttributes::armorStat);
        NeoForge.EVENT_BUS.addListener(EquipmentAttributes::weaponStat);
        NeoForge.EVENT_BUS.addListener(EquipmentAttributes::modifiers);
        NeoForge.EVENT_BUS.addListener(BenmingCultivation::onCultivationSecond);
        NeoForge.EVENT_BUS.addListener(FabaoPoisonFields::tick);
        NeoForge.EVENT_BUS.addListener(Fabao013Unstuck::onCultivationSecond);
        NeoForge.EVENT_BUS.addListener(FabaoPoisonFields::stopped);
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(JewelryTableButtonPayload.TYPE, JewelryTableButtonPayload.STREAM_CODEC, JewelryTableButtonPayload::handle);
    }

    public static Supplier<EntityType<Fuchen>> fuchenType() {
        return CONTENT.entityType(Fuchen.ID);
    }

    public static Supplier<EntityType<KailingProjectile>> kailingProjectileType() {
        return CONTENT.entityType(KailingProjectile.ID);
    }

    public static Supplier<EntityType<Fabao014>> fabao014Type() {
        return CONTENT.entityType(Fabao014.ID);
    }

    public static Supplier<EntityType<Fabao01701Entity>> fabao017Type() {
        return CONTENT.entityType("fabao_01701");
    }

    public static Supplier<EntityType<Fabao010huoyan>> fabao010FireType() {
        return CONTENT.entityType(Fabao010huoyan.ID);
    }

    public static Supplier<EntityType<FabaoProjectile>> fabaoProjectileType(FabaoProjectile.Kind kind) {
        return CONTENT.entityType(kind.entityId());
    }

    public static Supplier<EntityType<ToolMachineEntity>> toolMachineType(ToolMachineEntity.Kind kind) {
        return CONTENT.entityType(kind.id());
    }

    public static Supplier<EntityType<FlyingInstrumentEntity>> flyingInstrumentType(String id) {
        return CONTENT.entityType(id);
    }
}
