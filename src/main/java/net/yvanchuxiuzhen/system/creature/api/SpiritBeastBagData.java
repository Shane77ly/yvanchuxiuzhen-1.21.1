package net.yvanchuxiuzhen.system.creature.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.yvanchuxiuzhen.system.attribute.api.EntityStats;

/** 灵兽袋物品承载的强类型收纳妖兽快照与状态组件（{@code yvanchuxiuzhen:spirit_beast_bag}）。 */
public record SpiritBeastBagData(
        String bagUuid,
        String creatureId,
        String creatureName,
        String ownerUuid,
        String team,
        boolean released,
        boolean tamed,
        double skin,
        double size,
        double health,
        String character,
        double charDef,
        double charAtt,
        double charInterval,
        double charResist,
        EntityStats stats) {
    public static final SpiritBeastBagData EMPTY = new SpiritBeastBagData(
            "", "", "", "", "", false, false, 0, 0, 0, "", 0, 0, 0, 0, EntityStats.EMPTY);
    public static final Codec<SpiritBeastBagData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.optionalFieldOf("bag_uuid", "").forGetter(SpiritBeastBagData::bagUuid),
            Codec.STRING.optionalFieldOf("creature_id", "").forGetter(SpiritBeastBagData::creatureId),
            Codec.STRING.optionalFieldOf("creature_name", "").forGetter(SpiritBeastBagData::creatureName),
            Codec.STRING.optionalFieldOf("owner_uuid", "").forGetter(SpiritBeastBagData::ownerUuid),
            Codec.STRING.optionalFieldOf("team", "").forGetter(SpiritBeastBagData::team),
            Codec.BOOL.optionalFieldOf("released", false).forGetter(SpiritBeastBagData::released),
            Codec.BOOL.optionalFieldOf("tamed", false).forGetter(SpiritBeastBagData::tamed),
            Codec.DOUBLE.optionalFieldOf("skin", 0.0).forGetter(SpiritBeastBagData::skin),
            Codec.DOUBLE.optionalFieldOf("size", 0.0).forGetter(SpiritBeastBagData::size),
            Codec.DOUBLE.optionalFieldOf("health", 0.0).forGetter(SpiritBeastBagData::health),
            Codec.STRING.optionalFieldOf("character", "").forGetter(SpiritBeastBagData::character),
            Codec.DOUBLE.optionalFieldOf("char_def", 0.0).forGetter(SpiritBeastBagData::charDef),
            Codec.DOUBLE.optionalFieldOf("char_att", 0.0).forGetter(SpiritBeastBagData::charAtt),
            Codec.DOUBLE.optionalFieldOf("char_interval", 0.0).forGetter(SpiritBeastBagData::charInterval),
            Codec.DOUBLE.optionalFieldOf("char_resist", 0.0).forGetter(SpiritBeastBagData::charResist),
            EntityStats.CODEC.optionalFieldOf("stats", EntityStats.EMPTY).forGetter(SpiritBeastBagData::stats)
    ).apply(instance, SpiritBeastBagData::new));
    public static final StreamCodec<ByteBuf, SpiritBeastBagData> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

    public SpiritBeastBagData {
        bagUuid = bagUuid == null ? "" : bagUuid;
        creatureId = creatureId == null ? "" : creatureId;
        creatureName = creatureName == null ? "" : creatureName;
        ownerUuid = ownerUuid == null ? "" : ownerUuid;
        team = team == null ? "" : team;
        character = character == null ? "" : character;
        stats = stats == null ? EntityStats.EMPTY : stats;
    }

    public boolean isEmpty() {
        return bagUuid.isEmpty() && creatureId.isEmpty() && creatureName.isEmpty() && ownerUuid.isEmpty()
                && team.isEmpty() && !released && !tamed && skin == 0 && size == 0 && health == 0
                && character.isEmpty() && charDef == 0 && charAtt == 0 && charInterval == 0 && charResist == 0
                && stats.equals(EntityStats.EMPTY);
    }

    public SpiritBeastBagData withBagUuid(String value) {
        return new SpiritBeastBagData(value, creatureId, creatureName, ownerUuid, team, released, tamed,
                skin, size, health, character, charDef, charAtt, charInterval, charResist, stats);
    }

    public SpiritBeastBagData withOwnerUuid(String value) {
        return new SpiritBeastBagData(bagUuid, creatureId, creatureName, value, team, released, tamed,
                skin, size, health, character, charDef, charAtt, charInterval, charResist, stats);
    }

    public SpiritBeastBagData withReleased(boolean value) {
        return new SpiritBeastBagData(bagUuid, creatureId, creatureName, ownerUuid, team, value, tamed,
                skin, size, health, character, charDef, charAtt, charInterval, charResist, stats);
    }

    public SpiritBeastBagData withStats(EntityStats value) {
        return new SpiritBeastBagData(bagUuid, creatureId, creatureName, ownerUuid, team, released, tamed,
                skin, size, health, character, charDef, charAtt, charInterval, charResist, value);
    }
}
