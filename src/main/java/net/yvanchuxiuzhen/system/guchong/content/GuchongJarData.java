package net.yvanchuxiuzhen.system.guchong.content;

import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.yvanchuxiuzhen.system.attribute.api.EntityAttributes;
import net.yvanchuxiuzhen.system.attribute.api.EntityStats;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.guchong.api.GuchongRuntimeState;
import net.yvanchuxiuzhen.system.guchong.api.GuchongState;
import net.yvanchuxiuzhen.system.guchong.api.GuchongState.SlotEntry;
import net.yvanchuxiuzhen.system.guchong.data.GuchongData;

/** 蛊虫物品、蛊罐编号槽和实体之间的强类型状态搬运。 */
public final class GuchongJarData {
    private GuchongJarData() { }

    public static GuchongState read(ItemStack stack) {
        return stack.getOrDefault(GuchongData.STATE.get(), GuchongState.EMPTY);
    }

    public static void write(ItemStack stack, GuchongState state) {
        if (state == null || state.isEmpty()) stack.remove(GuchongData.STATE.get());
        else stack.set(GuchongData.STATE.get(), state);
    }

    /** 依来源先恢复等级及经验；物品身份、名称和当前生命不进入实体数据。 */
    public static void copyEntityProgress(SlotEntry entry, Entity insect) {
        EntityStats source = entry.stats();
        EntityAttributes.update(insect, stats -> stats
                .withRealmName(source.realmName())
                .withLevel(source.level())
                .withExperienceMax(source.experienceMax())
                .withExperience(source.experience()));
    }

    /** 按字段顺序恢复资质，并在写生命、攻击和速度后立即更新原生属性。 */
    public static void restoreEntityAttributes(SlotEntry entry, Entity insect, boolean integers) {
        EntityStats source = entry.stats();
        Map<Stat, String> ratings = new EnumMap<>(Stat.class);
        Map<Stat, Double> values = new EnumMap<>(Stat.class);
        LivingEntity living = (LivingEntity) insect;
        for (Stat stat : EntityAttributes.COMBAT_STATS) {
            ratings.put(stat, source.rating(stat));
            double raw = source.stat(stat);
            double value = stat == Stat.MOVE_SPEED ? raw : (integers ? (int) raw : raw);
            values.put(stat, value);
            if (stat == Stat.HEALTH_MAX) {
                living.getAttribute(Attributes.MAX_HEALTH).setBaseValue(value);
                living.setHealth(integers ? (int) entry.health() : (float) entry.health());
            } else if (stat == Stat.ATTACK) {
                living.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(value);
            } else if (stat == Stat.MOVE_SPEED) {
                living.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(value);
            }
        }
        EntityAttributes.update(insect, stats -> stats.withRatings(ratings).withValues(values));
    }

    public static ItemStack unpack(GuchongState jar, int slot, boolean menu) {
        SlotEntry entry = jar.slot(slot);
        if (entry.insectId().isEmpty()) return ItemStack.EMPTY;
        ItemStack stack = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.parse((entry.insectId() + "item").toLowerCase(Locale.ENGLISH))));
        // 来源只把槽位名称设置为显示名，不写入重建物品的自定义数据。
        SlotEntry itemEntry = entry.withInsectName("");
        itemEntry = menu ? itemEntry.withHealth(0) : itemEntry.withBoundJarUuid("");
        write(stack, GuchongState.ofInsect(itemEntry));
        stack.set(DataComponents.CUSTOM_NAME, Component.literal(entry.insectName().replace("[", "").replace("]", "")));
        return stack;
    }

    public static GuchongState pack(ItemStack insect, GuchongState jar, int slot, boolean integers) {
        if (insect.isEmpty()) {
            return jar.withSlot(slot, SlotEntry.EMPTY);
        }
        SlotEntry data = read(insect).insect();
        String previousId = jar.slot(slot).insectId();
        SlotEntry packed = integers ? data.truncateToInt() : data;
        if (!integers && data.insectId().isEmpty()) {
            ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(insect.getItem());
            String path = itemId.getPath();
            if (itemId.getNamespace().equals("yvanchuxiuzhen")
                    && (path.equals("guchong_01item") || path.equals("guchong_03item") || path.equals("guchong_04item"))) {
                packed = packed.withInsectId("yvanchuxiuzhen:" + path.substring(0, path.length() - 4));
            } else {
                packed = packed.withInsectId(previousId);
            }
        }
        packed = packed.withInsectName(insect.getDisplayName().getString());
        return jar.withSlot(slot, packed);
    }

    public static GuchongState capture(Entity insect, GuchongState jar, String team) {
        GuchongRuntimeState runtime = insect.getData(GuchongData.RUNTIME);
        int slot = runtime.jarSlot();
        SlotEntry current = jar.slot(slot);
        SlotEntry captured = new SlotEntry(
                BuiltInRegistries.ENTITY_TYPE.getKey(insect.getType()).toString(),
                insect.getDisplayName().getString().replace("[", "").replace("]", ""),
                runtime.ownerUuid(),
                team,
                current.boundJarUuid(),
                true,
                insect instanceof LivingEntity living ? living.getHealth() : -1,
                current.soul(),
                EntityAttributes.get(insect));
        return jar.withSlot(slot, captured).withReleasedCount(jar.releasedCount() - 1);
    }
}
