package net.yvanchuxiuzhen.system.combat.api;

import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import net.minecraft.server.level.ServerPlayer;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionState;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.KillElement;

/** 五行击杀数量与属性技能熟练度的管理入口，沿用伤害结算写入的同一体质载体。 */
public final class ElementStatistics {
    private ElementStatistics() {
    }

    /** 来源 YvanchuGo3 的十个统计分支；只修改指定统计，不触发伤害、击杀或成长奖励。 */
    public static boolean command(ServerPlayer player, String action, String subject, String operation, String value, String feedback) {
        if (!action.equals("experienceup")) return false;
        KillElement element = switch (subject) {
            case "killentitygold", "killentitypointsgold" -> KillElement.GOLD;
            case "killentitywater", "killentitypointswater" -> KillElement.WATER;
            case "killentitytree", "killentitypointstree" -> KillElement.TREE;
            case "killentityfire", "killentitypointsfire" -> KillElement.FIRE;
            case "killentitysoil", "killentitypointssoil" -> KillElement.SOIL;
            default -> null;
        };
        if (element == null) return false;
        boolean points = subject.startsWith("killentitypoints");
        String title = "message.yvanchuxiuzhen.combat.element_statistics." + subject;
        boolean set = operation.equals("set");
        double amount = number(value);
        ConstitutionState.ElementKillCount current = Cultivation.killStats(player, element);
        double nextKills = points ? current.kills() : (set ? amount : current.kills() + amount);
        double nextPoints = points ? (set ? amount : current.points() + amount) : current.points();
        Cultivation.setKillStats(player, element, nextKills, nextPoints);
        if (feedback.equals("true")) {
            player.displayClientMessage(Component.translatable(
                    "message.yvanchuxiuzhen.combat.element_statistics." + (set ? "set" : "adjust"),
                    Component.translatable(title), value).withStyle(ChatFormatting.GOLD), false);
        }
        return true;
    }

    /** 来源数值转换保留负数、小数和科学记数法，格式错误或空参数取 0。 */
    private static double number(String text) {
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException exception) {
            return 0;
        }
    }
}
