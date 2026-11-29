package net.yvanchuxiuzhen.smoke;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.util.profiling.InactiveProfiler;
import net.minecraft.world.level.storage.LevelResource;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.content.ContentFiles;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.system.book.BookQuizQuestions;
import net.yvanchuxiuzhen.system.cooking.data.CookingTableRecipes;
import net.yvanchuxiuzhen.system.craft.data.CraftTableRecipes;
import net.yvanchuxiuzhen.system.dungeon.DungeonDefinitions;
import net.yvanchuxiuzhen.system.economy.CommerceCatalog;
import net.yvanchuxiuzhen.system.economy.api.EconomyCatalogs;
import net.yvanchuxiuzhen.system.economy.api.ShopCatalogDefinition;
import net.yvanchuxiuzhen.system.fulu.DrawingRecipes;
import net.yvanchuxiuzhen.system.gongfa.TechniqueLibrary;
import net.yvanchuxiuzhen.system.liandan.LiandanHerbs;
import net.yvanchuxiuzhen.system.material.MaterialLibrary;
import net.yvanchuxiuzhen.system.npc.api.NpcDefinitions;
import net.yvanchuxiuzhen.system.quest.api.DialogueNodeDefinition;
import net.yvanchuxiuzhen.system.quest.api.QuestTemplateDefinition;
import net.yvanchuxiuzhen.system.quest.api.QuestTemplates;
import net.yvanchuxiuzhen.system.treasure.TreasureRewardTables;
import net.yvanchuxiuzhen.system.zhenfa.content.FormationRecipes;

/** 验证游戏内启用数据包 + {@code /reload} 实时热重载，以及停用数据包 + {@code /reload} 回滚内置默认表。 */
final class DatapackReloadCheck extends SystemCheck {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final List<String> REQUIRED_PATHS = List.of(
            "content/treasure/reward_tables.json",
            "content/dungeon/dungeons.json",
            "content/zhenfa/formations.json",
            "content/cooking/recipes.json",
            "content/craft/recipes.json",
            "content/fulu/drawing_recipes.json",
            "content/lianqi/sewing_recipes.json",
            "content/gongfa/techniques.json",
            "content/gongfa/technique_lists.json",
            "content/liandan/herbs.json",
            "content/material/definitions.json",
            "content/creature/stats.json",
            "content/economy/shop_catalogs.json",
            "economy/valuation.json",
            "content/quest/dialogues.json",
            "content/economy/auction_goods.json",
            "content/skill/treasure_books.json",
            "content/skill/studied_bonuses.json",
            "content/quest/structure_presets.json",
            "content/book/quiz_questions.json",
            "content/npc/definitions.json");

    private Path tempPackDir;
    private double baselineStickPrice;
    private long expectedReloadCount;

    DatapackReloadCheck(List<String> report, String levelId) {
        super("数据包热重载", report, levelId);
    }

