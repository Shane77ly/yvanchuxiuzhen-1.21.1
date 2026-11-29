package net.yvanchuxiuzhen.system.skill;

import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.event.entity.player.PlayerContainerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.platform.content.ContentTables;
import net.yvanchuxiuzhen.platform.content.ItemSwingEvent;
import net.yvanchuxiuzhen.system.combat.api.HitEvent;
import net.yvanchuxiuzhen.system.combat.api.TechniqueMeteorEvent;
import net.yvanchuxiuzhen.system.gongfa.api.TechniqueStudiedEvent;
import net.yvanchuxiuzhen.system.skill.api.ProjectionRedirectEvent;
import net.yvanchuxiuzhen.system.skill.api.SkillKind;
import net.yvanchuxiuzhen.system.skill.data.SkillData;
import net.yvanchuxiuzhen.system.skill.content.SkillMenus;
import net.yvanchuxiuzhen.system.skill.content.SkillLoadoutMenu;
import net.yvanchuxiuzhen.system.skill.effect.SkillEffects;
import net.yvanchuxiuzhen.system.skill.entity.Corpse;
import net.yvanchuxiuzhen.system.skill.entity.Corpses;
import net.yvanchuxiuzhen.system.skill.entity.SkillEntities;
import net.yvanchuxiuzhen.system.skill.entity.Yuanying;
import net.yvanchuxiuzhen.system.skill.projectile.ElementProjectiles;
import net.yvanchuxiuzhen.system.skill.projectile.SkillArrows;
import net.yvanchuxiuzhen.system.skill.network.SkillActionPayload;
import net.yvanchuxiuzhen.system.skill.network.SkillButtonPayload;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationSecondEvent;

/**
 * 技能系统的启动装配，只在 Mod 构造时调用一次：内容表、技能书组件与玩家附件、技能按键与生成命令的服务端处理、
 * 右键施放、挥动武器触发武器技、每刻推进冷却与出窍粒子、每二十刻出窍耗神，以及研习指定功法后附赠技能。
 */
public final class SkillSetup {
    private static final ContentTables CONTENT = new ContentTables("skill");

    private SkillSetup() {
    }

    /** 本系统内容表登记的实体类型（弹体与实体技能）。 */
    public static <T extends Entity> Supplier<EntityType<T>> entityType(String id) {
        return CONTENT.entityType(id);
    }

