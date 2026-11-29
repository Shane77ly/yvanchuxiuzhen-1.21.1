package net.yvanchuxiuzhen.system.xiulian.api;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

/**
 * 玩家体质、金丹、元婴与成长系统写入的强类型属性修正键。
 */
public enum ConstitutionModifier implements StringRepresentable {
    ALCOHOL_DIGESTION("AlcoholDigestion"),
    ALCOHOL_DIGESTION_PERCENTAGE("AlcoholDigestionPercentage"),
    ALCOHOL_PATIENCE("AlcoholPatience"),
    ALCOHOL_PATIENCE_PERCENTAGE("AlcoholPatiencePercentage"),

    ATTACK_ATT_CORRECT_PERCENTAGE("AttackAttCorrectPercentage"),
    ATTACK_DEF_CORRECT_PERCENTAGE("AttackDefCorrectPercentage"),
    MANA_ATT_CORRECT_PERCENTAGE("ManaAttCorrectPercentage"),
    MANA_DEF_CORRECT_PERCENTAGE("ManaDefDefCorrectPercentage"),
    SOUL_ATT_JING_PERCENTAGE("SoulattofjingAttCorrectPercentage"),
    SOUL_ATT_YIN_PERCENTAGE("SoulattofyinAttCorrectPercentage"),
    SOUL_DEF_JING_PERCENTAGE("SouldefofjingAttCorrectPercentage"),
    SOUL_DEF_YIN_PERCENTAGE("SouldefofyinAttCorrectPercentage"),

    GOLD_ATT_CORRECT("GoldAttCorrect"),
    GOLD_ATT_CORRECT_PERCENTAGE("GoldAttCorrectPercentage"),
    GOLD_DEF_CORRECT("GoldDefCorrect"),
    GOLD_DEF_CORRECT_PERCENTAGE("GoldDefCorrectPercentage"),
    WATER_ATT_CORRECT("WaterAttCorrect"),
    WATER_ATT_CORRECT_PERCENTAGE("WaterAttCorrectPercentage"),
    WATER_DEF_CORRECT("WaterDefCorrect"),
    WATER_DEF_CORRECT_PERCENTAGE("WaterDefCorrectPercentage"),
    TREE_ATT_CORRECT("TreeAttCorrect"),
    TREE_ATT_CORRECT_PERCENTAGE("TreeAttCorrectPercentage"),
    TREE_DEF_CORRECT("TreeDefCorrect"),
    TREE_DEF_CORRECT_PERCENTAGE("TreeDefCorrectPercentage"),
    FIRE_ATT_CORRECT("FireAttCorrect"),
    FIRE_ATT_CORRECT_PERCENTAGE("FireAttCorrectPercentage"),
    FIRE_DEF_CORRECT("FireDefCorrect"),
    FIRE_DEF_CORRECT_PERCENTAGE("FireDefCorrectPercentage"),
    SOIL_ATT_CORRECT("SoilAttCorrect"),
    SOIL_ATT_CORRECT_PERCENTAGE("SoilAttCorrectPercentage"),
    SOIL_DEF_CORRECT("SoilDefCorrect"),
    SOIL_DEF_CORRECT_PERCENTAGE("SoilDefCorrectPercentage"),
    LIGHT_ATT_CORRECT("LightAttCorrect"),
    LIGHT_ATT_CORRECT_PERCENTAGE("LightAttCorrectPercentage"),
    LIGHT_DEF_CORRECT("LightDefCorrect"),
    LIGHT_DEF_CORRECT_PERCENTAGE("LightDefCorrectPercentage"),
    DARK_ATT_CORRECT("DarkAttCorrect"),
    DARK_ATT_CORRECT_PERCENTAGE("DarkAttCorrectPercentage"),
    DARK_DEF_CORRECT("DarkDefCorrect"),
    DARK_DEF_CORRECT_PERCENTAGE("DarkDefCorrectPercentage"),
    THUNDER_ATT_CORRECT("ThunderAttCorrect"),
    THUNDER_ATT_CORRECT_PERCENTAGE("ThunderAttCorrectPercentage"),
    THUNDER_DEF_CORRECT("ThunderDefCorrect"),
    THUNDER_DEF_CORRECT_PERCENTAGE("ThunderDefCorrectPercentage"),
    ICE_ATT_CORRECT("IceAttCorrect"),
    ICE_ATT_CORRECT_PERCENTAGE("IceAttCorrectPercentage"),
    ICE_DEF_CORRECT("IceDefCorrect"),
    ICE_DEF_CORRECT_PERCENTAGE("IceDefCorrectPercentage"),
    WIND_ATT_CORRECT("WindAttCorrect"),
    WIND_ATT_CORRECT_PERCENTAGE("WindAttCorrectPercentage"),
    WIND_DEF_CORRECT("WindDefCorrect"),
    WIND_DEF_CORRECT_PERCENTAGE("WindDefCorrectPercentage"),
    YIN_ATT_CORRECT("YinAttCorrect"),
    YIN_ATT_CORRECT_PERCENTAGE("YinAttCorrectPercentage"),
    YIN_DEF_CORRECT("YinDefCorrect"),
    YIN_DEF_CORRECT_PERCENTAGE("YinDefCorrectPercentage"),
    YANG_ATT_CORRECT("YangAttCorrect"),
    YANG_ATT_CORRECT_PERCENTAGE("YangAttCorrectPercentage"),
    YANG_DEF_CORRECT("YangDefCorrect"),
    YANG_DEF_CORRECT_PERCENTAGE("YangDefCorrectPercentage"),

