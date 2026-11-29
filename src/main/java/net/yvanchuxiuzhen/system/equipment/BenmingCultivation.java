package net.yvanchuxiuzhen.system.equipment;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.combat.api.Enchants;
import net.yvanchuxiuzhen.system.equipment.api.BenmingData;
import net.yvanchuxiuzhen.system.equipment.api.Equipment;
import net.yvanchuxiuzhen.system.equipment.data.EquipmentData;
import net.yvanchuxiuzhen.system.xiulian.api.BenmingProgress;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationSecondEvent;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;

/** 本命器物的在线培养；每个修炼推进周期处理一次玩家丹田槽内的物品。 */
final class BenmingCultivation {
    private static final TagKey<Item> YISPEAR = tag("yispear");
    private static final TagKey<Item> YIBOW = tag("yibow");
    private static final TagKey<Item> DAOJIA = tag("daojiaweapon");
    private static final TagKey<Item> FOJIAO = tag("fojiaoweapon");
    private static final TagKey<Item> RUJIA = tag("rujiaweapon");

    private BenmingCultivation() {
    }

    static void onCultivationSecond(CultivationSecondEvent event) {
        ServerPlayer player = event.player();
        ItemStack stack = Cultivation.benming(player);
        if (stack.isEmpty() || Cultivation.get(player, CultivationValue.LEVEL_NUMBER) < 21) {
            setProgress(player, BenmingProgress.NONE);
            return;
        }

        BenmingData progress = stack.getOrDefault(EquipmentData.BENMING.get(), BenmingData.initial());
        double levelLimit = Cultivation.get(player, CultivationValue.LEVEL_NUMBER)
                + Cultivation.modifier(player, ConstitutionModifier.LEVEL_NUMBER_CORRECT);
        if (progress.level() < levelLimit) {
            if (progress.experienceMax() <= 0) {
                progress = new BenmingData(progress.level(), progress.experience(), 2000 + progress.level() * 2000D);
                stack.set(EquipmentData.BENMING.get(), progress);
            }
            double gain = Enchants.level(player, stack, Enchants.key("qiling")) + extraSpeed(player, stack);
            double experience = progress.experience() + gain;
            if (experience >= progress.experienceMax()) {
                experience -= progress.experienceMax();
                int level = progress.level() + 1;
                stack.set(EquipmentData.BENMING.get(), new BenmingData(level, experience, 2000 + level * 2000D));
                increaseAttack(player, stack);
            } else {
                stack.set(EquipmentData.BENMING.get(), new BenmingData(progress.level(), experience, progress.experienceMax()));
            }
        } else if (!stack.has(EquipmentData.BENMING.get())) {
            stack.set(EquipmentData.BENMING.get(), progress);
        }
        if (stack.getDamageValue() > 0) {
            stack.setDamageValue(stack.getDamageValue() - 1);
        }
        Cultivation.setBenming(player, stack);
        BenmingData current = stack.get(EquipmentData.BENMING.get());
        setProgress(player, new BenmingProgress(player.getStringUUID().equals(Equipment.ownerId(stack)),
                current.level(), current.experience(), current.experienceMax()));
    }

    private static double extraSpeed(ServerPlayer player, ItemStack stack) {
        double speed = Cultivation.modifier(player, ConstitutionModifier.WEAPON_CULTIVATE_SPEED);
        if (stack.getItem() instanceof SwordItem) speed += Cultivation.modifier(player, ConstitutionModifier.SHORT_WEAPON_CULTIVATE_SPEED);
        if (stack.is(YISPEAR)) speed += Cultivation.modifier(player, ConstitutionModifier.LONG_WEAPON_CULTIVATE_SPEED);
        if (stack.is(YIBOW)) speed += Cultivation.modifier(player, ConstitutionModifier.REMOTE_WEAPON_CULTIVATE_SPEED);
        if (stack.is(DAOJIA)) speed += Cultivation.modifier(player, ConstitutionModifier.TAOISM_WEAPON_CULTIVATE_SPEED);
        if (stack.is(FOJIAO)) speed += Cultivation.modifier(player, ConstitutionModifier.BUDDHISM_WEAPON_CULTIVATE_SPEED);
        if (stack.is(RUJIA)) speed += Cultivation.modifier(player, ConstitutionModifier.CONFUCIAN_WEAPON_CULTIVATE_SPEED);
        return speed;
    }

    private static void increaseAttack(ServerPlayer player, ItemStack stack) {
        boolean spell = Cultivation.tizhi(player).schedule().benmingCastToggle();
        EquipmentRefining.cultivateAttack(stack, spell);
        Cultivation.setSchedule(player, s -> s.withBenmingCastToggle(!spell));
    }

    private static void setProgress(ServerPlayer player, BenmingProgress next) {
        if (!next.equals(Cultivation.benmingProgress(player))) {
            Cultivation.setBenmingProgress(player, next);
        }
    }

    private static TagKey<Item> tag(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, path));
    }
}
