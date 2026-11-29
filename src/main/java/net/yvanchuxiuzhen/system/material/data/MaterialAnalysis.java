package net.yvanchuxiuzhen.system.material.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.yvanchuxiuzhen.system.material.api.MaterialDefinition;
import net.yvanchuxiuzhen.system.material.api.MaterialRevealedEntry;

/** 玩家材料辨识进度、已揭示名称与特殊标记；菜单选中缓存由菜单持有。 */
public record MaterialAnalysis(Map<String, ItemProgress> items, List<String> specialTraits, boolean yihuoInitialized) {
    /** 单个材料 ID 的辨识进度与已揭示条目。 */
    public record ItemProgress(int progress, int maximum, List<MaterialRevealedEntry> revealed) {
        public static final ItemProgress EMPTY = new ItemProgress(0, 0, List.of());
        public static final Codec<ItemProgress> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.optionalFieldOf("progress", 0).forGetter(ItemProgress::progress),
                Codec.INT.optionalFieldOf("maximum", 0).forGetter(ItemProgress::maximum),
                MaterialRevealedEntry.CODEC.listOf().optionalFieldOf("revealed", List.of()).forGetter(ItemProgress::revealed)
        ).apply(instance, ItemProgress::new));

        public ItemProgress {
            revealed = List.copyOf(revealed);
        }
    }

    public static final MaterialAnalysis EMPTY = new MaterialAnalysis(Map.of(), List.of(), false);
    public static final Codec<MaterialAnalysis> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(Codec.STRING, ItemProgress.CODEC).optionalFieldOf("items", Map.of()).forGetter(MaterialAnalysis::items),
            Codec.STRING.listOf().optionalFieldOf("special_traits", List.of()).forGetter(MaterialAnalysis::specialTraits),
            Codec.BOOL.optionalFieldOf("yihuo_initialized", false).forGetter(MaterialAnalysis::yihuoInitialized)
    ).apply(instance, MaterialAnalysis::new));
    public static final StreamCodec<ByteBuf, MaterialAnalysis> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

    public MaterialAnalysis {
        items = Map.copyOf(items);
        specialTraits = List.copyOf(specialTraits);
    }

    public ItemProgress item(String itemId) {
        return items.getOrDefault(itemId, ItemProgress.EMPTY);
    }

    public int progress(String itemId) {
        return item(itemId).progress();
    }

    public int maximum(String itemId) {
        return item(itemId).maximum();
    }

    public List<MaterialRevealedEntry> revealed(String itemId) {
        ItemProgress entry = item(itemId);
        return entry.revealed().subList(0, Math.min(entry.progress(), entry.revealed().size()));
    }

    public MaterialAnalysis withMaximum(String itemId, int value) {
        Map<String, ItemProgress> next = new HashMap<>(items);
        ItemProgress current = item(itemId);
        next.put(itemId, new ItemProgress(current.progress(), value, current.revealed()));
        return new MaterialAnalysis(next, specialTraits, yihuoInitialized);
    }

    /** 按当前进度追加来源三元组，分别保存属性、特殊标记和附魔的显示判定。 */
    public MaterialAnalysis reveal(String itemId, MaterialDefinition.Entry entry) {
        Map<String, ItemProgress> next = new HashMap<>(items);
        ItemProgress current = item(itemId);
        int ordinal = current.progress() + 1;
        List<MaterialRevealedEntry> entries = new ArrayList<>(current.revealed());
        while (entries.size() < ordinal) {
            entries.add(MaterialRevealedEntry.EMPTY);
        }
        MaterialRevealedEntry previous = entries.get(ordinal - 1);
        MaterialRevealedEntry nextEntry = switch (entry.kind()) {
            case ATTRIBUTE -> new MaterialRevealedEntry(previous.namespace(), entry.name(), previous.open(), previous.description());
            case TRAIT -> new MaterialRevealedEntry("teshu", entry.name(), previous.open(), previous.description());
            case SPECIAL -> new MaterialRevealedEntry(entry.namespace(), entry.name(), true, previous.description());
        };
        entries.set(ordinal - 1, nextEntry);
        next.put(itemId, new ItemProgress(ordinal, current.maximum(), entries));
        List<String> nextTraits = new ArrayList<>(specialTraits);
        if (entry.kind() == MaterialDefinition.Kind.TRAIT && !nextTraits.contains(entry.name())) {
            nextTraits.add(entry.name());
        }
        return new MaterialAnalysis(next, nextTraits, yihuoInitialized);
    }

    /** 管理解锁覆盖目录范围内的条目；特殊标记走来源附魔分支，不新增全局特殊标记。 */
    public MaterialAnalysis unlock(MaterialDefinition definition) {
        String itemId = definition.itemId();
        int count = definition.entryCount();
        Map<String, ItemProgress> next = new HashMap<>(items);
        ItemProgress current = item(itemId);
        List<MaterialRevealedEntry> entries = new ArrayList<>(current.revealed());
        for (int index = 0; index < count; index++) {
            MaterialDefinition.Entry entry = definition.entries().get(index);
            if (entries.size() <= index) entries.add(MaterialRevealedEntry.EMPTY);
            MaterialRevealedEntry previous = entries.get(index);
            MaterialRevealedEntry unlocked = entry.kind() == MaterialDefinition.Kind.ATTRIBUTE
                    ? new MaterialRevealedEntry(previous.namespace(), entry.name(), previous.open(), "增加" + entry.value() + "点")
                    : new MaterialRevealedEntry(entry.namespace(), entry.name(), true, "附魔增加" + entry.value() + "点");
            entries.set(index, unlocked);
        }
        next.put(itemId, new ItemProgress(count, count, entries));
        return new MaterialAnalysis(next, specialTraits, yihuoInitialized);
    }

    public MaterialAnalysis withYihuoInitialized() {
        return new MaterialAnalysis(items, specialTraits, true);
    }
}
