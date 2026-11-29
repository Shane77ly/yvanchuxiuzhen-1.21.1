package net.yvanchuxiuzhen.system.guchong.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.yvanchuxiuzhen.system.attribute.api.EntityAttributes;
import net.yvanchuxiuzhen.system.attribute.api.EntityStats;
import net.yvanchuxiuzhen.system.attribute.api.Stat;

/** 蛊虫、蛊罐、虫笛与精血物品承载的强类型组件（{@code yvanchuxiuzhen:guchong_state}）。 */
public record GuchongState(
        SlotEntry insect,
        String jarUuid,
        boolean released,
        double releasedCount,
        List<SlotEntry> slots,
        int pageNum,
        int buttonNum,
        List<String> displayLabels,
        int bloodLevelNum) {
    public static final int MAX_SLOTS = 9;
    public static final int DISPLAY_SLOTS = 6;

    /** 单只蛊虫个体或蛊罐内单格蛊虫的强类型快照。 */
    public record SlotEntry(
            String insectId,
            String insectName,
            String ownerUuid,
            String team,
            String boundJarUuid,
            boolean tamed,
            double health,
            double soul,
            EntityStats stats) {
        public static final SlotEntry EMPTY = new SlotEntry("", "", "", "", "", false, 0, 0, EntityStats.EMPTY);
        public static final Codec<SlotEntry> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.optionalFieldOf("insect_id", "").forGetter(SlotEntry::insectId),
                Codec.STRING.optionalFieldOf("insect_name", "").forGetter(SlotEntry::insectName),
                Codec.STRING.optionalFieldOf("owner_uuid", "").forGetter(SlotEntry::ownerUuid),
                Codec.STRING.optionalFieldOf("team", "").forGetter(SlotEntry::team),
                Codec.STRING.optionalFieldOf("bound_jar_uuid", "").forGetter(SlotEntry::boundJarUuid),
                Codec.BOOL.optionalFieldOf("tamed", false).forGetter(SlotEntry::tamed),
                Codec.DOUBLE.optionalFieldOf("health", 0.0).forGetter(SlotEntry::health),
                Codec.DOUBLE.optionalFieldOf("soul", 0.0).forGetter(SlotEntry::soul),
                EntityStats.CODEC.optionalFieldOf("stats", EntityStats.EMPTY).forGetter(SlotEntry::stats)
        ).apply(instance, SlotEntry::new));

        public SlotEntry {
            insectId = insectId == null ? "" : insectId;
            insectName = insectName == null ? "" : insectName;
            ownerUuid = ownerUuid == null ? "" : ownerUuid;
            team = team == null ? "" : team;
            boundJarUuid = boundJarUuid == null ? "" : boundJarUuid;
            stats = stats == null ? EntityStats.EMPTY : stats;
        }

        public boolean isEmpty() {
            return insectId.isEmpty() && insectName.isEmpty() && ownerUuid.isEmpty() && team.isEmpty()
                    && boundJarUuid.isEmpty() && !tamed && health == 0 && soul == 0 && stats.equals(EntityStats.EMPTY);
        }

        public SlotEntry withInsectId(String value) {
            return new SlotEntry(value, insectName, ownerUuid, team, boundJarUuid, tamed, health, soul, stats);
        }

        public SlotEntry withInsectName(String value) {
            return new SlotEntry(insectId, value, ownerUuid, team, boundJarUuid, tamed, health, soul, stats);
        }

        public SlotEntry withOwnerUuid(String value) {
            return new SlotEntry(insectId, insectName, value, team, boundJarUuid, tamed, health, soul, stats);
        }

        public SlotEntry withTeam(String value) {
            return new SlotEntry(insectId, insectName, ownerUuid, value, boundJarUuid, tamed, health, soul, stats);
        }

        public SlotEntry withBoundJarUuid(String value) {
            return new SlotEntry(insectId, insectName, ownerUuid, team, value, tamed, health, soul, stats);
        }

        public SlotEntry withTamed(boolean value) {
            return new SlotEntry(insectId, insectName, ownerUuid, team, boundJarUuid, value, health, soul, stats);
        }

        public SlotEntry withHealth(double value) {
            return new SlotEntry(insectId, insectName, ownerUuid, team, boundJarUuid, tamed, value, soul, stats);
        }

        public SlotEntry withSoul(double value) {
            return new SlotEntry(insectId, insectName, ownerUuid, team, boundJarUuid, tamed, health, value, stats);
        }

        public SlotEntry withStats(EntityStats value) {
            return new SlotEntry(insectId, insectName, ownerUuid, team, boundJarUuid, tamed, health, soul, value);
        }

        /** 按原放回地上罐时的取整口径截断等级、经验、生命与非速度属性。 */
        public SlotEntry truncateToInt() {
            Map<Stat, Double> intValues = new LinkedHashMap<>();
            for (Stat stat : EntityAttributes.COMBAT_STATS) {
                double raw = stats.stat(stat);
                intValues.put(stat, stat == Stat.MOVE_SPEED ? raw : (double) (int) raw);
            }
            EntityStats nextStats = new EntityStats(
                    (int) stats.level(),
                    stats.realmName(),
                    (int) stats.experience(),
                    (int) stats.experienceMax(),
                    (int) stats.power(),
                    intValues,
                    stats.ratings());
            return new SlotEntry(insectId, insectName, ownerUuid, team, boundJarUuid, tamed, (int) health, (int) soul, nextStats);
        }
    }

    public static final GuchongState EMPTY = new GuchongState(SlotEntry.EMPTY, "", false, 0, List.of(), 0, 0, List.of(), 0);
    public static final Codec<GuchongState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SlotEntry.CODEC.optionalFieldOf("insect", SlotEntry.EMPTY).forGetter(GuchongState::insect),
            Codec.STRING.optionalFieldOf("jar_uuid", "").forGetter(GuchongState::jarUuid),
            Codec.BOOL.optionalFieldOf("released", false).forGetter(GuchongState::released),
            Codec.DOUBLE.optionalFieldOf("released_count", 0.0).forGetter(GuchongState::releasedCount),
            SlotEntry.CODEC.listOf().optionalFieldOf("slots", List.of()).forGetter(GuchongState::slots),
            Codec.INT.optionalFieldOf("page_num", 0).forGetter(GuchongState::pageNum),
            Codec.INT.optionalFieldOf("button_num", 0).forGetter(GuchongState::buttonNum),
            Codec.STRING.listOf().optionalFieldOf("display_labels", List.of()).forGetter(GuchongState::displayLabels),
            Codec.INT.optionalFieldOf("blood_level_num", 0).forGetter(GuchongState::bloodLevelNum)
    ).apply(instance, GuchongState::new));
    public static final StreamCodec<ByteBuf, GuchongState> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

    public GuchongState {
        insect = insect == null ? SlotEntry.EMPTY : insect;
        jarUuid = jarUuid == null ? "" : jarUuid;
        slots = List.copyOf(slots);
        displayLabels = List.copyOf(displayLabels);
    }

    public static GuchongState ofInsect(SlotEntry entry) {
        return EMPTY.withInsect(entry);
    }

    public static GuchongState ofBloodLevel(int levelNum) {
        return EMPTY.withBloodLevelNum(levelNum);
    }

    public boolean isEmpty() {
        return insect.isEmpty() && jarUuid.isEmpty() && !released && releasedCount == 0
                && slots.stream().allMatch(SlotEntry::isEmpty) && pageNum == 0 && buttonNum == 0
                && displayLabels.stream().allMatch(String::isEmpty) && bloodLevelNum == 0;
    }

    public SlotEntry slot(int index) {
        return index >= 0 && index < slots.size() ? slots.get(index) : SlotEntry.EMPTY;
    }

    public String displayLabel(int index) {
        return index >= 0 && index < displayLabels.size() ? displayLabels.get(index) : "";
    }

    public GuchongState withInsect(SlotEntry value) {
        return new GuchongState(value, jarUuid, released, releasedCount, slots, pageNum, buttonNum, displayLabels, bloodLevelNum);
    }

    public GuchongState withJarUuid(String value) {
        return new GuchongState(insect, value, released, releasedCount, slots, pageNum, buttonNum, displayLabels, bloodLevelNum);
    }

    public GuchongState withReleased(boolean value) {
        return new GuchongState(insect, jarUuid, value, releasedCount, slots, pageNum, buttonNum, displayLabels, bloodLevelNum);
    }

    public GuchongState withReleasedCount(double value) {
        return new GuchongState(insect, jarUuid, released, value, slots, pageNum, buttonNum, displayLabels, bloodLevelNum);
    }

    public GuchongState withSlot(int index, SlotEntry value) {
        if (index < 0 || index >= MAX_SLOTS) return this;
        List<SlotEntry> next = new ArrayList<>(Math.max(slots.size(), index + 1));
        for (int i = 0; i < Math.max(slots.size(), index + 1); i++) {
            next.add(i < slots.size() ? slots.get(i) : SlotEntry.EMPTY);
        }
        next.set(index, value == null ? SlotEntry.EMPTY : value);
        while (!next.isEmpty() && next.get(next.size() - 1).isEmpty()) {
            next.remove(next.size() - 1);
        }
        return new GuchongState(insect, jarUuid, released, releasedCount, next, pageNum, buttonNum, displayLabels, bloodLevelNum);
    }

    public GuchongState withPageNum(int value) {
        return new GuchongState(insect, jarUuid, released, releasedCount, slots, value, buttonNum, displayLabels, bloodLevelNum);
    }

    public GuchongState withButtonNum(int value) {
        return new GuchongState(insect, jarUuid, released, releasedCount, slots, pageNum, value, displayLabels, bloodLevelNum);
    }

    public GuchongState withDisplayLabel(int index, String label) {
        if (index < 0 || index >= DISPLAY_SLOTS) return this;
        List<String> next = new ArrayList<>(DISPLAY_SLOTS);
        for (int i = 0; i < DISPLAY_SLOTS; i++) {
            next.add(displayLabel(i));
        }
        next.set(index, label == null ? "" : label);
        return new GuchongState(insect, jarUuid, released, releasedCount, slots, pageNum, buttonNum, next, bloodLevelNum);
    }

    public GuchongState withClearedDisplayLabels() {
        return new GuchongState(insect, jarUuid, released, releasedCount, slots, pageNum, buttonNum, List.of(), bloodLevelNum);
    }

    public GuchongState withBloodLevelNum(int value) {
        return new GuchongState(insect, jarUuid, released, releasedCount, slots, pageNum, buttonNum, displayLabels, value);
    }
}