    HEALTH_ADD_SKILL_CORRECT("HealthAddSkillCorrect"),
    POWER_ADD_SKILL_CORRECT("PowerAddSkillCorrect"),
    JINGLI_ADD_SKILL_CORRECT("JingliAddSkillCorrect"),
    ATTACK_ADD_SKILL_CORRECT("AttackAddSkillCorrect"),
    MANA_ATT_ADD_SKILL_CORRECT("ManaAttAddSkillCorrect"),
    SOUL_ATT_ADD_SKILL_CORRECT("SoulattAddSkillCorrect"),
    SHOUYUAN_ADD_SKILL_CORRECT("ShouyvanAddSkillCorrect"),
    SHOUYUAN_ADD_SKILL_CORRECT_PERCENTAGE("ShouyvanAddSkillCorrectPercentage"),

    WEAPON_CULTIVATE_SPEED("WeaponCultivateSpeed"),
    SHORT_WEAPON_CULTIVATE_SPEED("ShortWeaponCultivateSpeed"),
    LONG_WEAPON_CULTIVATE_SPEED("LongWeaponCultivateSpeed"),
    REMOTE_WEAPON_CULTIVATE_SPEED("RemoteWeaponCultivateSpeed"),
    TAOISM_WEAPON_CULTIVATE_SPEED("TaoismWeaponCultivateSpeed"),
    BUDDHISM_WEAPON_CULTIVATE_SPEED("BuddhismWeaponCultivateSpeed"),
    CONFUCIAN_WEAPON_CULTIVATE_SPEED("ConfucianWeaponCultivateSpeed"),

    COLDDOWN_CORRECT("ColddownCorrect"),
    COLDDOWN_CORRECT_PERCENTAGE("ColddownCorrectPercentage"),
    SKILL_COLD_CORRECT_PERCENTAGE("SkillColdCorrectPercentage"),

    EWAI_EXPERIENCE("EwaiExperience"),
    EWAI_EXPERIENCE_PERCENTAGE("EwaiExperiencePercentage"),
    FULU_CONSUME_JINGLI("FuluConsumeJingli"),
    FULU_CONSUME_JINGLI_PERCENTAGE("FuluConsumeJingliPercentage"),

    HEALTH_RESTORE_PERCENTAGE("HealthRestorePercentage"),
    POWER_RESTORE_PERCENTAGE("PowerRestorePercentage"),
    JINGLI_RESTORE_PERCENTAGE("JingliRestorePercentage"),

    LEVEL_NUMBER_CORRECT("LevelNumberCorrect"),
    POISON_EFFECT_PERCENTAGE("PoisonEffectPercentage"),
    POISON_LOSE_EFFICACY_PERCENTAGE("PoisonLoseEfficacyPercentage"),

    SKILL_CONSUME_POWER("SkillConsumePower"),
    SKILL_CONSUME_POWER_PERCENTAGE("SkillConsumePowerPercentage"),
    SKILL_RESTORE_HEALTH("SkillRestoreHealth"),
    SKILL_RESTORE_HEALTH_PERCENTAGE("SkillRestoreHealthPercentage"),
    SKILL_RESTORE_POWER("SkillRestorePower"),
    SKILL_RESTORE_POWER_PERCENTAGE("SkillRestorePowerPercentage"),
    SKILL_RESTORE_JINGLI("SkillRestoreJingli"),
    SKILL_RESTORE_JINGLI_PERCENTAGE("SkillRestoreJingliPercentage"),

    THUNDER_SUFFERING_ATTACK("ThunderSufferingAttack"),
    THUNDER_SUFFERING_ATTACK_PERCENTAGE("ThunderSufferingAttackPercentage"),
    THUNDER_SUFFERING_NUMBER("ThunderSufferingNumber"),

    XIULIAN_COLD_CORRECT("XiulianColdCorrect"),
    XIULIAN_COLD_SHANGXIAN_CORRECT("XiulianColdShangxianCorrect"),
    XIULIANSUDU("Xiuliansudu"),
    XIULIANSUDU_PERCENTAGE("XiuliansuduPercentage"),

