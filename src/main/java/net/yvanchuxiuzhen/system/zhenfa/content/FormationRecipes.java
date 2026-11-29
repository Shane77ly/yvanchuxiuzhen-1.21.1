package net.yvanchuxiuzhen.system.zhenfa.content;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;

/** 由 {@code content/zhenfa/formations.json} 驱动的阵法配方注册表，支持数据包与 /reload 热重载。 */
public final class FormationRecipes {
    public static final String RESOURCE_PATH = "content/zhenfa/formations.json";
    private static final ReloadableTable<Map<String, FormationRecipeDefinition>> BY_CODE = ReloadableContentRegistry.array(
            RESOURCE_PATH, FormationRecipeDefinition.CODEC, FormationRecipes::index);

    private FormationRecipes() {
    }

    public static void register() {
    }

    public static List<FormationRecipeDefinition> all() {
        return List.copyOf(BY_CODE.get().values());
    }

    public static Optional<FormationRecipeDefinition> match(String code) {
        return Optional.ofNullable(BY_CODE.get().get(code));
    }

    private static Map<String, FormationRecipeDefinition> index(List<FormationRecipeDefinition> recipes) {
        Map<String, FormationRecipeDefinition> loaded = new LinkedHashMap<>();
        for (FormationRecipeDefinition recipe : recipes) {
            loaded.put(recipe.code(), recipe);
        }
        return Map.copyOf(loaded);
    }
}
