package net.yvanchuxiuzhen.system.economy;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.function.Function;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;

/** 经济系统的估价、基础收购与随机材料单价表读取入口（全 JSON + Codec 热重载驱动）。 */
public final class CommerceCatalog {
    private static final Codec<Map<String, Double>> DOUBLE_MAP = Codec.unboundedMap(Codec.STRING, Codec.DOUBLE);
    private static final Codec<Map<String, Boolean>> BOOL_MAP = Codec.unboundedMap(Codec.STRING, Codec.BOOL);

    private static final ReloadableTable<ValuationTable> VALUATION = ReloadableContentRegistry.object(
            "economy/valuation.json", ValuationTable.CODEC, Function.identity());

    private CommerceCatalog() { }

    static void register() { }

    public static double basicPrice(String item) {
        return VALUATION.get().basicPrices().getOrDefault(item, 0.0);
    }

    public static double materialShopPrice(int level) {
        Double value = VALUATION.get().materialShop().get(Integer.toString(level));
        return value != null ? value : 0.0;
    }

    static ValuationTable valuation() {
        return VALUATION.get();
    }

    static JsonObject load(String file) {
        try (var input = CommerceCatalog.class.getResourceAsStream("/economy/" + file + ".json");
             var reader = new InputStreamReader(input, StandardCharsets.UTF_8)) {
            return JsonParser.parseReader(reader).getAsJsonObject();
        } catch (IOException error) {
            throw new UncheckedIOException("无法读取经济来源表", error);
        }
    }

    record ValuationTable(
            Map<String, Double> gongfaPrices,
            Map<String, Double> equipmentPrices,
            Map<String, Double> materialPrices,
            Map<String, Double> herbs,
            Map<String, Double> talismans,
            Map<String, Double> materialShop,
            Map<String, Double> accessories,
            Map<String, Boolean> medicineEffects,
            Map<String, Double> basicPrices) {
        static final Codec<ValuationTable> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                DOUBLE_MAP.fieldOf("Gongfajiage").forGetter(ValuationTable::gongfaPrices),
                DOUBLE_MAP.fieldOf("Lianqishoumaijizhi").forGetter(ValuationTable::equipmentPrices),
                DOUBLE_MAP.fieldOf("Cailiaochushou").forGetter(ValuationTable::materialPrices),
                DOUBLE_MAP.fieldOf("herbs").forGetter(ValuationTable::herbs),
                DOUBLE_MAP.fieldOf("talismans").forGetter(ValuationTable::talismans),
                DOUBLE_MAP.fieldOf("material_shop").forGetter(ValuationTable::materialShop),
                DOUBLE_MAP.fieldOf("accessories").forGetter(ValuationTable::accessories),
                BOOL_MAP.fieldOf("medicine_effects").forGetter(ValuationTable::medicineEffects),
                DOUBLE_MAP.fieldOf("basic_prices").forGetter(ValuationTable::basicPrices)
        ).apply(instance, ValuationTable::new));

        double tierPrice(String key, int level) {
            Map<String, Double> table = switch (key) {
                case "Gongfajiage" -> gongfaPrices;
                case "Lianqishoumaijizhi" -> equipmentPrices;
                case "Cailiaochushou" -> materialPrices;
                case "accessories" -> accessories;
                default -> throw new IllegalArgumentException("未知估价表：" + key);
            };
            return table.getOrDefault(Integer.toString(level), 0.0);
        }
    }
}
