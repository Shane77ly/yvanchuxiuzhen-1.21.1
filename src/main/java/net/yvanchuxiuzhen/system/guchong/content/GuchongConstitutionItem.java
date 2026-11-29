package net.yvanchuxiuzhen.system.guchong.content;

import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.yvanchuxiuzhen.platform.content.ContentItem;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;

/** 酒蛊入体后一次性解锁千杯不倒，体质字段由修炼系统写入并同步。 */
public final class GuchongConstitutionItem extends ContentItem {
    public GuchongConstitutionItem(Properties properties, List<Component> tooltip) {
        super(properties, tooltip);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> result = super.use(level, player, hand);
        if (player instanceof ServerPlayer serverPlayer) {
            if (Cultivation.hasConstitution(serverPlayer, 13)) {
                serverPlayer.displayClientMessage(Component.translatable("message.yvanchuxiuzhen.guchong_constitution_known"), false);
            } else {
                Cultivation.editTizhi(serverPlayer, data -> {
                    data.setConstitutionOpened(13, true);
                    data.addModifier(ConstitutionModifier.ALCOHOL_PATIENCE, 100);
                    data.addModifier(ConstitutionModifier.ALCOHOL_DIGESTION_PERCENTAGE, -1);
                    data.setDantian(data.dantian().withConstitutionCount(data.dantian().constitutionCount() + 1));
                });
                serverPlayer.displayClientMessage(Component.translatable("message.yvanchuxiuzhen.guchong_constitution_gained"), false);
                // 1.18.2原生使用包装会恢复创造数量；1.21.1改由物品保留该行为。
                if (!serverPlayer.gameMode.isCreative()) {
                    result.getObject().shrink(1);
                }
            }
        }
        return result;
    }
}
