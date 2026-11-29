package net.yvanchuxiuzhen.platform.content;

import com.mojang.serialization.Codec;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.function.Supplier;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimplePreparableReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddReloadListenerEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.yvanchuxiuzhen.platform.ModId;

/**
 * 基于 {@link Codec} 与 NeoForge {@link AddReloadListenerEvent} 的可热重载玩法数据注册中心。
 * 启动及无服务端测试环境自动从内置类路径加载默认表；服务端启动与游戏内 {@code /reload} 时优先读取
 * {@code data/yvanchuxiuzhen/&lt;resourcePath&gt;} 数据包覆盖，并在 {@link OnDatapackSyncEvent} 向远端客户端同步。
 */
public final class ReloadableContentRegistry {
    private static final Map<String, ReloadableTable<?>> TABLES = new LinkedHashMap<>();
    private static final AtomicLong RELOAD_COUNT = new AtomicLong();
    private static volatile Map<String, String> activeOverrides = Map.of();

    private ReloadableContentRegistry() {
    }

    public static void register(IEventBus modBus) {
        modBus.addListener((RegisterPayloadHandlersEvent event) -> event.registrar("1").playToClient(
                ReloadableContentSyncPayload.TYPE,
                ReloadableContentSyncPayload.STREAM_CODEC,
                ReloadableContentSyncPayload::handle));
        NeoForge.EVENT_BUS.addListener(ReloadableContentRegistry::onAddReloadListeners);
        NeoForge.EVENT_BUS.addListener(ReloadableContentRegistry::onDatapackSync);
    }

    /** 登记 JSON 数组形式的可热重载玩法表（如配方、奖池、妖兽资质、商店目录、对话）。 */
    public static synchronized <E, T> ReloadableTable<T> array(
            String resourcePath, Codec<E> elementCodec, Function<List<E>, T> builder) {
        return registerTable(
                resourcePath,
                raw -> builder.apply(ContentFiles.parseArray(resourcePath, raw, elementCodec)),
                () -> builder.apply(ContentFiles.read(resourcePath, elementCodec)));
    }

    /** 登记 JSON 对象形式的可热重载配置表（如估价总表）。 */
    public static synchronized <R, T> ReloadableTable<T> object(
            String resourcePath, Codec<R> recordCodec, Function<R, T> builder) {
        return registerTable(
                resourcePath,
                raw -> builder.apply(ContentFiles.parseObject(resourcePath, raw, recordCodec)),
                () -> builder.apply(ContentFiles.readObject(resourcePath, recordCodec)));
    }

    private static <T> ReloadableTable<T> registerTable(
            String resourcePath, Function<String, T> rawParser, Supplier<T> defaultLoader) {
        if (TABLES.containsKey(resourcePath)) {
            throw new IllegalStateException("重复登记可热重载内容表：" + resourcePath);
        }
        ReloadableTable<T> table = new ReloadableTable<>(resourcePath, rawParser, defaultLoader, defaultLoader.get());
        TABLES.put(resourcePath, table);
        return table;
    }

    public static PreparableReloadListener createListener() {
        return new Listener();
    }

    public static long reloadCount() {
        return RELOAD_COUNT.get();
    }

    public static synchronized Set<String> registeredPaths() {
        return Set.copyOf(TABLES.keySet());
    }

    public static Map<String, String> activeOverrides() {
        return activeOverrides;
    }

    static synchronized List<ReloadableTable<?>> snapshotTables() {
        return new ArrayList<>(TABLES.values());
    }

    static void applyClientOverrides(Map<String, String> overrides) {
        for (ReloadableTable<?> table : snapshotTables()) {
            String raw = overrides.get(table.resourcePath());
            table.applyRawOrDefault(raw);
        }
        activeOverrides = Map.copyOf(overrides);
        RELOAD_COUNT.incrementAndGet();
    }

    private static void onAddReloadListeners(AddReloadListenerEvent event) {
        event.addListener(createListener());
    }

    private static void onDatapackSync(OnDatapackSyncEvent event) {
        ReloadableContentSyncPayload payload = new ReloadableContentSyncPayload(activeOverrides);
        event.getRelevantPlayers().forEach(player -> PacketDistributor.sendToPlayer(player, payload));
    }

    private static final class Listener extends SimplePreparableReloadListener<PreparedReload> {
        @Override
        protected PreparedReload prepare(ResourceManager resourceManager, ProfilerFiller profiler) {
            List<ReloadableTable<?>> tables = snapshotTables();
            Map<String, Object> decoded = new LinkedHashMap<>(tables.size());
            Map<String, String> overrides = new LinkedHashMap<>();
            for (ReloadableTable<?> table : tables) {
                ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ModId.VALUE, table.resourcePath());
                Optional<Resource> resource = resourceManager.getResource(id);
                if (resource.isPresent()) {
                    String raw = readUtf8(table.resourcePath(), resource.get());
                    decoded.put(table.resourcePath(), table.parseRaw(raw));
                    overrides.put(table.resourcePath(), raw);
                } else {
                    decoded.put(table.resourcePath(), table.loadDefault());
                }
            }
            return new PreparedReload(decoded, overrides);
        }

        @Override
        protected void apply(PreparedReload prepared, ResourceManager resourceManager, ProfilerFiller profiler) {
            for (ReloadableTable<?> table : snapshotTables()) {
                Object value = prepared.values().get(table.resourcePath());
                if (value != null) {
                    table.applyUnchecked(value);
                }
            }
            activeOverrides = Map.copyOf(prepared.overrides());
            RELOAD_COUNT.incrementAndGet();
        }
    }

    private static String readUtf8(String path, Resource resource) {
        try (InputStream stream = resource.open()) {
            return new String(stream.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException exception) {
            throw new IllegalStateException("无法读取数据包内容表 data/" + ModId.VALUE + "/" + path, exception);
        }
    }

    private record PreparedReload(Map<String, Object> values, Map<String, String> overrides) {
    }

    /** 单个玩法数据表的热重载句柄；读取端统一通过 {@link #get()} 获取当前有效不可变快照。 */
    public static final class ReloadableTable<T> {
        private final String resourcePath;
        private final Function<String, T> rawParser;
        private final Supplier<T> defaultLoader;
        private volatile T value;

        private ReloadableTable(
                String resourcePath, Function<String, T> rawParser, Supplier<T> defaultLoader, T initialValue) {
            this.resourcePath = resourcePath;
            this.rawParser = rawParser;
            this.defaultLoader = defaultLoader;
            this.value = initialValue;
        }

        public String resourcePath() {
            return resourcePath;
        }

        public T get() {
            return value;
        }

        public void replaceForTest(T replacement) {
            this.value = replacement;
        }

        T parseRaw(String raw) {
            return rawParser.apply(raw);
        }

        T loadDefault() {
            return defaultLoader.get();
        }

        void applyRawOrDefault(String raw) {
            this.value = raw != null ? parseRaw(raw) : loadDefault();
        }

        @SuppressWarnings("unchecked")
        void applyUnchecked(Object nextValue) {
            this.value = (T) nextValue;
        }
    }
}
