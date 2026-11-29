package net.yvanchuxiuzhen.system.guchong.content;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.input.ModifierKeys;
import net.yvanchuxiuzhen.system.attribute.api.EntityStats;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.guchong.api.GuchongState;
import net.yvanchuxiuzhen.system.guchong.api.GuchongState.SlotEntry;
import net.yvanchuxiuzhen.system.relation.api.Relations;

/** 地上三档蛊罐的精血认主、装饰物、收罐和逐目标逐槽释放。 */
public final class GuchongJarRuntime {
    private static final TagKey<Block> GRASS = material("grass");
    private static final TagKey<Block> DIRT = material("dirt");
    private static final TagKey<Block> STONE = material("stone");
    private static final TagKey<Block> WOOD = material("wood");
    private static final TagKey<EntityType<?>> NPC = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "npcentity"));

    private GuchongJarRuntime() { }

    private static TagKey<Block> material(String name) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "xiuzhen_material_" + name));
    }

    public static void interact(ServerLevel level, BlockPos pos, Player player) {
        if (!(level.getBlockEntity(pos) instanceof TaoguanBlockEntity jar)) return;
        initializeContents(jar);
        ItemStack held = player.getMainHandItem();
        if (BuiltInRegistries.ITEM.getKey(held.getItem()).equals(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "jingxve"))) {
            int bloodLevel = GuchongJarData.read(held).bloodLevelNum();
            for (int slot = 0; slot < jar.insectSlots(); slot++) {
                ItemStack insect = jar.getItem(slot).copy();
                GuchongState state = GuchongJarData.read(insect);
                SlotEntry data = state.insect();
                String name = insect.getDisplayName().getString();
                if (!insect.isEmpty() && bloodLevel >= (int) data.stats().level() && !data.tamed()) {
                    SlotEntry recognized = data
                            .withTamed(true)
                            .withTeam(Relations.entityTeam(player))
                            .withOwnerUuid(player.getStringUUID());
                    insect.setCount(1);
                    GuchongJarData.write(insect, state.withInsect(recognized));
                    jar.setItem(slot, insect);
                    message(player, "§6" + name + "§f认主成功！");
                } else if (bloodLevel < (int) data.stats().level()) {
                    message(player, "§4" + name + "等级过高，无法认主！");
                } else if (data.tamed()) {
                    message(player, data.ownerUuid().equals(player.getStringUUID())
                            ? "§6" + name + "§f已经认主。" : "§4您不是" + name + "的主人，无法强行认主！");
                }
            }
            held.shrink(1);
        }
        int decoration = jar.insectSlots();
        if (player.isShiftKeyDown() && !jar.getItem(decoration).isEmpty()) {
            player.getInventory().placeItemBackInInventory(jar.getItem(decoration).copyWithCount(1));
            jar.setItem(decoration, ItemStack.EMPTY);
        } else if (held.getItem() instanceof BlockItem item && decorative(item.getBlock().defaultBlockState())) {
            if (!jar.getItem(decoration).isEmpty()) player.getInventory().placeItemBackInInventory(jar.getItem(decoration).copyWithCount(1));
            jar.setItem(decoration, held.copyWithCount(1));
            held.shrink(1);
        } else if (ModifierKeys.ctrl(player) || ModifierKeys.alt(player)) {
            if (!jar.jarData().released) {
                ItemStack result = new ItemStack(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "taoguan_0" + jar.grade() + "item")));
                GuchongState data = GuchongState.EMPTY.withJarUuid(jar.jarData().uuid);
                for (int slot = 0; slot < jar.insectSlots(); slot++) {
                    ItemStack insect = jar.getItem(slot).copy();
                    if (!insect.isEmpty()) {
                        data = GuchongJarData.pack(insect, data, slot, true);
                        jar.setItem(slot, ItemStack.EMPTY);
                    }
                }
                GuchongJarData.write(result, data);
                player.getInventory().placeItemBackInInventory(result);
                level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
                return;
            }
            message(player, "§4还有蛊虫未回到蛊罐，无法拿起蛊罐！");
        }
        jar.sync();
    }

    private static boolean decorative(BlockState state) {
        return state.is(DIRT) || state.is(STONE) || state.is(GRASS) || state.is(WOOD);
    }

    private static void initializeContents(TaoguanBlockEntity jar) {
        StringBuilder team = new StringBuilder();
        for (int slot = 0; slot < jar.insectSlots(); slot++) {
            ItemStack stack = jar.getItem(slot).copy();
            if (!stack.is(TaoguanItem.INSECTS)) continue;
            GuchongState state = GuchongJarData.read(stack);
            SlotEntry entry = state.insect();
            if (!entry.stats().rating(Stat.HEALTH_MAX).isEmpty()) continue;
            // 来源以完整注册标识与裸路径比较；保留不会命中三种资质分支的实际结果。
            for (int letter = 0; letter < 8; letter++) team.append((char) ('a' + jar.getLevel().random.nextInt(26)));
            double speed = switch (entry.stats().rating(Stat.MOVE_SPEED)) {
                case "绝佳" -> .3;
                case "强劲" -> .25;
                case "平庸" -> .2;
                case "勉强" -> .15;
                default -> .1;
            };
            Map<Stat, Double> values = new LinkedHashMap<>(entry.stats().values());
            values.put(Stat.HEALTH_MAX, 120.0);
            values.put(Stat.POWER_MAX, 120.0);
            values.put(Stat.SOUL_MAX, 120.0);
            values.put(Stat.HEALTH_REC, 1.0);
            values.put(Stat.POWER_REC, 1.0);
            values.put(Stat.SOUL_REC, 1.0);
            values.put(Stat.ATTACK, 3.0);
            values.put(Stat.ATTACK_DEF, 3.0);
            values.put(Stat.MANA_ATT, 3.0);
            values.put(Stat.MANA_DEF, 3.0);
            values.put(Stat.SOUL_ATT, 3.0);
            values.put(Stat.SOUL_DEF, 3.0);
            values.put(Stat.MOVE_SPEED, speed + .005);
            EntityStats stats = entry.stats()
                    .withRealmName("一阶初级")
                    .withLevel(1)
                    .withExperienceMax(120)
                    .withPower(120)
                    .withValues(values);
            SlotEntry initialized = entry
                    .withTeam(team.toString())
                    .withHealth(120)
                    .withSoul(120)
                    .withStats(stats);
            GuchongJarData.write(stack, state.withInsect(initialized));
            stack.setCount(1);
            jar.setItem(slot, stack);
        }
    }

    public static void release(ServerLevel level, BlockPos pos) {
        if (!(level.getBlockEntity(pos) instanceof TaoguanBlockEntity jar)) return;
        TaoguanJarState data = jar.jarData();
        if (data.released) return;
        Vec3 center = Vec3.atCenterOf(pos);
        List<Entity> targets = level.getEntitiesOfClass(Entity.class, new AABB(center, center).inflate(8), entity -> true)
                .stream().sorted(Comparator.comparingDouble(entity -> entity.distanceToSqr(center))).toList();
        boolean releasing = false;
        BlockState floor = level.getBlockState(pos.below());
        for (Entity target : targets) {
            if (target.isAlive() && !Relations.entityTeam(target).equals(data.team) && matches(floor, target)) releasing = true;
            if (!releasing) continue;
            level.sendParticles(ParticleTypes.SMOKE, pos.getX() + .5, pos.getY() + 1, pos.getZ() + .5, 10, 0, 0, 0, .1);
            int released = 0;
            for (int slot = 0; slot < jar.insectSlots(); slot++) {
                SlotEntry insectData = GuchongJarData.read(jar.getItem(slot).copy()).insect();
                if (!insectData.tamed()) continue;
                GuchongLifecycle.releaseGroundJar(level, pos, data, insectData, slot, target);
                released++;
            }
            data.releasedCount = released;
            if (released >= 1) data.released = true;
        }
        jar.sync();
    }

    private static boolean matches(BlockState floor, Entity target) {
        if (floor.is(GRASS) || floor.is(DIRT)) return target instanceof Animal;
        if (floor.is(STONE)) return target instanceof Mob || target instanceof Animal || target instanceof AmbientCreature || target instanceof Player;
        if (floor.is(WOOD)) return target instanceof Mob && !target.getType().is(NPC);
        return target instanceof Player;
    }

    public static Entity create(ServerLevel level, String id) {
        if (id.isEmpty()) return null;
        return BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.parse(id)).create(level);
    }

    public static void finishSpawn(ServerLevel level, Entity entity) {
        if (entity instanceof Mob mob) mob.finalizeSpawn(level, level.getCurrentDifficultyAt(entity.blockPosition()), MobSpawnType.MOB_SUMMONED, null);
        level.addFreshEntity(entity);
    }

    private static void message(Player player, String message) {
        player.displayClientMessage(Component.literal(message), false);
    }
}
