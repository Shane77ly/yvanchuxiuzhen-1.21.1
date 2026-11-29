package net.yvanchuxiuzhen.system.xiulian;

import java.text.DecimalFormat;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.yvanchuxiuzhen.platform.content.SeamlessMenuProvider;
import net.minecraft.world.scores.Objective;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.attribute.api.PlayerAttributes;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionState;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationText;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;
import net.yvanchuxiuzhen.system.xiulian.content.LevelUpMenu;

/**
 * 境界提升（来源 {@code LEVELup}、{@code LevelupCorrect}、{@code RealmupCorrect}）。
 * 层数不超过 41 时加 1 并得属性点 5 + ⌊新层数 × 0.1⌋，再按体质等写入的升级修正调整成长；
 * 进入 1、11、21、31、41 层与 41 层以上时加寿元，11、21、31 与 41 层以上另按境界修正调整成长；
 * 进入 21 层凝结金丹、31 层孕育元婴（{@link GoldenCore}）。
 * 结束后把变化写成升级界面的 10 行文字，20 tick 后（记分项 {@code zdzttick} 为 0 时）打开升级界面。
 */
public final class LevelUp {
    /** 境界名（来源语言键 {@code levelname00}–{@code 41} 的中文；41 层以上同 41 层）。 */
    private static final List<String> REALM_NAMES = List.of("凡人",
            "练气一层", "练气二层", "练气三层", "练气四层", "练气五层", "练气六层", "练气七层", "练气八层", "练气九层", "练气十层",
            "筑基一阶", "筑基二阶", "筑基三阶", "筑基四阶", "筑基五阶", "筑基六阶", "筑基七阶", "筑基八阶", "筑基九阶", "筑基十阶",
            "结丹一转", "结丹二转", "结丹三转", "结丹四转", "结丹五转", "结丹六转", "结丹七转", "结丹八转", "结丹九转", "结丹十转",
            "元婴一重", "元婴二重", "元婴三重", "元婴四重", "元婴五重", "元婴六重", "元婴七重", "元婴八重", "元婴九重", "元婴十重",
            "化神");
    /** 升级修正与境界修正读取的属性项。 */
    private static final List<Correction> CORRECTIONS = List.of(
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_HEALTH, ConstitutionModifier.REALMUP_CORRECT_HEALTH, Stat.HEALTH_MAX),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_HEALTH_RESTORE, ConstitutionModifier.REALMUP_CORRECT_HEALTH_RESTORE, Stat.HEALTH_REC),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_POWER, ConstitutionModifier.REALMUP_CORRECT_POWER, Stat.POWER_MAX),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_POWER_RESTORE, ConstitutionModifier.REALMUP_CORRECT_POWER_RESTORE, Stat.POWER_REC),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_JINGLI, ConstitutionModifier.REALMUP_CORRECT_JINGLI, Stat.SOUL_MAX),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_JINGLI_RESTORE, ConstitutionModifier.REALMUP_CORRECT_JINGLI_RESTORE, Stat.SOUL_REC),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_ATTACK, ConstitutionModifier.REALMUP_CORRECT_ATTACK, Stat.ATTACK),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_ATTDEF, ConstitutionModifier.REALMUP_CORRECT_ATTDEF, Stat.ATTACK_DEF),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_MANA_ATT, ConstitutionModifier.REALMUP_CORRECT_MANA_ATT, Stat.MANA_ATT),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_MANADEF, ConstitutionModifier.REALMUP_CORRECT_MANADEF, Stat.MANA_DEF),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_SOUL_ATT, ConstitutionModifier.REALMUP_CORRECT_SOUL_ATT, Stat.SOUL_ATT),
            new Correction(ConstitutionModifier.LEVELUP_CORRECT_SOULDEF, ConstitutionModifier.REALMUP_CORRECT_SOULDEF, Stat.SOUL_DEF));
    private static final DecimalFormat WHOLE = new DecimalFormat("0");

    private record Correction(ConstitutionModifier levelup, ConstitutionModifier realmup, Stat stat) {
        ConstitutionModifier of(boolean realm) {
            return realm ? realmup : levelup;
        }
    }

    private LevelUp() {
    }

    /** 层数对应的境界名；41 层以上同 41 层（化神）。 */
    public static String realmName(int level) {
        return REALM_NAMES.get(Math.min(level, 41));
    }

    /** 层数 20、30、40 与 41 以上修为圆满时需要渡雷劫（来源 {@code Jiancelevel}）。 */
    public static boolean needsTribulation(double level) {
        return level == 20 || level == 30 || level == 40 || level >= 41;
    }

    /** 突破所需修为 = (100 + 层数² × 100) × 五行灵根之和 × 0.2。 */
    public static double experienceMax(ServerPlayer player) {
        double roots = 0;
        for (CultivationValue root : BirthSelection.ROOTS) {
            roots += Cultivation.get(player, root);
        }
        double level = Cultivation.get(player, CultivationValue.LEVEL_NUMBER);
        return (100 + Math.pow(level, 2) * 100) * roots * 0.2;
    }

    public static void levelUp(ServerPlayer player) {
        Cultivation.editTizhi(player, tizhi -> tizhi.setLevelUp(ConstitutionState.LevelUpDisplay.EMPTY));
        double skillBefore = Cultivation.get(player, CultivationValue.SKILL_POINTS);
        double lifetimeBefore = Cultivation.get(player, CultivationValue.LIFETIME);
        double[] before = new double[CORRECTIONS.size()];
        for (int i = 0; i < CORRECTIONS.size(); i++) {
            before[i] = PlayerAttributes.baseValue(player, CORRECTIONS.get(i).stat());
        }
        if (Cultivation.get(player, CultivationValue.LEVEL_NUMBER) <= 41) {
            Cultivation.add(player, CultivationValue.LEVEL_NUMBER, 1);
            double level = Cultivation.get(player, CultivationValue.LEVEL_NUMBER);
            Cultivation.add(player, CultivationValue.SKILL_POINTS, 5 + Math.floor(level * 0.1));
            correct(player, false);
        }
        double level = Cultivation.get(player, CultivationValue.LEVEL_NUMBER);
        // 来源0至40层只有精确整数分支更新境界名，小数与负层数保持原文本。
        if (level >= 41) {
            Cultivation.set(player, CultivationText.LEVEL_NAME, realmName(41));
        } else if (level >= 0 && level <= 40 && level == Math.floor(level)) {
            Cultivation.set(player, CultivationText.LEVEL_NAME, realmName((int) level));
        }
        String advance = "";
        if (level == 1) {
            Cultivation.add(player, CultivationValue.LIFETIME, 7300);
            advance = "进阶练气";
        } else if (level == 11) {
            advance = "进阶筑基";
            Cultivation.add(player, CultivationValue.LIFETIME, 36500);
            correct(player, true);
        } else if (level == 21) {
            advance = "进阶结丹";
            Cultivation.add(player, CultivationValue.LIFETIME, 73000);
            correct(player, true);
            GoldenCore.formCore(player);
        } else if (level == 31) {
            advance = "进阶元婴";
            Cultivation.add(player, CultivationValue.LIFETIME, 146000);
            correct(player, true);
            GoldenCore.formNascentSoul(player);
        } else if (level >= 41) {
            if (level == 41) {
                advance = "进阶化神";
            }
            Cultivation.add(player, CultivationValue.LIFETIME, level == 41 ? 292000 : 18250);
            correct(player, true);
        }
        boolean realm = level == 11 || level == 21 || level == 31 || level == 41;
        player.level().playSound(null, player.blockPosition(),
                BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, realm ? "levelup" : "littlelevelup")),
                SoundSource.NEUTRAL, 1, 1);
        if (Cultivation.get(player, CultivationValue.CULTIVATION_DAYS) >= 1) {
            Cultivation.add(player, CultivationValue.CULTIVATION_COOLDOWN, realm ? 100 : 50);
        }
        // 即使已出关也累计下次力量上涌的门槛；正常修炼的冷却门槛仍为100。
        Cultivation.addModifier(player, ConstitutionModifier.XIULIAN_COLD_SHANGXIAN_CORRECT, realm ? 50 : 5);
        LevelUpEffects.emit(player, !advance.isEmpty());
        String headline = advance.isEmpty() ? "境界提升" : advance;
        String rangeText = WHOLE.format(level - 1) + "→" + WHOLE.format(level);
        String skillText = "属性点获得：" + WHOLE.format(Cultivation.get(player, CultivationValue.SKILL_POINTS) - skillBefore);
        String lifetimeText = "寿元增加：" + WHOLE.format(Cultivation.get(player, CultivationValue.LIFETIME) - lifetimeBefore);
        // 第 9 行法术防御与第 10 行神识攻防已按阶段 4（Q22）修正方向与标签。
        String[][] labels = {{"血量上限", "血量恢复"}, {"灵力上限", "灵力恢复"}, {"精力上限", "精力恢复"},
                {"物理攻击", "物理防御"}, {"法术攻击", "法术防御"}, {"神识攻击", "神识防御"}};
        Cultivation.editTizhi(player, tizhi -> {
            ConstitutionState.LevelUpDisplay display = tizhi.levelUp()
                    .withLine(1, headline)
                    .withLine(2, rangeText)
                    .withLine(3, skillText)
                    .withLine(4, lifetimeText);
            for (int pair = 0; pair < 6; pair++) {
                String text = change(labels[pair][0], before[pair * 2], PlayerAttributes.baseValue(player, CORRECTIONS.get(pair * 2).stat()), false);
                String second = change(labels[pair][1], before[pair * 2 + 1], PlayerAttributes.baseValue(player, CORRECTIONS.get(pair * 2 + 1).stat()), false);
                display = display.withLine(pair + 5, second.isEmpty() ? text : text + " " + second);
            }
            tizhi.setLevelUp(display);
        });
        if (score(player, "zdzttick") == 0) {
            Delayed.run(20, () -> openScreen(player));
        }
    }

    private static String change(String label, double before, double after, boolean reversedIncrease) {
        if (before > after) {
            return "§f" + label + ":§4-" + WHOLE.format(before - after);
        }
        if (before == after) {
            return "";
        }
        return "§f" + label + ":§a+" + WHOLE.format(reversedIncrease ? before - after : after - before);
    }

    /** 把升级或境界对应的强类型修正加到成长、寿元、属性点、修为效率与道途上。 */
    private static void correct(ServerPlayer player, boolean realm) {
        for (Correction correction : CORRECTIONS) {
            double amount = Cultivation.modifier(player, correction.of(realm));
            if (amount != 0) {
                Cultivation.addGrowth(player, correction.stat(), amount);
            }
        }
        addIfSet(player, realm ? ConstitutionModifier.REALMUP_CORRECT_SHOUYUAN : ConstitutionModifier.LEVELUP_CORRECT_SHOUYUAN,
                CultivationValue.LIFETIME);
        double lifetimePercentage = Cultivation.modifier(player,
                realm ? ConstitutionModifier.REALMUP_CORRECT_SHOUYUAN_PERCENTAGE : ConstitutionModifier.LEVELUP_CORRECT_SHOUYUAN_PERCENTAGE);
        if (lifetimePercentage != 0) {
            Cultivation.set(player, CultivationValue.LIFETIME, Cultivation.get(player, CultivationValue.LIFETIME) * (lifetimePercentage + 1));
        }
        addIfSet(player, realm ? ConstitutionModifier.REALMUP_CORRECT_SKILLNUMBER : ConstitutionModifier.LEVELUP_CORRECT_SKILLNUMBER,
                CultivationValue.SKILL_POINTS);
        addIfSet(player, realm ? ConstitutionModifier.REALMUP_CORRECT_XIUWEIXISHOU : ConstitutionModifier.LEVELUP_CORRECT_XIUWEIXISHOU,
                CultivationValue.EXPERIENCE_RATE);
        addIfSet(player, realm ? ConstitutionModifier.REALMUP_CORRECT_DAOTU : ConstitutionModifier.LEVELUP_CORRECT_DAOTU,
                CultivationValue.EXPERIENCE_HINDER);
    }

    private static void addIfSet(ServerPlayer player, ConstitutionModifier modifier, CultivationValue value) {
        double amount = Cultivation.modifier(player, modifier);
        if (amount != 0) {
            Cultivation.add(player, value, amount);
        }
    }

    static int score(ServerPlayer player, String objectiveName) {
        Objective objective = player.getScoreboard().getObjective(objectiveName);
        return objective == null ? 0 : player.getScoreboard().getOrCreatePlayerScore(player, objective).get();
    }

    private static void openScreen(ServerPlayer player) {
        player.openMenu(new SeamlessMenuProvider((id, inventory, opener) -> new LevelUpMenu(id, inventory), Component.translatable("gui.yvanchuxiuzhen.level_up.title")));
    }
}
