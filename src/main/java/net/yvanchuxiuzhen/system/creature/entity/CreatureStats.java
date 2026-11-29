package net.yvanchuxiuzhen.system.creature.entity;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry;
import net.yvanchuxiuzhen.platform.content.ReloadableContentRegistry.ReloadableTable;
import net.yvanchuxiuzhen.system.attribute.api.EntityAttributes;
import net.yvanchuxiuzhen.system.attribute.api.EntityStats;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.creature.data.CreatureData;
import net.yvanchuxiuzhen.system.creature.data.CreatureState;
import net.yvanchuxiuzhen.system.relation.api.Relations;

/** 模组生物（妖兽、鬼怪、魔兽、桃木精）的默认等级、13 项五档资质配置加载与出生属性/性格初始化。 */
public final class CreatureStats {
    public record Definition(String entityId, int defaultLevel, boolean experience, boolean personality, List<String> ratings) {
        public static final Codec<Definition> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.fieldOf("entity_id").forGetter(Definition::entityId),
                Codec.INT.fieldOf("default_level").forGetter(Definition::defaultLevel),
                Codec.BOOL.fieldOf("experience").forGetter(Definition::experience),
                Codec.BOOL.fieldOf("personality").forGetter(Definition::personality),
                Codec.STRING.listOf().fieldOf("ratings").forGetter(Definition::ratings)
        ).apply(instance, Definition::new));
    }

    public static final List<Stat> STATS = List.of(
            Stat.HEALTH_MAX, Stat.HEALTH_REC, Stat.POWER_MAX, Stat.POWER_REC, Stat.SOUL_MAX, Stat.SOUL_REC,
            Stat.ATTACK, Stat.ATTACK_DEF, Stat.MANA_ATT, Stat.MANA_DEF, Stat.SOUL_ATT, Stat.SOUL_DEF, Stat.MOVE_SPEED);
    private static final List<Stat> COMBAT_STATS = List.of(
            Stat.ATTACK, Stat.ATTACK_DEF, Stat.MANA_ATT, Stat.MANA_DEF, Stat.SOUL_ATT, Stat.SOUL_DEF);
    private static final ReloadableTable<Map<String, Definition>> DEFINITIONS = ReloadableContentRegistry.array(
            "content/creature/stats.json", Definition.CODEC, CreatureStats::load);

    private CreatureStats() {
    }

    public static void register() {
    }

    private static Map<String, Definition> load(List<Definition> entries) {
        return entries.stream().collect(Collectors.toMap(
                Definition::entityId, Function.identity(), (a, b) -> b, LinkedHashMap::new));
    }

    public static void reload(List<Definition> entries) {
        DEFINITIONS.replaceForTest(load(entries));
    }

    public static Definition definition(Entity entity) {
        String id = BuiltInRegistries.ENTITY_TYPE.getKey(entity.getType()).getPath();
        Definition def = DEFINITIONS.get().get(id);
        if (def == null) {
            throw new IllegalStateException("未在 content/creature/stats.json 中找到生物资质配置：" + id);
        }
        return def;
    }

    public static void initialize(Mob mob) {
        if (!EntityAttributes.realmName(mob).isEmpty()) {
            return;
        }
        Definition def = definition(mob);
        List<String> ratings = def.ratings();
        double level = EntityAttributes.level(mob) < 1 ? def.defaultLevel() : EntityAttributes.level(mob);
        int rank = Mth.clamp(((int) level - 1) / 5 + 1, 1, 10);
        int step = Mth.clamp((int) level - (rank - 1) * 5, 1, 5);
        String realmName = new String[]{"一", "二", "三", "四", "五", "六", "七", "八", "九", "十"}[rank - 1]
                + "阶" + new String[]{"初级", "低级", "中级", "高级", "圆满"}[step - 1];
        double expMax = EntityAttributes.experienceMax(mob);
        if (def.experience() && level <= 40 && expMax < 1) {
            expMax = 100;
            for (int n = 1; n <= (int) level; n++) {
                expMax += n * n * 10 + 10;
            }
        }
        double healthMax = Math.ceil(120 + rating(ratings.get(0), 14, 13, 12, 11, 10) * Math.pow(level / 3, 2));
        double healthRec = Math.ceil(1 + Math.pow(level / rating(ratings.get(1), 8.4, 8.8, 9.2, 9.6, 10), 2));
        double powerMax = Math.ceil(120 + rating(ratings.get(2), 28, 26, 24, 22, 20) * Math.pow(level / 3, 2));
        double powerRec = Math.ceil(Math.pow(level / rating(ratings.get(3), 6, 6.5, 7, 7.5, 8), 2));
        double soulMax = Math.ceil(120 + rating(ratings.get(4), 28, 26, 24, 22, 20) * Math.pow(level / 3, 2));
        double soulRec = Math.ceil(Math.pow(level / rating(ratings.get(5), 6, 6.5, 7, 7.5, 8), 2));
        double speed = rating(ratings.get(12), .36, .32, .28, .24, .2) + level * .004;
        double finalExpMax = expMax;
        EntityAttributes.update(mob, current -> {
            EntityStats updated = current.withLevel(level)
                    .withRealmName(realmName)
                    .withExperienceMax(finalExpMax)
                    .withStat(Stat.HEALTH_MAX, healthMax)
                    .withStat(Stat.HEALTH_REC, healthRec)
                    .withStat(Stat.POWER_MAX, powerMax)
                    .withStat(Stat.POWER_REC, powerRec)
                    .withStat(Stat.SOUL_MAX, soulMax)
                    .withStat(Stat.SOUL_REC, soulRec)
                    .withStat(Stat.MOVE_SPEED, speed);
            for (int i = 0; i < STATS.size(); i++) {
                updated = updated.withRating(STATS.get(i), ratings.get(i));
            }
            for (int i = 0; i < COMBAT_STATS.size(); i++) {
                double statValue = Math.ceil(2 + Math.pow(level / rating(ratings.get(6 + i), 2.6, 2.7, 2.8, 2.9, 3), 2));
                updated = updated.withStat(COMBAT_STATS.get(i), statValue);
            }
            return updated;
        });
        mob.getAttribute(Attributes.MAX_HEALTH).setBaseValue(healthMax);
        mob.setHealth((float) healthMax);
        mob.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(EntityAttributes.stat(mob, Stat.ATTACK));
        mob.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(speed);
        if (def.personality()) {
            initializeCharacter(CreatureData.state(mob));
        }
        String team = mob.getType().builtInRegistryHolder().key().location().toString().replace(':', '_');
        Relations.setTeam(mob, team);
        Relations.addFriendlyTeam(mob, team);
    }

    private static double rating(String rating, double excellent, double strong, double average, double weak, double poor) {
        return switch (rating) {
            case "绝佳" -> excellent;
            case "强劲" -> strong;
            case "平庸" -> average;
            case "勉强" -> weak;
            default -> poor;
        };
    }

    public static void initializeCharacter(CreatureState state) {
        String character;
        if (Math.random() < 0.2) {
            character = "慵懒";
        } else if (Math.random() < 0.25) {
            character = "谨慎";
        } else if (Math.random() < 0.333) {
            character = "急躁";
        } else if (Math.random() < 0.5) {
            character = "狡诈";
        } else {
            character = "平和";
        }
        state.setCharacter(character);
        double[] values = switch (character) {
            case "慵懒" -> new double[]{.5, .5, 2, .5};
            case "谨慎" -> new double[]{1.5, .5, 1.5, 1.3};
            case "急躁" -> new double[]{.2, 1.8, .5, 2};
            case "狡诈" -> new double[]{1, 1, .7, 1.6};
            default -> new double[]{1, 1, 1, 1};
        };
        state.setCharacterDef(values[0]);
        state.setCharacterAtt(values[1]);
        state.setCharacterInterval(values[2]);
        state.setCharacterResist(values[3]);
    }
}
