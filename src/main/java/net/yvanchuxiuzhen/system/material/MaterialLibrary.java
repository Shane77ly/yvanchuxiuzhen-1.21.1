package net.yvanchuxiuzhen.system.material;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;
import net.yvanchuxiuzhen.system.material.api.MaterialDefinition;
import net.yvanchuxiuzhen.system.material.api.MaterialInstance;
import net.yvanchuxiuzhen.system.material.data.MaterialAnalysis;
import net.yvanchuxiuzhen.system.material.data.MaterialData;

/** 材料定义目录与公开实例操作；生产系统通过这里读取，不能直接访问玩家附件，支持 /reload 热重载。 */
public final class MaterialLibrary {
    private static final ReloadableTable<Map<String, MaterialDefinition>> DEFINITIONS = ReloadableContentRegistry.array(
            "content/material/definitions.json", MaterialDefinition.CODEC, MaterialLibrary::index);

    private MaterialLibrary() {
    }

    static void register() {
    }

    private static Map<String, MaterialDefinition> index(List<MaterialDefinition> loaded) {
        Map<String, MaterialDefinition> map = new LinkedHashMap<>();
        for (MaterialDefinition definition : loaded) {
            if (map.put(definition.itemId(), definition) != null) {
                throw new IllegalStateException("重复材料定义 " + definition.itemId());
            }
        }
        return Map.copyOf(map);
    }

    public static List<MaterialDefinition> all() {
        return List.copyOf(DEFINITIONS.get().values());
    }

    public static MaterialDefinition definition(String itemId) {
        return DEFINITIONS.get().get(itemId);
    }

    public static MaterialDefinition definition(ItemStack stack) {
        ResourceLocation id = BuiltInRegistries.ITEM.getKey(stack.getItem());
        return DEFINITIONS.get().get(id.toString());
    }

    public static MaterialInstance instance(ItemStack stack) {
        return stack.getOrDefault(MaterialData.INSTANCE.get(), MaterialInstance.EMPTY);
    }

    public static void setInstance(ItemStack stack, int level, int quality) {
        stack.set(MaterialData.INSTANCE.get(), new MaterialInstance(level, quality));
    }

    public static MaterialAnalysis analysis(Player player) {
        return player.getData(MaterialData.ANALYSIS);
    }

    /** 来源管理命令按完整目录写满进度与介绍，不刷新当前菜单的选择缓存。 */
    public static void unlockAll(ServerPlayer player) {
        MaterialAnalysis next = analysis(player);
        for (MaterialDefinition definition : DEFINITIONS.get().values()) {
            next = next.unlock(definition);
        }
        player.setData(MaterialData.ANALYSIS, next);
        player.syncData(MaterialData.ANALYSIS);
    }

    public static void initializeYihuo(ServerPlayer player) {
        MaterialAnalysis analysis = analysis(player);
        if (analysis.yihuoInitialized()) {
            return;
        }
        MaterialAnalysis next = analysis;
        for (int number = 221; number <= 239; number++) {
            String itemId = "yvanchuxiuzhen:cailiao_" + number;
            MaterialDefinition definition = definition(itemId);
            next = next.withMaximum(itemId, 6);
            for (MaterialDefinition.Entry entry : definition.entries()) {
                next = next.reveal(itemId, entry);
            }
        }
        player.setData(MaterialData.ANALYSIS, next.withYihuoInitialized());
        player.syncData(MaterialData.ANALYSIS);
    }
}
