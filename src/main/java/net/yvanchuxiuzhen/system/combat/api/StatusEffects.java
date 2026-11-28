package net.yvanchuxiuzhen.system.combat.api;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.combat.data.CombatData;

/** 本 Mod 状态效果的查询、移除与实体状态标记，效果按路径名（如 {@code effect_036}）指定。 */
public final class StatusEffects {
    /** 眩晕（effect_001）：无法移动或施放技能。 */
    public static final String STUN = "effect_001";
    /** 沉默（effect_002）：禁止施法或触发部分法宝/神通。 */
    public static final String SILENCE = "effect_002";
    /** 剧痛（effect_003）。 */
    public static final String PAIN = "effect_003";
    /** 流血（effect_004）：持续流血并向吸血石充血。 */
    public static final String BLEED = "effect_004";
    /** 无力（effect_005）。 */
    public static final String WEAKNESS = "effect_005";
    /** 发抖（effect_006）。 */
    public static final String TREMOR = "effect_006";
    /** 重伤（effect_007）：禁止修炼自然回血。 */
    public static final String HEAVY_WOUND = "effect_007";
    /** 永久生命提升（effect_008）。 */
    public static final String PERM_HEALTH = "effect_008";
    /** 永久物理攻击提升（effect_009）。 */
    public static final String PERM_ATTACK = "effect_009";
    /** 灵力恢复（effect_010）。 */
    public static final String POWER_REGEN = "effect_010";
    /** 瞬间灵力恢复（effect_011）。 */
    public static final String INSTANT_POWER = "effect_011";
    /** 永久灵力上限提升（effect_012）。 */
    public static final String PERM_POWER_MAX = "effect_012";
    /** 法术伤害提高（effect_013）。 */
    public static final String MANA_BOOST = "effect_013";
    /** 永久法术伤害提高（effect_014）。 */
    public static final String PERM_MANA_BOOST = "effect_014";
    /** 提高修为（effect_015）。 */
    public static final String EXP_BOOST = "effect_015";
    /** 瞬间提高修为（effect_016）。 */
    public static final String INSTANT_EXP = "effect_016";
    /** 精力恢复（effect_017）。 */
    public static final String SOUL_REGEN = "effect_017";
    /** 瞬间精力恢复（effect_018）。 */
    public static final String INSTANT_SOUL = "effect_018";
    /** 永久精力提高（effect_019）。 */
    public static final String PERM_SOUL = "effect_019";
    /** 精力伤害提高（effect_020）。 */
    public static final String SOUL_DAMAGE_BOOST = "effect_020";
    /** 永久精力伤害提高（effect_021）。 */
    public static final String PERM_SOUL_DAMAGE = "effect_021";
    /** 雷劫抗性（effect_022）。 */
    public static final String THUNDER_RESIST = "effect_022";
    /** 阳火炙烤（effect_023）。 */
    public static final String YANG_SCORCH = "effect_023";
    /** 阴火灼烧（effect_024）。 */
    public static final String YIN_BURN = "effect_024";
    /** 修炼加持（effect_025）。 */
    public static final String CULTIVATION_BOOST = "effect_025";
    /** 炼体修炼加持（effect_026）。 */
    public static final String BODY_CULTIVATION_BOOST = "effect_026";
    /** 炼魂修炼加持（effect_027）。 */
    public static final String SOUL_CULTIVATION_BOOST = "effect_027";
    /** 食用主食（effect_028）。 */
    public static final String FOOD_STAPLE = "effect_028";
    /** 食用菜肴（effect_029）。 */
    public static final String FOOD_DISH = "effect_029";
    /** 食用汤水（effect_030）。 */
    public static final String FOOD_SOUP = "effect_030";
    /** 辟谷（effect_031）。 */
    public static final String BIGU = "effect_031";
    /** 幻音（effect_032）。 */
    public static final String ILLUSION_SOUND = "effect_032";
    /** 僵直（effect_033）。 */
    public static final String STIFF = "effect_033";
    /** 逃跑（effect_034）。 */
    public static final String FLEE = "effect_034";
    /** 禁空（effect_035）。 */
    public static final String NO_FLY = "effect_035";
    /** 手下留情（effect_036）：保留目标 1 点生命不致死。 */
    public static final String MERCY = "effect_036";
    /** 妖兽升级（effect_037）。 */
    public static final String CREATURE_LEVEL_UP = "effect_037";

    /** 金系技能冷却（skilleffect_01）。 */
    public static final String SKILL_CD_GOLD = "skilleffect_01";
    /** 水系技能冷却（skilleffect_02）。 */
    public static final String SKILL_CD_WATER = "skilleffect_02";
    /** 木系技能冷却（skilleffect_03）。 */
    public static final String SKILL_CD_WOOD = "skilleffect_03";
    /** 火系技能冷却（skilleffect_04）。 */
    public static final String SKILL_CD_FIRE = "skilleffect_04";
    /** 土系技能冷却（skilleffect_05）。 */
    public static final String SKILL_CD_EARTH = "skilleffect_05";
    /** 阴阳技能冷却（skilleffect_06）。 */
    public static final String SKILL_CD_YINYANG = "skilleffect_06";
    /** 战斗状态（skilleffect_07）。 */
    public static final String IN_COMBAT = "skilleffect_07";
    /** 霸体状态（skilleffect_08）。 */
    public static final String SUPER_ARMOR = "skilleffect_08";
    /** 施法中，无法移动（skilleffect_09）。 */
    public static final String SEAL = "skilleffect_09";