    @Override
    protected boolean step(int step, int local) {
        switch (step) {
            case 0 -> {
                onServer(player -> {
                    Set<String> registered = ReloadableContentRegistry.registeredPaths();
                    for (String path : REQUIRED_PATHS) {
                        expectTrue("已接入热重载注册表 " + path, registered.contains(path));
                    }
                    expectTrue("开服首轮重载已执行", ReloadableContentRegistry.reloadCount() >= 1);
                    baselineStickPrice = CommerceCatalog.basicPrice("minecraft:stick");
                    expectTrue("重载前不存在测试商店", EconomyCatalogs.find("smoke_reload_test").isEmpty());
                    expectTrue("重载前不存在测试对话", QuestTemplates.find("smoke_reload_dialogue").isEmpty());

                    tempPackDir = player.server.getWorldPath(LevelResource.DATAPACK_DIR).resolve("smoke_reload_test");
                    writeTestDatapack(tempPackDir);
                    expectedReloadCount = ReloadableContentRegistry.reloadCount();
                    player.server.getPackRepository().reload();
                    runCommand(player, "datapack enable \"file/smoke_reload_test\"");
                    runCommand(player, "reload");
                });
                return true;
            }
            case 1 -> {
                if (ReloadableContentRegistry.reloadCount() > expectedReloadCount) {
                    return true;
                }
                if (local > 200) {
                    fail("执行 /reload 启用数据包超时");
                    cleanupTempPack();
                    finish();
                }
                return false;
            }
            case 2 -> {
                onServer(player -> {
                    expectTrue("热重载后生效自定义商店", EconomyCatalogs.find("smoke_reload_test").isPresent());
                    expect("热重载后自定义商店名", "热重载测试坊", EconomyCatalogs.catalog("smoke_reload_test").info().storeName());
                    expect("热重载后自定义估价", 12345.0, CommerceCatalog.basicPrice("minecraft:stick"));
                    expectTrue("热重载后生效自定义对话", QuestTemplates.find("smoke_reload_dialogue").isPresent());
                    expectTrue("activeOverrides 记录已覆盖目录",
                            ReloadableContentRegistry.activeOverrides().containsKey("content/economy/shop_catalogs.json")
                                    && ReloadableContentRegistry.activeOverrides().containsKey("economy/valuation.json"));

                    verifyBrokenDatapackIsolation(player.server.getWorldPath(LevelResource.DATAPACK_DIR).resolve("smoke_reload_broken"));
                    expect("非法数据包重载失败不污染已生效估价", 12345.0, CommerceCatalog.basicPrice("minecraft:stick"));

                    expectedReloadCount = ReloadableContentRegistry.reloadCount();
                    runCommand(player, "datapack disable \"file/smoke_reload_test\"");
                    cleanupTempPack();
                    player.server.getPackRepository().reload();
                    runCommand(player, "reload");
                });
                return true;
            }
            case 3 -> {
                if (ReloadableContentRegistry.reloadCount() > expectedReloadCount) {
                    return true;
                }
                if (local > 200) {
                    fail("执行 /reload 回滚数据包超时");
                    cleanupTempPack();
                    finish();
                }
                return false;
            }
            case 4 -> {
                onServer(player -> {
                    expectTrue("撤销数据包并重载后测试商店回滚", EconomyCatalogs.find("smoke_reload_test").isEmpty());
                    expect("撤销数据包并重载后估价回滚", baselineStickPrice, CommerceCatalog.basicPrice("minecraft:stick"));
                    expectTrue("撤销数据包并重载后测试对话回滚", QuestTemplates.find("smoke_reload_dialogue").isEmpty());
                    expectTrue("重载后符箓配方保持有效", DrawingRecipes.find(1, 1).isPresent());
                    expectTrue("重载后阵法配方保持有效", !FormationRecipes.all().isEmpty());
                    expectTrue("重载后酿酒配方保持有效", !CookingTableRecipes.stillBrewing().isEmpty());
                    expectTrue("重载后陶轮配方保持有效", !CraftTableRecipes.pottery().isEmpty());
                    expectTrue("重载后宝箱奖池保持有效", !TreasureRewardTables.pools().isEmpty());
                    expectTrue("重载后副本定义保持有效", !DungeonDefinitions.all().isEmpty());
                    expectTrue("重载后功法目录保持有效", !TechniqueLibrary.all().isEmpty());
                    expectTrue("重载后药草目录保持有效", !LiandanHerbs.all().isEmpty());
                    expectTrue("重载后材料目录保持有效", !MaterialLibrary.all().isEmpty());
                    expect("重载后答题题库数量", 40.0, BookQuizQuestions.count());
                    expectTrue("重载后拍卖修士目录保持有效", !NpcDefinitions.snapshot().isEmpty());
                });
                finish();
                return true;
            }
            default -> {
                finish();
                return true;
            }
        }
    }

    private static void runCommand(ServerPlayer player, String command) {
        CommandSourceStack source = player.server.createCommandSourceStack().withSuppressedOutput();
        player.server.getCommands().performPrefixedCommand(source, command);
    }

