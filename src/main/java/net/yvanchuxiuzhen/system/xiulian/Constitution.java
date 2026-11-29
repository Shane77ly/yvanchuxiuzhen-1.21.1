package net.yvanchuxiuzhen.system.xiulian;

import java.util.List;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionEntry;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;

/**
 * 体质（来源 {@code constitution} 字段的取值）与出身界面关闭时写入的修正（来源 {@code PlayerJoin02} 后半段）。
 * 随机体质覆盖 1–12 全部体质（{@link #rolled}，Q21）；不是前 11 种的体质（含空体质）按第 12 种生效。
 */
public enum Constitution {
    TAICHU("太初混沌体", List.of(new Bonus(ConstitutionModifier.LEVELUP_CORRECT_XIUWEIXISHOU, 0.02))),
    YINYANG("阴阳双生体", List.of()),
    DANFENG("丹凤流金体", List.of(new Bonus(ConstitutionModifier.GOLD_ATT_CORRECT_PERCENTAGE, 0.05))),
    XIANTIAN("先天纯水体", List.of(new Bonus(ConstitutionModifier.WATER_ATT_CORRECT_PERCENTAGE, 0.05))),
    YIMU("乙木元阴体", List.of(new Bonus(ConstitutionModifier.TREE_ATT_CORRECT_PERCENTAGE, 0.05))),
    XIULUO("修罗圣火体", List.of(new Bonus(ConstitutionModifier.FIRE_ATT_CORRECT_PERCENTAGE, 0.05))),
    DAHUANG("大荒印道体", List.of(new Bonus(ConstitutionModifier.SOIL_ATT_CORRECT_PERCENTAGE, 0.05))),
    XIAGUANG("霞光幻灵体", List.of(new Bonus(ConstitutionModifier.LIGHT_ATT_CORRECT_PERCENTAGE, 0.05), new Bonus(ConstitutionModifier.LIGHT_DEF_CORRECT_PERCENTAGE, 0.05))),
    JIUTIAN("九天映霆体", List.of(new Bonus(ConstitutionModifier.THUNDER_ATT_CORRECT_PERCENTAGE, 0.05), new Bonus(ConstitutionModifier.THUNDER_DEF_CORRECT_PERCENTAGE, 0.05))),
    YUANJIN("渊尽寒寂体", List.of(new Bonus(ConstitutionModifier.ICE_ATT_CORRECT_PERCENTAGE, 0.05), new Bonus(ConstitutionModifier.ICE_DEF_CORRECT_PERCENTAGE, 0.05))),
    FENGDONG("风动玉髓体", List.of(new Bonus(ConstitutionModifier.WIND_ATT_CORRECT_PERCENTAGE, 0.05), new Bonus(ConstitutionModifier.WIND_DEF_CORRECT_PERCENTAGE, 0.05))),
    CHUNYANG("纯阳合剑体", List.of(new Bonus(ConstitutionModifier.ATTACK_ATT_CORRECT_PERCENTAGE, 0.05)));

    /** 阴阳双生体另把修为效率 {@code experience_rate} 加 0.3。 */
    public static final double YINYANG_EXPERIENCE_RATE = 0.3;

    private final String title;
    private final List<Bonus> bonuses;

    Constitution(String title, List<Bonus> bonuses) {
        this.title = title;
        this.bonuses = bonuses;
    }

    /** 修正值键与加值。 */
    public record Bonus(ConstitutionModifier modifier, double amount) {
    }

    public String title() {
        return title;
    }

    public List<Bonus> bonuses() {
        return bonuses;
    }

    /** 对应的丹田已开启体质编号（1–12）。 */
    public int openId() {
        return ordinal() + 1;
    }

    /** 打开的体质标记 {@code tizhiopen_001}–{@code 012}。 */
    public String openKey() {
        return ConstitutionEntry.flagName(openId());
    }

    /** 随机数 1–10 对应的体质。 */
    public static Constitution rolled(int roll) {
        return values()[roll - 1];
    }

    /** 关闭出身界面时按名字生效的体质；不是前 11 种时为纯阳合剑体。 */
    public static Constitution applied(String title) {
        for (Constitution constitution : values()) {
            if (constitution.title.equals(title)) {
                return constitution;
            }
        }
        return CHUNYANG;
    }
}
