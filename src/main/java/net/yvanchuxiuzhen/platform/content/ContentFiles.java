package net.yvanchuxiuzhen.platform.content;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * 读取类路径或数据包文本中的内容表文件，行解码失败或含有 Codec 不认识的字段时报出位置与行号并中止加载。
 * 玩法配置与配方数据表经此类及其配套的 {@link ReloadableContentRegistry} 读取。
 */
public final class ContentFiles {
    private ContentFiles() {
    }

    /** 文件不存在时返回空列表：单位只在有对应内容时才有 blocks.json 或 items.json。 */
    public static <T> List<T> read(String path, Codec<T> codec) {
        try (InputStream stream = ContentFiles.class.getResourceAsStream("/" + path)) {
            if (stream == null) {
                return List.of();
            }
            Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
            return decodeArray(path, JsonParser.parseReader(reader).getAsJsonArray(), codec);
        } catch (IOException exception) {
            throw new IllegalStateException("无法读取内容表 " + path, exception);
        }
    }

    /** 解析 JSON 数组文本（供数据包热重载与测试调用），同样执行严格未知字段校验。 */
    public static <T> List<T> parseArray(String path, String rawJson, Codec<T> codec) {
        return decodeArray(path, JsonParser.parseString(rawJson).getAsJsonArray(), codec);
    }

    /** 读取类路径中的单对象配置 JSON（如估价表），并执行严格未知字段校验。 */
    public static <T> T readObject(String path, Codec<T> codec) {
        try (InputStream stream = ContentFiles.class.getResourceAsStream("/" + path)) {
            if (stream == null) {
                throw new IllegalStateException("未找到内置配置表 " + path);
            }
            Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8);
            return decode(path, JsonParser.parseReader(reader).getAsJsonObject(), codec);
        } catch (IOException exception) {
            throw new IllegalStateException("无法读取配置表 " + path, exception);
        }
    }

    /** 解析 JSON 对象文本（供数据包热重载与测试调用），同样执行严格未知字段校验。 */
    public static <T> T parseObject(String path, String rawJson, Codec<T> codec) {
        return decode(path, JsonParser.parseString(rawJson).getAsJsonObject(), codec);
    }

    private static <T> List<T> decodeArray(String path, JsonArray rows, Codec<T> codec) {
        List<T> result = new ArrayList<>(rows.size());
        for (int i = 0; i < rows.size(); i++) {
            result.add(decode(path + " 第 " + (i + 2) + " 行", rows.get(i), codec));
        }
        return result;
    }

    private static <T> T decode(String where, JsonElement json, Codec<T> codec) {
        T row = codec.parse(JsonOps.INSTANCE, json).getOrThrow(message -> new IllegalStateException(where + "：" + message));
        JsonObject encoded = codec.encodeStart(JsonOps.INSTANCE, row).getOrThrow().getAsJsonObject();
        return verifyNoUnknownFields(where, json, encoded, row);
    }

    private static <T> T verifyNoUnknownFields(String where, JsonElement json, JsonObject encoded, T row) {
        for (String key : json.getAsJsonObject().keySet()) {
            if (!encoded.has(key)) {
                throw new IllegalStateException(where + "：未知字段 " + key);
            }
        }
        return row;
    }
}
