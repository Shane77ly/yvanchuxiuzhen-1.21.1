package net.yvanchuxiuzhen.system.quest.api;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;

/** 对话与任务模板目录（装载自 {@code content/quest/dialogues.json}），供 NPC、伪装方块与出生道具共用，支持 /reload 热重载。 */
public final class QuestTemplates {
    private static final ReloadableTable<Map<String, QuestTemplateDefinition>> TEMPLATES = ReloadableContentRegistry.array(
            "content/quest/dialogues.json", QuestTemplateDefinition.CODEC, QuestTemplates::index);

    private QuestTemplates() {
    }

    public static void register() {
    }

    public static Optional<QuestTemplateDefinition> find(String id) {
        if (id == null || id.isEmpty()) return Optional.empty();
        return Optional.ofNullable(TEMPLATES.get().get(id));
    }

    public static QuestTemplateDefinition require(String id) {
        return find(id).orElseThrow(() -> new IllegalArgumentException("未知对话模板：" + id));
    }

    public static List<QuestTemplateDefinition> allList() {
        return List.copyOf(TEMPLATES.get().values());
    }

    private static Map<String, QuestTemplateDefinition> index(List<QuestTemplateDefinition> entries) {
        Map<String, QuestTemplateDefinition> loaded = new LinkedHashMap<>();
        for (QuestTemplateDefinition entry : entries) {
            loaded.put(entry.id(), entry);
        }
        return Map.copyOf(loaded);
    }
}
