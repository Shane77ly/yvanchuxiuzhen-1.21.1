package net.yvanchuxiuzhen.system.skill.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.yvanchuxiuzhen.system.skill.SkillText;

/**
 * 强类型技能书实例（物品组件 {@code yvanchuxiuzhen:skill}）。
 * 公共字段：类别、名称、品阶、所需境界、灵根要求、简介、研习者与来源载体标识；
 * 各类别专属参数分别由 {@link SpellParams}、{@link MovementParams}、{@link FlightParams}、{@link WeaponArtParams} 承载。
 */
public record SkillBook(
        SkillKind kind,
        String name,
        double grade,
        double level,
        String body,
        String intro,
        Optional<UUID> owner,
        String ownerName,
        String sourceItemId,
        SpellParams spell,
        MovementParams movement,
        FlightParams flight,
        WeaponArtParams weaponArt) {
    /** 法术六组冷却增量与施放冷却上限。 */
    public record Cooldowns(
            double gold,
            double goldIgnore,
            double water,
            double waterIgnore,
            double tree,
            double treeIgnore,
            double fire,
            double fireIgnore,
            double soil,
            double soilIgnore,
            double yinyang,
            double yinyangIgnore) {
        public static final Cooldowns EMPTY = new Cooldowns(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        public static final Codec<Cooldowns> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("gold", 0.0).forGetter(Cooldowns::gold),
                Codec.DOUBLE.optionalFieldOf("gold_ignore", 0.0).forGetter(Cooldowns::goldIgnore),
                Codec.DOUBLE.optionalFieldOf("water", 0.0).forGetter(Cooldowns::water),
                Codec.DOUBLE.optionalFieldOf("water_ignore", 0.0).forGetter(Cooldowns::waterIgnore),
                Codec.DOUBLE.optionalFieldOf("tree", 0.0).forGetter(Cooldowns::tree),
                Codec.DOUBLE.optionalFieldOf("tree_ignore", 0.0).forGetter(Cooldowns::treeIgnore),
                Codec.DOUBLE.optionalFieldOf("fire", 0.0).forGetter(Cooldowns::fire),
                Codec.DOUBLE.optionalFieldOf("fire_ignore", 0.0).forGetter(Cooldowns::fireIgnore),
                Codec.DOUBLE.optionalFieldOf("soil", 0.0).forGetter(Cooldowns::soil),
                Codec.DOUBLE.optionalFieldOf("soil_ignore", 0.0).forGetter(Cooldowns::soilIgnore),
                Codec.DOUBLE.optionalFieldOf("yinyang", 0.0).forGetter(Cooldowns::yinyang),
                Codec.DOUBLE.optionalFieldOf("yinyang_ignore", 0.0).forGetter(Cooldowns::yinyangIgnore)
        ).apply(instance, Cooldowns::new));

        public double cooldown(SkillElement element) {
            return switch (element) {
                case GOLD -> gold;
                case WATER -> water;
                case TREE -> tree;
                case FIRE -> fire;
                case SOIL -> soil;
                case YINYANG -> yinyang;
            };
        }

        public double ignore(SkillElement element) {
            return switch (element) {
                case GOLD -> goldIgnore;
                case WATER -> waterIgnore;
                case TREE -> treeIgnore;
                case FIRE -> fireIgnore;
                case SOIL -> soilIgnore;
                case YINYANG -> yinyangIgnore;
            };
        }
    }

    /** 主动技能（{@link SkillKind#SPELL}）与可成长法术（如起尸诀）参数。 */
    public record SpellParams(
            String neededWeapon,
            double manaAttack,
            double soulAttack,
            double manaAttackDamage,
            double damageMultiplier,
            double consumption,
            double seal,
            double exp,
            double runtimeLevel,
            String gradeOverrideText,
            Cooldowns cooldowns) {
        public static final SpellParams EMPTY = new SpellParams("", 0, 0, 0, 0, 0, 0, 0, 0, "", Cooldowns.EMPTY);
        public static final Codec<SpellParams> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.optionalFieldOf("needed_weapon", "").forGetter(SpellParams::neededWeapon),
                Codec.DOUBLE.optionalFieldOf("mana_attack", 0.0).forGetter(SpellParams::manaAttack),
                Codec.DOUBLE.optionalFieldOf("soul_attack", 0.0).forGetter(SpellParams::soulAttack),
                Codec.DOUBLE.optionalFieldOf("mana_attack_damage", 0.0).forGetter(SpellParams::manaAttackDamage),
                Codec.DOUBLE.optionalFieldOf("damage_multiplier", 0.0).forGetter(SpellParams::damageMultiplier),
                Codec.DOUBLE.optionalFieldOf("consumption", 0.0).forGetter(SpellParams::consumption),
                Codec.DOUBLE.optionalFieldOf("seal", 0.0).forGetter(SpellParams::seal),
                Codec.DOUBLE.optionalFieldOf("exp", 0.0).forGetter(SpellParams::exp),
                Codec.DOUBLE.optionalFieldOf("runtime_level", 0.0).forGetter(SpellParams::runtimeLevel),
                Codec.STRING.optionalFieldOf("grade_override_text", "").forGetter(SpellParams::gradeOverrideText),
                Cooldowns.CODEC.optionalFieldOf("cooldowns", Cooldowns.EMPTY).forGetter(SpellParams::cooldowns)
        ).apply(instance, SpellParams::new));

        public SpellParams {
            neededWeapon = neededWeapon == null ? "" : neededWeapon;
            gradeOverrideText = gradeOverrideText == null ? "" : gradeOverrideText;
            cooldowns = cooldowns == null ? Cooldowns.EMPTY : cooldowns;
        }

        public SpellParams withExp(double value) {
            return new SpellParams(neededWeapon, manaAttack, soulAttack, manaAttackDamage, damageMultiplier,
                    consumption, seal, value, runtimeLevel, gradeOverrideText, cooldowns);
        }

        public SpellParams withGrowth(double nextExp, double nextLevel, String nextGradeText) {
            return new SpellParams(neededWeapon, manaAttack, soulAttack, manaAttackDamage, damageMultiplier,
                    consumption, seal, nextExp, nextLevel, nextGradeText, cooldowns);
        }
    }

    /** 身法（{@link SkillKind#MOVEMENT}）九项参数。 */
    public record MovementParams(
            double tick,
            double tickMax,
            double jumpTick,
            double jumpTickMax,
            double wJump,
            double sJump,
            double aJump,
            double dJump,
            double wSpeed) {
        public static final MovementParams EMPTY = new MovementParams(0, 0, 0, 0, 0, 0, 0, 0, 0);
        public static final Codec<MovementParams> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("tick", 0.0).forGetter(MovementParams::tick),
                Codec.DOUBLE.optionalFieldOf("tick_max", 0.0).forGetter(MovementParams::tickMax),
                Codec.DOUBLE.optionalFieldOf("jump_tick", 0.0).forGetter(MovementParams::jumpTick),
                Codec.DOUBLE.optionalFieldOf("jump_tick_max", 0.0).forGetter(MovementParams::jumpTickMax),
                Codec.DOUBLE.optionalFieldOf("w_jump", 0.0).forGetter(MovementParams::wJump),
                Codec.DOUBLE.optionalFieldOf("s_jump", 0.0).forGetter(MovementParams::sJump),
                Codec.DOUBLE.optionalFieldOf("a_jump", 0.0).forGetter(MovementParams::aJump),
                Codec.DOUBLE.optionalFieldOf("d_jump", 0.0).forGetter(MovementParams::dJump),
                Codec.DOUBLE.optionalFieldOf("w_speed", 0.0).forGetter(MovementParams::wSpeed)
        ).apply(instance, MovementParams::new));

        public double directionJump(String direction) {
            return switch (direction) {
                case "W" -> wJump;
                case "S" -> sJump;
                case "A" -> aJump;
                case "D" -> dJump;
                default -> 0;
            };
        }
    }

    /** 轻功（{@link SkillKind#FLIGHT}）参数。 */
    public record FlightParams(double consumption, double speed, String effect) {
        public static final FlightParams EMPTY = new FlightParams(0, 0, "");
        public static final Codec<FlightParams> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("consumption", 0.0).forGetter(FlightParams::consumption),
                Codec.DOUBLE.optionalFieldOf("speed", 0.0).forGetter(FlightParams::speed),
                Codec.STRING.optionalFieldOf("effect", "").forGetter(FlightParams::effect)
        ).apply(instance, FlightParams::new));

        public FlightParams {
            effect = effect == null ? "" : effect;
        }
    }

    /** 武器技（{@link SkillKind#WEAPON_ART}）参数。 */
    public record WeaponArtParams(String weaponType, String artId, double maxStep) {
        public static final WeaponArtParams EMPTY = new WeaponArtParams("", "", 0);
        public static final Codec<WeaponArtParams> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.optionalFieldOf("weapon_type", "").forGetter(WeaponArtParams::weaponType),
                Codec.STRING.optionalFieldOf("art_id", "").forGetter(WeaponArtParams::artId),
                Codec.DOUBLE.optionalFieldOf("max_step", 0.0).forGetter(WeaponArtParams::maxStep)
        ).apply(instance, WeaponArtParams::new));

        public WeaponArtParams {
            weaponType = weaponType == null ? "" : weaponType;
            artId = artId == null ? "" : artId;
        }
    }

    public static final Codec<SkillBook> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SkillKind.CODEC.fieldOf("kind").forGetter(SkillBook::kind),
            Codec.STRING.fieldOf("name").forGetter(SkillBook::name),
            Codec.DOUBLE.fieldOf("grade").forGetter(SkillBook::grade),
            Codec.DOUBLE.fieldOf("level").forGetter(SkillBook::level),
            Codec.STRING.fieldOf("body").forGetter(SkillBook::body),
            Codec.STRING.fieldOf("intro").forGetter(SkillBook::intro),
            UUIDUtil.CODEC.optionalFieldOf("owner").forGetter(SkillBook::owner),
            Codec.STRING.optionalFieldOf("owner_name", "").forGetter(SkillBook::ownerName),
            Codec.STRING.optionalFieldOf("source_item_id", "").forGetter(SkillBook::sourceItemId),
            SpellParams.CODEC.optionalFieldOf("spell", SpellParams.EMPTY).forGetter(SkillBook::spell),
            MovementParams.CODEC.optionalFieldOf("movement", MovementParams.EMPTY).forGetter(SkillBook::movement),
            FlightParams.CODEC.optionalFieldOf("flight", FlightParams.EMPTY).forGetter(SkillBook::flight),
            WeaponArtParams.CODEC.optionalFieldOf("weapon_art", WeaponArtParams.EMPTY).forGetter(SkillBook::weaponArt)
    ).apply(instance, SkillBook::new));
    public static final StreamCodec<ByteBuf, SkillBook> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

    public SkillBook {
        sourceItemId = sourceItemId == null ? "" : sourceItemId;
        spell = spell == null ? SpellParams.EMPTY : spell;
        movement = movement == null ? MovementParams.EMPTY : movement;
        flight = flight == null ? FlightParams.EMPTY : flight;
        weaponArt = weaponArt == null ? WeaponArtParams.EMPTY : weaponArt;
    }

    /** 将配置表解析来的原始键值映射构造成强类型 {@link SkillBook}，供奖励/商店/副本配置使用。 */
    public static SkillBook fromRaw(SkillKind kind, String name, double grade, double level, String body, String intro,
                                    Map<String, Double> numbers, Map<String, String> texts) {
        Cooldowns cooldowns = new Cooldowns(
                num(numbers, "Goldcolddown"), num(numbers, "Goldcoldignore"),
                num(numbers, "Watercolddown"), num(numbers, "Watercoldignore"),
                num(numbers, "Treecolddown"), num(numbers, "Treecoldignore"),
                num(numbers, "Firecolddown"), num(numbers, "Firecoldignore"),
                num(numbers, "Soilcolddown"), num(numbers, "Soilcoldignore"),
                num(numbers, "yinyangcolddown"), num(numbers, "yinyangcoldignore"));
        SpellParams spell = new SpellParams(
                txt(texts, "jinengneeditem"),
                num(numbers, "jinengmanaatt"),
                num(numbers, "jinengsoulatt"),
                num(numbers, "ManaAttackDamage"),
                num(numbers, "jinengshanghai"),
                num(numbers, "jinengxiaohao"),
                num(numbers, "jinengjieyin"),
                num(numbers, "jinengExp"),
                num(numbers, "LEVELnumber"),
                txt(texts, "belongTopinjietext"),
                cooldowns);
        MovementParams movement = new MovementParams(
                num(numbers, "shenfatick"), num(numbers, "shenfatickMax"),
                num(numbers, "shenfajumptick"), num(numbers, "shenfajumptickMax"),
                num(numbers, "shenfaWjump"), num(numbers, "shenfaSjump"),
                num(numbers, "shenfaAjump"), num(numbers, "shenfaDjump"),
                num(numbers, "shenfaWspeed"));
        FlightParams flight = new FlightParams(
                num(numbers, "flyskillxiaohao"), num(numbers, "flyskillspeed"), txt(texts, "flyskilltexiao"));
        WeaponArtParams weaponArt = new WeaponArtParams(
                txt(texts, "smanshiptype"), txt(texts, "smanshipID"), num(numbers, "smanshipnumMax"));
        return new SkillBook(kind, name, grade, level, body, intro, Optional.empty(), "",
                txt(texts, "belongToItemID"), spell, movement, flight, weaponArt);
    }

    private static double num(Map<String, Double> numbers, String key) {
        return numbers == null ? 0.0 : numbers.getOrDefault(key, 0.0);
    }

    private static String txt(Map<String, String> texts, String key) {
        return texts == null ? "" : texts.getOrDefault(key, "");
    }

    /** 来源按品阶数值写入的显示文字，供公共书阅读页查询。 */
    public String gradeText() {
        return SkillText.grade(grade);
    }

    /** 来源按所需境界数值写入的显示文字，供公共书阅读页查询。 */
    public String levelText() {
        return SkillText.level(level);
    }

    public boolean ownedBy(UUID player) {
        return owner.filter(player::equals).isPresent();
    }

    /** 技能施放消耗系数 {@code jinengxiaohao}。 */
    public double consumption() {
        return spell.consumption();
    }

    /** 技能的法术攻击倍率 {@code jinengmanaatt}。 */
    public double manaAttack() {
        return spell.manaAttack();
    }

    /** 技能的伤害倍率 {@code jinengshanghai}。 */
    public double damageMultiplier() {
        return spell.damageMultiplier();
    }

    /** 施放后给施放者的禁施时间 {@code jinengjieyin}（刻）。 */
    public double seal() {
        return spell.seal();
    }

    /** 所需武器类别 {@code jinengneeditem}：空或“无”表示任意武器。 */
    public String neededWeapon() {
        return spell.neededWeapon();
    }

    public double cooldown(SkillElement element) {
        return spell.cooldowns().cooldown(element);
    }

    public double cooldownIgnore(SkillElement element) {
        return spell.cooldowns().ignore(element);
    }

    public SkillBook withOwner(UUID player, String playerName) {
        return new SkillBook(kind, name, grade, level, body, intro, Optional.of(player), playerName,
                sourceItemId, spell, movement, flight, weaponArt);
    }

    public SkillBook withSpell(SpellParams nextSpell) {
        return new SkillBook(kind, name, grade, level, body, intro, owner, ownerName,
                sourceItemId, nextSpell, movement, flight, weaponArt);
    }
}