    private static void writeTestDatapack(Path packDir) {
        try {
            cleanupDir(packDir);
            Files.createDirectories(packDir);
            Files.writeString(packDir.resolve("pack.mcmeta"), """
                    {
                      "pack": {
                        "pack_format": 48,
                        "description": "smoke reload override"
                      }
                    }
                    """, StandardCharsets.UTF_8);

            JsonArray shops = readBundled("/content/economy/shop_catalogs.json").getAsJsonArray();
            ShopCatalogDefinition extraShop = new ShopCatalogDefinition(
                    "smoke_reload_test",
                    new ShopCatalogDefinition.ShopInfo("热重载测试坊", "测试掌柜", "热重载验证条目"),
                    List.of(new ShopCatalogDefinition.Product(
                            ResourceLocation.withDefaultNamespace("stick"),
                            java.util.Optional.of("热重载灵木"),
                            ShopCatalogDefinition.Currency.STONES,
                            99.0,
                            new ShopCatalogDefinition.NoPayload())));
            shops.add(ShopCatalogDefinition.CODEC.encodeStart(JsonOps.INSTANCE, extraShop).getOrThrow());
            writeJson(packDir.resolve("data/" + ModId.VALUE + "/content/economy/shop_catalogs.json"), shops);

            JsonArray dialogues = readBundled("/content/quest/dialogues.json").getAsJsonArray();
            QuestTemplateDefinition extraDialogue = new QuestTemplateDefinition(
                    "smoke_reload_dialogue",
                    "smoke_reload_quest",
                    "热重载对话",
                    "验证热重载对话模板",
                    0,
                    "未完成",
                    "无",
                    "无",
                    List.of(new DialogueNodeDefinition.TextNode(false, "热重载测试成功")));
            dialogues.add(QuestTemplateDefinition.CODEC.encodeStart(JsonOps.INSTANCE, extraDialogue).getOrThrow());
            writeJson(packDir.resolve("data/" + ModId.VALUE + "/content/quest/dialogues.json"), dialogues);

            JsonObject valuation = readBundled("/economy/valuation.json").getAsJsonObject();
            valuation.getAsJsonObject("basic_prices").addProperty("minecraft:stick", 12345.0);
            writeJson(packDir.resolve("data/" + ModId.VALUE + "/economy/valuation.json"), valuation);
        } catch (IOException error) {
            throw new UncheckedIOException("写入热重载测试数据包失败", error);
        }
    }

    private static JsonElement readBundled(String resourcePath) throws IOException {
        try (var stream = ContentFiles.class.getResourceAsStream(resourcePath);
             var reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader);
        }
    }

    private static void writeJson(Path target, JsonElement json) throws IOException {
        Files.createDirectories(target.getParent());
        Files.writeString(target, GSON.toJson(json), StandardCharsets.UTF_8);
    }

    private void verifyBrokenDatapackIsolation(Path brokenDir) {
        try {
            cleanupDir(brokenDir);
            Path badDrawing = brokenDir.resolve("data/" + ModId.VALUE + "/content/fulu/drawing_recipes.json");
            Files.createDirectories(badDrawing.getParent());
            Files.writeString(badDrawing, """
                    [
                      { "head": 1, "core": 1, "item": "minecraft:diamond", "ink": 5, "unknown_field": true }
                    ]
                    """, StandardCharsets.UTF_8);
            try (MultiPackResourceManager manager = new MultiPackResourceManager(PackType.SERVER_DATA, List.of(
                    new PathPackResources(
                            new PackLocationInfo("smoke_reload_broken", Component.literal("smoke_reload_broken"), PackSource.WORLD, Optional.empty()),
                            brokenDir)))) {
                boolean threw = false;
                try {
                    ReloadableContentRegistry.createListener()
                            .reload(CompletableFuture::completedFuture, manager,
                                    InactiveProfiler.INSTANCE, InactiveProfiler.INSTANCE,
                                    Runnable::run, Runnable::run)
                            .join();
                } catch (CompletionException expected) {
                    threw = expected.getCause() instanceof IllegalStateException;
                }
                expectTrue("含未知字段的数据包在 prepare 阶段被拦截", threw);
            }
        } catch (IOException error) {
            throw new UncheckedIOException("写入异常数据包测试失败", error);
        } finally {
            try {
                cleanupDir(brokenDir);
            } catch (IOException ignored) {
            }
        }
    }

    private void cleanupTempPack() {
        if (tempPackDir != null) {
            try {
                cleanupDir(tempPackDir);
            } catch (IOException error) {
                throw new UncheckedIOException("清理热重载测试数据包失败", error);
            }
        }
    }

    private static void cleanupDir(Path dir) throws IOException {
        if (!Files.exists(dir)) return;
        try (var stream = Files.walk(dir)) {
            stream.sorted(Comparator.reverseOrder()).forEach(path -> {
                try {
                    Files.deleteIfExists(path);
                } catch (IOException error) {
                    throw new UncheckedIOException(error);
                }
            });
        }
    }
}