    /** 毒药：断肠（duyao_01）。 */
    public static final String POISON_DUANCHANG = "duyao_01";
    /** 毒药：罗刹（duyao_02）。 */
    public static final String POISON_LUOCHA = "duyao_02";
    /** 毒药：雷公藤（duyao_03）。 */
    public static final String POISON_LEIGONGTENG = "duyao_03";
    /** 毒药：鹤顶红（duyao_04）。 */
    public static final String POISON_HEDINGHONG = "duyao_04";
    /** 毒药：瘴气（duyao_05）。 */
    public static final String POISON_ZHANGQI = "duyao_05";
    /** 毒药：含笑半步颠（duyao_06）。 */
    public static final String POISON_HANXIAOBANBUDIAN = "duyao_06";
    /** 毒药：一日丧命散（duyao_07）。 */
    public static final String POISON_YIRISANGMINGSAN = "duyao_07";
    /** 毒药：砒霜（duyao_08）。 */
    public static final String POISON_PISHUANG = "duyao_08";
    /** 毒药：番木鳖（duyao_09）。 */
    public static final String POISON_FANMUBIE = "duyao_09";
    /** 毒药：蜂毒（duyao_10）。 */
    public static final String POISON_FENGDU = "duyao_10";
    /** 毒药：青藤毒（duyao_11）。 */
    public static final String POISON_QINGTENG = "duyao_11";
    /** 毒药：寒毒（duyao_12）。 */
    public static final String POISON_HANDU = "duyao_12";
    /** 毒药：赤炼毒（duyao_13）。 */
    public static final String POISON_CHILIAN = "duyao_13";
    /** 毒药：烙毒（duyao_14）。 */
    public static final String POISON_LAODU = "duyao_14";
    /** 毒药：蛇纹毒（duyao_15）。 */
    public static final String POISON_SHEWEN = "duyao_15";
    /** 毒药：火毒（duyao_16）。 */
    public static final String POISON_HUODU = "duyao_16";
    /** 毒药：孢子（duyao_17）。 */
    public static final String POISON_BAOZI = "duyao_17";
    /** 毒药：见血封喉（duyao_18）。 */
    public static final String POISON_JIANXUEFENGHOU = "duyao_18";
    /** 毒药：毒厄丹（duyao_19）。 */
    public static final String POISON_DUEDAN = "duyao_19";
    /** 毒药：尸毒（duyao_20）。 */
    public static final String POISON_SHIDU = "duyao_20";
    /** 毒药：曼陀罗（duyao_21）。 */
    public static final String POISON_MANTUOLUO = "duyao_21";

    private StatusEffects() {
    }

    /** 阴四阵法写入本体标记；来源不调用生物的 AI 开关。 */
    public static void markEntityNoAi(Entity target) {
        target.setData(CombatData.ENTITY_STATE, target.getData(CombatData.ENTITY_STATE).withNoAi(true));
    }

    public static boolean isEntityNoAi(Entity target) {
        return target.getData(CombatData.ENTITY_STATE).noAi();
    }

    /** 阵法写入来源禁空标记；技能与飞行法器各自在下一次推进时消费。 */
    public static void markEntityFlightBlocked(Entity target) {
        target.setData(CombatData.ENTITY_STATE, target.getData(CombatData.ENTITY_STATE).withFlightBlocked(true));
    }

    public static boolean isEntityFlightBlocked(Entity target) {
        return target.getData(CombatData.ENTITY_STATE).flightBlocked();
    }

    public static boolean consumeEntityFlightBlock(Entity target) {
        var state = target.getData(CombatData.ENTITY_STATE);
        if (!state.flightBlocked()) return false;
        target.setData(CombatData.ENTITY_STATE, state.withFlightBlocked(false));
        return true;
    }

    public static Holder<MobEffect> holder(String effect) {
        return BuiltInRegistries.MOB_EFFECT.getHolderOrThrow(
                ResourceKey.create(Registries.MOB_EFFECT, ResourceLocation.fromNamespaceAndPath(ModId.VALUE, effect)));
    }

    /** 实体当前身上该效果的等级（来源的 {@code getAmplifier}），没有为 0。 */
    public static int amplifier(LivingEntity entity, String effect) {
        MobEffectInstance instance = entity.getEffect(holder(effect));
        return instance == null ? 0 : instance.getAmplifier();
    }

    public static boolean has(LivingEntity entity, String effect) {
        return entity.hasEffect(holder(effect));
    }

    public static void remove(LivingEntity entity, String effect) {
        entity.removeEffect(holder(effect));
    }

    /** 附加该效果，覆盖或叠加按原版 {@code addEffect} 的规则。 */
    public static void add(LivingEntity entity, String effect, int duration, int amplifier) {
        entity.addEffect(new MobEffectInstance(holder(effect), duration, amplifier));
    }

    /** 附加该效果，为环境效果且不显示粒子（来源 {@code new MobEffectInstance(效果, 时长, 等级, true, false)}）。 */
    public static void addHidden(LivingEntity entity, String effect, int duration, int amplifier) {
        entity.addEffect(new MobEffectInstance(holder(effect), duration, amplifier, true, false));
    }
}