    public static void register(IEventBus modBus) {
        SkillLibrary.register();
        CONTENT.itemFactory("skill:arrow", (properties, tooltip) -> new SkillArrowItem(properties, tooltip, UseAnim.SPEAR));
        CONTENT.itemFactory("skill:light_arrow", (properties, tooltip) -> new SkillArrowItem(properties, tooltip, UseAnim.NONE));
        CONTENT.itemFactory("skill:projectile", SkillProjectileItem::new);
        CONTENT.itemFactory("skill:dan_fire", DanFireItem::new);
        SkillEffects.register(CONTENT);
        ElementProjectiles.register(CONTENT);
        SkillArrows.register(CONTENT);
        SkillEntities.register(CONTENT);
        CONTENT.register(modBus);
        SkillData.register(modBus);
        SkillMenus.register(modBus);
        modBus.addListener(SkillSetup::registerPayloads);
        SkillCommands.register();
        SkillDelays.register();
        SkillBiomeEffects.register();
        NeoForge.EVENT_BUS.addListener(SkillSetup::onRightClickItem);
        NeoForge.EVENT_BUS.addListener(SkillSetup::onPlayerTick);
        NeoForge.EVENT_BUS.addListener((LivingDeathEvent event) -> {
            if (event.getEntity() instanceof ServerPlayer player && event.getSource().getEntity() != null) Yuanying.playerDied(player);
        });
        NeoForge.EVENT_BUS.addListener(SkillSetup::onCrafted);
        NeoForge.EVENT_BUS.addListener(SkillSetup::onMenuOpened);
        NeoForge.EVENT_BUS.addListener((PlayerEvent.PlayerLoggedOutEvent event) -> {
            if (event.getEntity() instanceof ServerPlayer player && player.containerMenu instanceof SkillLoadoutMenu menu) {
                menu.saveToPlayer(player);
            }
        });
        NeoForge.EVENT_BUS.addListener((ItemSwingEvent event) -> WeaponArts.onSwing(event));
        NeoForge.EVENT_BUS.addListener((HitEvent event) -> LingwenHit.onHit(event));
        NeoForge.EVENT_BUS.addListener((HitEvent event) -> Corpses.onHit(event));
        NeoForge.EVENT_BUS.addListener((TechniqueMeteorEvent event) -> TechniqueMeteor.spawn(event));
        NeoForge.EVENT_BUS.addListener((TechniqueStudiedEvent event) -> grantBonus(event.player(), event.technique()));
        NeoForge.EVENT_BUS.addListener((CultivationSecondEvent event) -> Yuanying.tick(event.player()));
        NeoForge.EVENT_BUS.addListener((ProjectionRedirectEvent event) -> {
            if (event.mob() instanceof Corpse corpse && event.targetPlayerId().equals(corpse.attackerUuid())) {
                corpse.setTempAttackerUuid(event.projectionId());
                corpse.setAttackerUuid(event.projectionId());
            }
        });
    }

    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        event.registrar("1")
                .playToServer(SkillActionPayload.TYPE, SkillActionPayload.STREAM_CODEC, SkillActionPayload::handle)
                .playToServer(SkillButtonPayload.TYPE, SkillButtonPayload.STREAM_CODEC, SkillButtonPayload::handle);
    }

    private static void onRightClickItem(PlayerInteractEvent.RightClickItem event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getHand() == player.getUsedItemHand()) {
            SkillCasting.onRightClick(player);
        }
    }

    private static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            SkillCasting.tick(player);
            SkillMovement.tick(player);
            SkillGuard.tick(player);
            WeaponArts.tick(player);
            SkillFlight.tick(player);
            Yuanying.playerTick(player);
        }
    }

    private static void onMenuOpened(PlayerContainerEvent.Open event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getContainer() instanceof SkillLoadoutMenu) {
            SkillDelays.after(2, () -> {
                if (player.containerMenu instanceof SkillLoadoutMenu menu) menu.initialize(player);
            });
        }
    }

    /** 来源 Skillarrow08fudu 只比较合成格第二槽的物品文本并发送消息，不写入毒性数据。 */
    private static void onCrafted(PlayerEvent.ItemCraftedEvent event) {
        if (event.getEntity() instanceof ServerPlayer player
                && BuiltInRegistries.ITEM.getKey(event.getCrafting().getItem()).toString().equals(ModId.VALUE + ":skill_arrow_08")) {
            ItemStack material = event.getInventory().getItem(1);
            // 1.18.2 的 Item.toString 只有路径；保留来源截去前两个字符的次序与两位数量时的空格。
            String text = material.getCount() + " " + BuiltInRegistries.ITEM.getKey(material.getItem()).getPath();
            if ((ModId.VALUE + ":" + text.substring(2)).equals(ModId.VALUE + ":cailiao_141")) {
                player.displayClientMessage(Component.literal("111"), false);
            }
        }
    }

    /** 研习“行尸御火”“真言吒雷诀”后，来源以权限 4 执行 {@code /jineng} 命令，书掉落在玩家位置。 */
    private static void grantBonus(ServerPlayer player, String technique) {
        SkillLibrary.bonusArguments(technique).ifPresent(arguments -> {
            ItemStack book = SkillLibrary.fromArguments(SkillKind.SPELL, Arrays.asList(arguments.split("\\s+")));
            SkillCommands.drop((ServerLevel) player.level(), player.position(), book);
        });
    }
}
