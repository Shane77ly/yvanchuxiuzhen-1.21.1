package net.yvanchuxiuzhen.system.npc.api;

import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;
import net.yvanchuxiuzhen.system.npc.NpcData;

/** 来源语言表中的拍卖修士目录；返回副本，目录字段由修士系统维护，支持 /reload 热重载。 */
public final class NpcDefinitions {
    private static final ReloadableTable<CompoundTag> DEFINITIONS = ReloadableContentRegistry.array(
            "content/npc/definitions.json", CompoundTag.CODEC, NpcDefinitions::build);

    private NpcDefinitions() {
    }

    public static void register() {
    }

    private static CompoundTag build(List<CompoundTag> rows) {
        CompoundTag definitions = new CompoundTag();
        int index = 0;
        for (CompoundTag row : rows) {
            definitions.put("noplayercharacter" + ++index, row);
        }
        definitions.putInt("npcmaxnumber", index);
        return definitions;
    }

    public static CompoundTag snapshot() {
        return DEFINITIONS.get().copy();
    }

    public static boolean isInteractiveNpc(Entity entity) {
        return entity.getData(NpcData.INTERACTIVE_NPC);
    }

    public static void setInteractiveNpc(Entity entity, boolean active) {
        entity.setData(NpcData.INTERACTIVE_NPC, active);
    }
}
