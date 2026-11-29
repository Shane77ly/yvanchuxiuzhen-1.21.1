package net.yvanchuxiuzhen.platform.content;

import io.netty.buffer.ByteBuf;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.server.ServerLifecycleHooks;
import net.yvanchuxiuzhen.platform.ModId;

/** 专服或联机时在登录与 /reload 阶段向客户端同步数据包覆盖的玩法 JSON 原文。 */
public record ReloadableContentSyncPayload(Map<String, String> overrides) implements CustomPacketPayload {
    public static final Type<ReloadableContentSyncPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "reloadable_content_sync"));
    public static final StreamCodec<ByteBuf, ReloadableContentSyncPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.map(LinkedHashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.stringUtf8(8 * 1024 * 1024)),
            ReloadableContentSyncPayload::overrides,
            ReloadableContentSyncPayload::new);

    @Override
    public Type<ReloadableContentSyncPayload> type() {
        return TYPE;
    }

    public static void handle(ReloadableContentSyncPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (ServerLifecycleHooks.getCurrentServer() == null) {
                ReloadableContentRegistry.applyClientOverrides(payload.overrides());
            }
        });
    }
}
