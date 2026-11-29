package net.yvanchuxiuzhen.system.craft.data;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.CarpentryRecipe;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.GrindingRecipe;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.LoomBasicRecipe;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.LoomCloudRecipe;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.LoomPairRecipe;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.PotteryRecipe;
import net.yvanchuxiuzhen.system.craft.data.CraftRecipeDefinition.SilkReelRecipe;

/** 加载并索引 {@code content/craft/recipes.json} 中的木工、石磨、缫丝、织布与陶轮配方，支持 /reload 热重载。 */
public final class CraftTableRecipes {
    private static final String PATH = "content/craft/recipes.json";
    private static final ReloadableTable<Table> TABLE = ReloadableContentRegistry.array(
            PATH, CraftRecipeDefinition.CODEC, CraftTableRecipes::build);

    private CraftTableRecipes() {
    }

    public static void register() {
    }

    public static List<CarpentryRecipe> carpentry(String category) {
        return TABLE.get().carpentryByCategory().getOrDefault(category, List.of());
    }

    public static List<GrindingRecipe> grinding() {
        return TABLE.get().grinding();
    }

    public static List<SilkReelRecipe> silkReel() {
        return TABLE.get().silkReel();
    }

    public static List<LoomBasicRecipe> loomBasic() {
        return TABLE.get().loomBasic();
    }

    public static List<LoomPairRecipe> loomPairs() {
        return TABLE.get().loomPairs();
    }

    public static List<LoomCloudRecipe> loomCloud() {
        return TABLE.get().loomCloud();
    }

    public static List<PotteryRecipe> pottery() {
        return TABLE.get().pottery();
    }

    private static Table build(List<CraftRecipeDefinition> entries) {
        Map<String, List<CarpentryRecipe>> carpentry = new LinkedHashMap<>();
        List<GrindingRecipe> grinding = new ArrayList<>();
        List<SilkReelRecipe> silkReel = new ArrayList<>();
        List<LoomBasicRecipe> loomBasic = new ArrayList<>();
        List<LoomPairRecipe> loomPairs = new ArrayList<>();
        List<LoomCloudRecipe> loomCloud = new ArrayList<>();
        List<PotteryRecipe> pottery = new ArrayList<>();
        for (CraftRecipeDefinition entry : entries) {
            switch (entry) {
                case CarpentryRecipe recipe -> carpentry.computeIfAbsent(recipe.category(), k -> new ArrayList<>()).add(recipe);
                case GrindingRecipe recipe -> grinding.add(recipe);
                case SilkReelRecipe recipe -> silkReel.add(recipe);
                case LoomBasicRecipe recipe -> loomBasic.add(recipe);
                case LoomPairRecipe recipe -> loomPairs.add(recipe);
                case LoomCloudRecipe recipe -> loomCloud.add(recipe);
                case PotteryRecipe recipe -> pottery.add(recipe);
            }
        }
        Map<String, List<CarpentryRecipe>> immutableCarpentry = new LinkedHashMap<>();
        carpentry.forEach((k, v) -> immutableCarpentry.put(k, List.copyOf(v)));
        return new Table(
                Map.copyOf(immutableCarpentry),
                List.copyOf(grinding),
                List.copyOf(silkReel),
                List.copyOf(loomBasic),
                List.copyOf(loomPairs),
                List.copyOf(loomCloud),
                List.copyOf(pottery));
    }

    private record Table(
            Map<String, List<CarpentryRecipe>> carpentryByCategory,
            List<GrindingRecipe> grinding,
            List<SilkReelRecipe> silkReel,
            List<LoomBasicRecipe> loomBasic,
            List<LoomPairRecipe> loomPairs,
            List<LoomCloudRecipe> loomCloud,
            List<PotteryRecipe> pottery) {
    }
}
