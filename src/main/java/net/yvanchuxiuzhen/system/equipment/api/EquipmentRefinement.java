package net.yvanchuxiuzhen.system.equipment.api;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.yvanchuxiuzhen.system.equipment.api.EquipmentStats.Recovery;

/** 炼器成品、图纸预览与升级胚体上的强类型炼器属性及原料组件（{@code yvanchuxiuzhen:equipment_refinement}）。 */
public record EquipmentRefinement(
        Identity identity,
        RawPools rawPools,
        RawCombat rawCombat,
        EquipmentStats stats,
        boolean specialArtifact,
        List<SpecialTrait> specialTraits,
        int enchantmentCount,
        List<EnchantmentSlot> enchantments,
        List<IngredientSlot> recipeIngredients) {
    /** 炼器材料可赋予武器的十八项特殊词条。 */
    public enum SpecialTrait {
        FENGLEI("fenglei"),
        BAHUANG("bahuang"),
        KONGBAO("kongbao"),
        LIEDI("liedi"),
        ZAIJIE("zaijie"),
        SANMEI("sanmei"),
        XIULUO("xiuluo"),
        TIANQING("tianqing"),
        ZHIYANG("zhiyang"),
        YOULUO("youluo"),
        ZIWEI("ziwei"),
        YEJIN("yejin"),
        BIHUA("bihua"),
        YVANMO("yvanmo"),
        YOUMING("youming"),
        HUIAN("huian"),
        ZHIYIN("zhiyin"),
        XINGYVN("xingyvn");

        private static final Map<String, SpecialTrait> BY_ID = Arrays.stream(values())
                .collect(Collectors.toUnmodifiableMap(SpecialTrait::id, Function.identity()));
        public static final Codec<SpecialTrait> CODEC = Codec.STRING.comapFlatMap(
                id -> BY_ID.containsKey(id) ? DataResult.success(BY_ID.get(id)) : DataResult.error(() -> "未知特殊词条 " + id),
                SpecialTrait::id);

        private final String id;

        SpecialTrait(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static SpecialTrait byId(String id) {
            return BY_ID.get(id);
        }
    }

    /** 器物名称、说明、类型、品阶与来源载体标识。 */
    public record Identity(
            String recipeName,
            String recipeNameComponent,
            String itemId,
            String description,
            String descriptionComponent,
            String type,
            String itemLevel,
            int itemLevelNum,
            String sourceCarrierId) {
        public static final Identity EMPTY = new Identity("", "", "", "", "", "", "", 0, "");
        public static final Codec<Identity> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.optionalFieldOf("recipe_name", "").forGetter(Identity::recipeName),
                Codec.STRING.optionalFieldOf("recipe_name_component", "").forGetter(Identity::recipeNameComponent),
                Codec.STRING.optionalFieldOf("item_id", "").forGetter(Identity::itemId),
                Codec.STRING.optionalFieldOf("description", "").forGetter(Identity::description),
                Codec.STRING.optionalFieldOf("description_component", "").forGetter(Identity::descriptionComponent),
                Codec.STRING.optionalFieldOf("type", "").forGetter(Identity::type),
                Codec.STRING.optionalFieldOf("item_level", "").forGetter(Identity::itemLevel),
                Codec.INT.optionalFieldOf("item_level_num", 0).forGetter(Identity::itemLevelNum),
                Codec.STRING.optionalFieldOf("source_carrier_id", "").forGetter(Identity::sourceCarrierId)
        ).apply(instance, Identity::new));
    }

    /** 原料累计的重量、经验与血/灵/神上限恢复原始量。 */
    public record RawPools(
            int weightNum,
            double expNum,
            double heaNum,
            double heaRecNum,
            double powerNum,
            double powerRecNum,
            double jingNum,
            double jingRecNum) {
        public static final RawPools EMPTY = new RawPools(0, 0, 0, 0, 0, 0, 0, 0);
        public static final Codec<RawPools> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.optionalFieldOf("weight_num", 0).forGetter(RawPools::weightNum),
                Codec.DOUBLE.optionalFieldOf("exp_num", 0.0).forGetter(RawPools::expNum),
                Codec.DOUBLE.optionalFieldOf("hea_num", 0.0).forGetter(RawPools::heaNum),
                Codec.DOUBLE.optionalFieldOf("hea_rec_num", 0.0).forGetter(RawPools::heaRecNum),
                Codec.DOUBLE.optionalFieldOf("power_num", 0.0).forGetter(RawPools::powerNum),
                Codec.DOUBLE.optionalFieldOf("power_rec_num", 0.0).forGetter(RawPools::powerRecNum),
                Codec.DOUBLE.optionalFieldOf("jing_num", 0.0).forGetter(RawPools::jingNum),
                Codec.DOUBLE.optionalFieldOf("jing_rec_num", 0.0).forGetter(RawPools::jingRecNum)
        ).apply(instance, RawPools::new));
    }

    /** 原料累计的攻防、速度、抗性与护甲韧性原始量。 */
    public record RawCombat(
            double attNum,
            double attDefNum,
            double manaNum,
            double manaDefNum,
            double soulNum,
            double soulDefNum,
            double speNum,
            double attSpeedNum,
            double knockbackNum,
            double armorNum,
            double armorToughness) {
        public static final RawCombat EMPTY = new RawCombat(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        public static final Codec<RawCombat> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.DOUBLE.optionalFieldOf("att_num", 0.0).forGetter(RawCombat::attNum),
                Codec.DOUBLE.optionalFieldOf("att_def_num", 0.0).forGetter(RawCombat::attDefNum),
                Codec.DOUBLE.optionalFieldOf("mana_num", 0.0).forGetter(RawCombat::manaNum),
                Codec.DOUBLE.optionalFieldOf("mana_def_num", 0.0).forGetter(RawCombat::manaDefNum),
                Codec.DOUBLE.optionalFieldOf("soul_num", 0.0).forGetter(RawCombat::soulNum),
                Codec.DOUBLE.optionalFieldOf("soul_def_num", 0.0).forGetter(RawCombat::soulDefNum),
                Codec.DOUBLE.optionalFieldOf("spe_num", 0.0).forGetter(RawCombat::speNum),
                Codec.DOUBLE.optionalFieldOf("att_speed_num", 0.0).forGetter(RawCombat::attSpeedNum),
                Codec.DOUBLE.optionalFieldOf("knockback_num", 0.0).forGetter(RawCombat::knockbackNum),
                Codec.DOUBLE.optionalFieldOf("armor_num", 0.0).forGetter(RawCombat::armorNum),
                Codec.DOUBLE.optionalFieldOf("armor_toughness", 0.0).forGetter(RawCombat::armorToughness)
        ).apply(instance, RawCombat::new));
    }

    /** 按槽序号记录的待折算或已写入附魔槽条目。 */
    public record EnchantmentSlot(String name, String namespace, double levelValue) {
        public static final EnchantmentSlot EMPTY = new EnchantmentSlot("", "", 0);
        public static final Codec<EnchantmentSlot> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.optionalFieldOf("name", "").forGetter(EnchantmentSlot::name),
                Codec.STRING.optionalFieldOf("namespace", "").forGetter(EnchantmentSlot::namespace),
                Codec.DOUBLE.optionalFieldOf("level_value", 0.0).forGetter(EnchantmentSlot::levelValue)
        ).apply(instance, EnchantmentSlot::new));

        public EnchantmentSlot {
            name = name == null ? "" : name;
            namespace = namespace == null ? "" : namespace;
        }

        public boolean isEmpty() {
            return name.isEmpty() && namespace.isEmpty() && levelValue == 0;
        }
    }

    /** 图纸九槽原料声明。 */
    public record IngredientSlot(String id, String name, String nameComponent, int count) {
        public static final IngredientSlot EMPTY = new IngredientSlot("", "", "", 0);
        public static final Codec<IngredientSlot> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                Codec.STRING.optionalFieldOf("id", "").forGetter(IngredientSlot::id),
                Codec.STRING.optionalFieldOf("name", "").forGetter(IngredientSlot::name),
                Codec.STRING.optionalFieldOf("name_component", "").forGetter(IngredientSlot::nameComponent),
                Codec.INT.optionalFieldOf("count", 0).forGetter(IngredientSlot::count)
        ).apply(instance, IngredientSlot::new));

        public IngredientSlot {
            id = id == null ? "" : id;
            name = name == null ? "" : name;
            nameComponent = nameComponent == null ? "" : nameComponent;
        }
    }

    public static final EquipmentRefinement EMPTY = new EquipmentRefinement(
            Identity.EMPTY, RawPools.EMPTY, RawCombat.EMPTY, EquipmentStats.EMPTY,
            false, List.of(), 0, List.of(), List.of());
    public static final Codec<EquipmentRefinement> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identity.CODEC.optionalFieldOf("identity", Identity.EMPTY).forGetter(EquipmentRefinement::identity),
            RawPools.CODEC.optionalFieldOf("raw_pools", RawPools.EMPTY).forGetter(EquipmentRefinement::rawPools),
            RawCombat.CODEC.optionalFieldOf("raw_combat", RawCombat.EMPTY).forGetter(EquipmentRefinement::rawCombat),
            EquipmentStats.CODEC.optionalFieldOf("stats", EquipmentStats.EMPTY).forGetter(EquipmentRefinement::stats),
            Codec.BOOL.optionalFieldOf("special_artifact", false).forGetter(EquipmentRefinement::specialArtifact),
            SpecialTrait.CODEC.listOf().optionalFieldOf("special_traits", List.of()).forGetter(EquipmentRefinement::specialTraits),
            Codec.INT.optionalFieldOf("enchantment_count", 0).forGetter(EquipmentRefinement::enchantmentCount),
            EnchantmentSlot.CODEC.listOf().optionalFieldOf("enchantments", List.of()).forGetter(EquipmentRefinement::enchantments),
            IngredientSlot.CODEC.listOf().optionalFieldOf("recipe_ingredients", List.of()).forGetter(EquipmentRefinement::recipeIngredients)
    ).apply(instance, EquipmentRefinement::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, EquipmentRefinement> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public EquipmentRefinement {
        identity = identity == null ? Identity.EMPTY : identity;
        rawPools = rawPools == null ? RawPools.EMPTY : rawPools;
        rawCombat = rawCombat == null ? RawCombat.EMPTY : rawCombat;
        stats = stats == null ? EquipmentStats.EMPTY : stats;
        specialTraits = List.copyOf(specialTraits);
        enchantments = List.copyOf(enchantments);
        recipeIngredients = List.copyOf(recipeIngredients);
    }

    public boolean isEmpty() {
        return equals(EMPTY);
    }

    public boolean hasTrait(SpecialTrait trait) {
        return specialTraits.contains(trait);
    }

    public EnchantmentSlot enchantment(int index) {
        return index >= 0 && index < enchantments.size() ? enchantments.get(index) : EnchantmentSlot.EMPTY;
    }

    public EquipmentRefinement withSpecialArtifact(boolean value) {
        return new EquipmentRefinement(identity, rawPools, rawCombat, stats, value,
                specialTraits, enchantmentCount, enchantments, recipeIngredients);
    }

    public EquipmentRefinement withItemLevelNum(int value) {
        Identity next = new Identity(identity.recipeName(), identity.recipeNameComponent(), identity.itemId(),
                identity.description(), identity.descriptionComponent(), identity.type(), identity.itemLevel(),
                value, identity.sourceCarrierId());
        return new EquipmentRefinement(next, rawPools, rawCombat, stats, specialArtifact,
                specialTraits, enchantmentCount, enchantments, recipeIngredients);
    }

    public EquipmentRefinement withWeightNum(int value) {
        RawPools next = new RawPools(value, rawPools.expNum(), rawPools.heaNum(), rawPools.heaRecNum(),
                rawPools.powerNum(), rawPools.powerRecNum(), rawPools.jingNum(), rawPools.jingRecNum());
        return new EquipmentRefinement(identity, next, rawCombat, stats, specialArtifact,
                specialTraits, enchantmentCount, enchantments, recipeIngredients);
    }

    public EquipmentRefinement withCultivatedAttack(boolean spell, int newStat) {
        EquipmentStats nextStats = new EquipmentStats(stats.health(), stats.power(), stats.soul(),
                stats.physicalDefense(), stats.spellDefense(), stats.soulDefense(),
                stats.knockbackResistance(), stats.attackSpeed(), stats.moveSpeed(),
                stats.physicalAttack(), spell ? newStat : stats.spellAttack(), spell ? stats.soulAttack() : newStat,
                stats.armor(), stats.recovery(), stats.toughness());
        RawCombat nextCombat = new RawCombat(rawCombat.attNum(), rawCombat.attDefNum(),
                spell ? (int) rawCombat.manaNum() + 100 : rawCombat.manaNum(), rawCombat.manaDefNum(),
                spell ? rawCombat.soulNum() : (int) rawCombat.soulNum() + 100, rawCombat.soulDefNum(),
                rawCombat.speNum(), rawCombat.attSpeedNum(), rawCombat.knockbackNum(),
                rawCombat.armorNum(), rawCombat.armorToughness());
        return new EquipmentRefinement(identity, rawPools, nextCombat, nextStats, specialArtifact,
                specialTraits, enchantmentCount, enchantments, recipeIngredients);
    }

    public static Mutable mutable() {
        return new Mutable();
    }

    public Mutable toMutable() {
        return new Mutable(this);
    }

    /** 炼器与图纸预览共用的强类型可变构建器。 */
    public static final class Mutable {
        private String recipeName = "";
        private String recipeNameComponent = "";
        private String itemId = "";
        private String description = "";
        private String descriptionComponent = "";
        private String type = "";
        private String itemLevel = "";
        private int itemLevelNum;
        private String sourceCarrierId = "";
        private int weightNum;
        private double expNum;
        private double heaNum;
        private double heaRecNum;
        private double powerNum;
        private double powerRecNum;
        private double jingNum;
        private double jingRecNum;
        private double attNum;
        private double attDefNum;
        private double manaNum;
        private double manaDefNum;
        private double soulNum;
        private double soulDefNum;
        private double speNum;
        private double attSpeedNum;
        private double knockbackNum;
        private double armorNum;
        private double armorToughness;
        private int healthMax;
        private int healthRec;
        private int powerMax;
        private int powerRec;
        private int soulMax;
        private int soulRec;
        private int physicalAttack;
        private int physicalDefense;
        private int spellAttack;
        private int spellDefense;
        private int soulAttack;
        private int soulDefense;
        private double moveSpeed;
        private double attackSpeed;
        private double knockbackResistance;
        private int armor;
        private int toughness;
        private boolean specialArtifact;
        private final List<SpecialTrait> specialTraits = new ArrayList<>();
        private int enchantmentCount;
        private final List<EnchantmentSlot> enchantments = new ArrayList<>();
        private final List<IngredientSlot> recipeIngredients = new ArrayList<>();

        private Mutable() {
        }

        private Mutable(EquipmentRefinement source) {
            recipeName = source.identity.recipeName();
            recipeNameComponent = source.identity.recipeNameComponent();
            itemId = source.identity.itemId();
            description = source.identity.description();
            descriptionComponent = source.identity.descriptionComponent();
            type = source.identity.type();
            itemLevel = source.identity.itemLevel();
            itemLevelNum = source.identity.itemLevelNum();
            sourceCarrierId = source.identity.sourceCarrierId();
            weightNum = source.rawPools.weightNum();
            expNum = source.rawPools.expNum();
            heaNum = source.rawPools.heaNum();
            heaRecNum = source.rawPools.heaRecNum();
            powerNum = source.rawPools.powerNum();
            powerRecNum = source.rawPools.powerRecNum();
            jingNum = source.rawPools.jingNum();
            jingRecNum = source.rawPools.jingRecNum();
            attNum = source.rawCombat.attNum();
            attDefNum = source.rawCombat.attDefNum();
            manaNum = source.rawCombat.manaNum();
            manaDefNum = source.rawCombat.manaDefNum();
            soulNum = source.rawCombat.soulNum();
            soulDefNum = source.rawCombat.soulDefNum();
            speNum = source.rawCombat.speNum();
            attSpeedNum = source.rawCombat.attSpeedNum();
            knockbackNum = source.rawCombat.knockbackNum();
            armorNum = source.rawCombat.armorNum();
            armorToughness = source.rawCombat.armorToughness();
            setStats(source.stats);
            specialArtifact = source.specialArtifact;
            specialTraits.addAll(source.specialTraits);
            enchantmentCount = source.enchantmentCount;
            enchantments.addAll(source.enchantments);
            recipeIngredients.addAll(source.recipeIngredients);
        }

        public String recipeName() { return recipeName; }
        public void setRecipeName(String value) { recipeName = value == null ? "" : value; }
        public String recipeNameComponent() { return recipeNameComponent; }
        public void setRecipeNameComponent(String value) { recipeNameComponent = value == null ? "" : value; }
        public String itemId() { return itemId; }
        public void setItemId(String value) { itemId = value == null ? "" : value; }
        public String description() { return description; }
        public void setDescription(String value) { description = value == null ? "" : value; }
        public String descriptionComponent() { return descriptionComponent; }
        public void setDescriptionComponent(String value) { descriptionComponent = value == null ? "" : value; }
        public String type() { return type; }
        public void setType(String value) { type = value == null ? "" : value; }
        public String itemLevel() { return itemLevel; }
        public void setItemLevel(String value) { itemLevel = value == null ? "" : value; }
        public int itemLevelNum() { return itemLevelNum; }
        public void setItemLevelNum(int value) { itemLevelNum = value; }
        public String sourceCarrierId() { return sourceCarrierId; }
        public void setSourceCarrierId(String value) { sourceCarrierId = value == null ? "" : value; }

        public int weightNum() { return weightNum; }
        public void setWeightNum(int value) { weightNum = value; }
        public double expNum() { return expNum; }
        public void setExpNum(double value) { expNum = value; }
        public double heaNum() { return heaNum; }
        public void setHeaNum(double value) { heaNum = value; }
        public double heaRecNum() { return heaRecNum; }
        public void setHeaRecNum(double value) { heaRecNum = value; }
        public double powerNum() { return powerNum; }
        public void setPowerNum(double value) { powerNum = value; }
        public double powerRecNum() { return powerRecNum; }
        public void setPowerRecNum(double value) { powerRecNum = value; }
        public double jingNum() { return jingNum; }
        public void setJingNum(double value) { jingNum = value; }
        public double jingRecNum() { return jingRecNum; }
        public void setJingRecNum(double value) { jingRecNum = value; }

        public double attNum() { return attNum; }
        public void setAttNum(double value) { attNum = value; }
        public double attDefNum() { return attDefNum; }
        public void setAttDefNum(double value) { attDefNum = value; }
        public double manaNum() { return manaNum; }
        public void setManaNum(double value) { manaNum = value; }
        public double manaDefNum() { return manaDefNum; }
        public void setManaDefNum(double value) { manaDefNum = value; }
        public double soulNum() { return soulNum; }
        public void setSoulNum(double value) { soulNum = value; }
        public double soulDefNum() { return soulDefNum; }
        public void setSoulDefNum(double value) { soulDefNum = value; }
        public double speNum() { return speNum; }
        public void setSpeNum(double value) { speNum = value; }
        public double attSpeedNum() { return attSpeedNum; }
        public void setAttSpeedNum(double value) { attSpeedNum = value; }
        public double knockbackNum() { return knockbackNum; }
        public void setKnockbackNum(double value) { knockbackNum = value; }
        public double armorNum() { return armorNum; }
        public void setArmorNum(double value) { armorNum = value; }
        public double armorToughness() { return armorToughness; }
        public void setArmorToughness(double value) { armorToughness = value; }

        public double rawAttribute(String key) {
            return switch (key) {
                case "expnum" -> expNum;
                case "heanum" -> heaNum;
                case "hearecnum" -> heaRecNum;
                case "powernum" -> powerNum;
                case "powerrecnum" -> powerRecNum;
                case "jingnum" -> jingNum;
                case "jingrecnum" -> jingRecNum;
                case "attnum" -> attNum;
                case "attdefnum" -> attDefNum;
                case "mananum" -> manaNum;
                case "manadefnum" -> manaDefNum;
                case "soulnum" -> soulNum;
                case "souldefnum" -> soulDefNum;
                case "spenum" -> speNum;
                case "attspeednum" -> attSpeedNum;
                case "knockbacknum" -> knockbackNum;
                case "armnum" -> armorNum;
                case "armortoughness" -> armorToughness;
                default -> 0;
            };
        }

        public void setRawAttribute(String key, double value) {
            switch (key) {
                case "expnum" -> expNum = value;
                case "heanum" -> heaNum = value;
                case "hearecnum" -> heaRecNum = value;
                case "powernum" -> powerNum = value;
                case "powerrecnum" -> powerRecNum = value;
                case "jingnum" -> jingNum = value;
                case "jingrecnum" -> jingRecNum = value;
                case "attnum" -> attNum = value;
                case "attdefnum" -> attDefNum = value;
                case "mananum" -> manaNum = value;
                case "manadefnum" -> manaDefNum = value;
                case "soulnum" -> soulNum = value;
                case "souldefnum" -> soulDefNum = value;
                case "spenum" -> speNum = value;
                case "attspeednum" -> attSpeedNum = value;
                case "knockbacknum" -> knockbackNum = value;
                case "armnum" -> armorNum = value;
                case "armortoughness" -> armorToughness = value;
                default -> { }
            }
        }

        public int healthMax() { return healthMax; }
        public void setHealthMax(int value) { healthMax = value; }
        public int healthRec() { return healthRec; }
        public void setHealthRec(int value) { healthRec = value; }
        public int powerMax() { return powerMax; }
        public void setPowerMax(int value) { powerMax = value; }
        public int powerRec() { return powerRec; }
        public void setPowerRec(int value) { powerRec = value; }
        public int soulMax() { return soulMax; }
        public void setSoulMax(int value) { soulMax = value; }
        public int soulRec() { return soulRec; }
        public void setSoulRec(int value) { soulRec = value; }
        public int physicalAttack() { return physicalAttack; }
        public void setPhysicalAttack(int value) { physicalAttack = value; }
        public int physicalDefense() { return physicalDefense; }
        public void setPhysicalDefense(int value) { physicalDefense = value; }
        public int spellAttack() { return spellAttack; }
        public void setSpellAttack(int value) { spellAttack = value; }
        public int spellDefense() { return spellDefense; }
        public void setSpellDefense(int value) { spellDefense = value; }
        public int soulAttack() { return soulAttack; }
        public void setSoulAttack(int value) { soulAttack = value; }
        public int soulDefense() { return soulDefense; }
        public void setSoulDefense(int value) { soulDefense = value; }
        public double moveSpeed() { return moveSpeed; }
        public void setMoveSpeed(double value) { moveSpeed = value; }
        public double attackSpeed() { return attackSpeed; }
        public void setAttackSpeed(double value) { attackSpeed = value; }
        public double knockbackResistance() { return knockbackResistance; }
        public void setKnockbackResistance(double value) { knockbackResistance = value; }
        public int armor() { return armor; }
        public void setArmor(int value) { armor = value; }
        public int toughness() { return toughness; }
        public void setToughness(int value) { toughness = value; }

        public void setStats(EquipmentStats stats) {
            EquipmentStats source = stats == null ? EquipmentStats.EMPTY : stats;
            healthMax = source.health();
            healthRec = source.recovery().health();
            powerMax = source.power();
            powerRec = source.recovery().power();
            soulMax = source.soul();
            soulRec = source.recovery().soul();
            physicalAttack = source.physicalAttack();
            physicalDefense = source.physicalDefense();
            spellAttack = source.spellAttack();
            spellDefense = source.spellDefense();
            soulAttack = source.soulAttack();
            soulDefense = source.soulDefense();
            moveSpeed = source.moveSpeed();
            attackSpeed = source.attackSpeed();
            knockbackResistance = source.knockbackResistance();
            armor = source.armor();
            toughness = source.toughness();
        }

        public EquipmentStats buildStats() {
            return new EquipmentStats(healthMax, powerMax, soulMax, physicalDefense, spellDefense, soulDefense,
                    knockbackResistance, attackSpeed, moveSpeed, physicalAttack, spellAttack, soulAttack, armor,
                    new Recovery(healthRec, powerRec, soulRec), toughness);
        }

        public void setSpecialArtifact(boolean value) {
            specialArtifact = value;
        }

        public void addTrait(String traitId) {
            SpecialTrait trait = SpecialTrait.byId(traitId);
            if (trait != null && !specialTraits.contains(trait)) specialTraits.add(trait);
        }

        public int enchantmentCount() { return enchantmentCount; }
        public void setEnchantmentCount(int value) { enchantmentCount = value; }

        public EnchantmentSlot enchantment(int slot) {
            return slot >= 0 && slot < enchantments.size() ? enchantments.get(slot) : EnchantmentSlot.EMPTY;
        }

        public void setEnchantment(int slot, String name, String namespace, double levelValue) {
            while (enchantments.size() <= slot) enchantments.add(EnchantmentSlot.EMPTY);
            enchantments.set(slot, new EnchantmentSlot(name, namespace, levelValue));
        }

        public void setRecipeIngredients(List<IngredientSlot> slots) {
            recipeIngredients.clear();
            if (slots != null) recipeIngredients.addAll(slots);
        }

        public EquipmentRefinement toImmutable() {
            Identity id = new Identity(recipeName, recipeNameComponent, itemId, description, descriptionComponent,
                    type, itemLevel, itemLevelNum, sourceCarrierId);
            RawPools pools = new RawPools(weightNum, expNum, heaNum, heaRecNum, powerNum, powerRecNum, jingNum, jingRecNum);
            RawCombat combat = new RawCombat(attNum, attDefNum, manaNum, manaDefNum, soulNum, soulDefNum,
                    speNum, attSpeedNum, knockbackNum, armorNum, armorToughness);
            return new EquipmentRefinement(id, pools, combat, buildStats(), specialArtifact,
                    specialTraits, enchantmentCount, enchantments, recipeIngredients);
        }
    }
}