    REBIRTH_CORRECT_HEALTH("RebirthCorrectHealth"),
    REBIRTH_CORRECT_HEALTH_PERCENTAGE("RebirthCorrectHealthPercentage"),
    REBIRTH_CORRECT_POWER("RebirthCorrectPower"),
    REBIRTH_CORRECT_POWER_PERCENTAGE("RebirthCorrectPowerPercentage"),
    REBIRTH_CORRECT_JINGLI("RebirthCorrectJingli"),
    REBIRTH_CORRECT_JINGLI_PERCENTAGE("RebirthCorrectJingliPercentage"),
    REBIRTH_CORRECT_EXPERIENCE("RebirthCorrectExperience"),
    REBIRTH_CORRECT_EXPERIENCE_PERCENTAGE("RebirthCorrectExperiencePercentage"),
    REBIRTH_CORRECT_LIFETIME("RebirthCorrectLifetime"),
    REBIRTH_CORRECT_LIFETIME_PERCENTAGE("RebirthCorrectLifetimePercentage"),

    LEVELUP_CORRECT_HEALTH("LevelupCorrectHealth"),
    LEVELUP_CORRECT_HEALTH_RESTORE("LevelupCorrectHealthrestore"),
    LEVELUP_CORRECT_POWER("LevelupCorrectPower"),
    LEVELUP_CORRECT_POWER_RESTORE("LevelupCorrectPowerrestore"),
    LEVELUP_CORRECT_JINGLI("LevelupCorrectJingli"),
    LEVELUP_CORRECT_JINGLI_RESTORE("LevelupCorrectJinglirestore"),
    LEVELUP_CORRECT_ATTACK("LevelupCorrectAttack"),
    LEVELUP_CORRECT_ATTDEF("LevelupCorrectAttdef"),
    LEVELUP_CORRECT_MANA_ATT("LevelupCorrectManaAtt"),
    LEVELUP_CORRECT_MANADEF("LevelupCorrectManadef"),
    LEVELUP_CORRECT_SOUL_ATT("LevelupCorrectSoulatt"),
    LEVELUP_CORRECT_SOULDEF("LevelupCorrectSouldef"),
    LEVELUP_CORRECT_SHOUYUAN("LevelupCorrectShouyvan"),
    LEVELUP_CORRECT_SHOUYUAN_PERCENTAGE("LevelupCorrectShouyvanPercentage"),
    LEVELUP_CORRECT_SKILLNUMBER("LevelupCorrectSkillnumber"),
    LEVELUP_CORRECT_XIUWEIXISHOU("LevelupCorrectXiuweixishou"),
    LEVELUP_CORRECT_DAOTU("LevelupCorrectDaotu"),

    REALMUP_CORRECT_HEALTH("RealmupCorrectHealth"),
    REALMUP_CORRECT_HEALTH_RESTORE("RealmupCorrectHealthrestore"),
    REALMUP_CORRECT_POWER("RealmupCorrectPower"),
    REALMUP_CORRECT_POWER_RESTORE("RealmupCorrectPowerrestore"),
    REALMUP_CORRECT_JINGLI("RealmupCorrectJingli"),
    REALMUP_CORRECT_JINGLI_RESTORE("RealmupCorrectJinglirestore"),
    REALMUP_CORRECT_ATTACK("RealmupCorrectAttack"),
    REALMUP_CORRECT_ATTDEF("RealmupCorrectAttdef"),
    REALMUP_CORRECT_MANA_ATT("RealmupCorrectManaAtt"),
    REALMUP_CORRECT_MANADEF("RealmupCorrectManadef"),
    REALMUP_CORRECT_SOUL_ATT("RealmupCorrectSoulatt"),
    REALMUP_CORRECT_SOULDEF("RealmupCorrectSouldef"),
    REALMUP_CORRECT_SHOUYUAN("RealmupCorrectShouyvan"),
    REALMUP_CORRECT_SHOUYUAN_PERCENTAGE("RealmupCorrectShouyvanPercentage"),
    REALMUP_CORRECT_SKILLNUMBER("RealmupCorrectSkillnumber"),
    REALMUP_CORRECT_XIUWEIXISHOU("RealmupCorrectXiuweixishou"),
    REALMUP_CORRECT_DAOTU("RealmupCorrectDaotu");

    public static final Codec<ConstitutionModifier> CODEC = StringRepresentable.fromEnum(ConstitutionModifier::values);

    private final String serializedName;

    ConstitutionModifier(String serializedName) {
        this.serializedName = serializedName;
    }

    public String serializedName() {
        return serializedName;
    }

    @Override
    public String getSerializedName() {
        return serializedName;
    }
}
