package net.yvanchuxiuzhen.system.creature.item;

import java.text.DecimalFormat;
import java.util.List;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.content.ContentItem;
import net.yvanchuxiuzhen.system.attribute.api.EntityStats;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.creature.SpiritBeastBagRuntime;
import net.yvanchuxiuzhen.system.creature.api.SpiritBeastBagData;

/** 来源灵兽袋普通右键释放妖兽；收纳由带袋潜行交互完成。 */
public final class SpiritBeastBagItem extends ContentItem {
    public SpiritBeastBagItem(Properties properties, List<Component> tooltip) {
        super(properties, tooltip);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> result = super.use(level, player, hand);
        ItemStack bag = result.getObject();
        String path = BuiltInRegistries.ITEM.getKey(bag.getItem()).getPath();
        if (path.equals("lingshoudai_00")) {
            if (!level.isClientSide()) player.displayClientMessage(Component.translatable("message." + ModId.VALUE + ".spirit_beast_bag.dye_first"), false);
        } else if (level instanceof ServerLevel serverLevel) {
            SpiritBeastBagRuntime.release(serverLevel, player, bag);
        }
        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
        super.appendHoverText(stack, context, lines, flag);
        if (!SpiritBeastBagRuntime.isBag(stack)) return;
        SpiritBeastBagData data = SpiritBeastBagRuntime.read(stack);
        EntityStats stats = data.stats();
        lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.usage").withStyle(ChatFormatting.WHITE));
        if (data.released()) {
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.return").withStyle(ChatFormatting.YELLOW));
        }
        if (!data.creatureName().isEmpty()) {
            lines.add(Component.literal(data.creatureName()).withStyle(ChatFormatting.GOLD));
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.progress",
                    stats.realmName(), number(stats.experience()), number(stats.experienceMax()))
                    .withStyle(ChatFormatting.AQUA));
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.health",
                    number(data.health()), number(stats.stat(Stat.HEALTH_MAX)), number(stats.stat(Stat.HEALTH_REC)))
                    .withStyle(ChatFormatting.WHITE));
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.physical",
                    number(stats.stat(Stat.ATTACK)), number(stats.stat(Stat.ATTACK_DEF))).withStyle(ChatFormatting.WHITE));
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.magic",
                    number(stats.stat(Stat.MANA_ATT)), number(stats.stat(Stat.MANA_DEF))).withStyle(ChatFormatting.WHITE));
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.spirit",
                    number(stats.stat(Stat.SOUL_ATT)), number(stats.stat(Stat.SOUL_DEF))).withStyle(ChatFormatting.WHITE));
            lines.add(Component.translatable("tooltip." + ModId.VALUE + ".spirit_beast_bag.speed",
                    stats.stat(Stat.MOVE_SPEED)).withStyle(ChatFormatting.WHITE));
        }
    }

    private static String number(double value) {
        return new DecimalFormat("0").format(value);
    }
}
