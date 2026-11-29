package net.yvanchuxiuzhen.smoke;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import net.minecraft.client.KeyMapping;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.yvanchuxiuzhen.system.attribute.api.Contribution;
import net.yvanchuxiuzhen.system.attribute.api.Layer;
import net.yvanchuxiuzhen.system.attribute.api.PlayerAttributes;
import net.yvanchuxiuzhen.system.attribute.api.Stat;
import net.yvanchuxiuzhen.system.combat.api.Enchants;
import net.yvanchuxiuzhen.system.combat.api.StatusEffects;
import net.yvanchuxiuzhen.system.skill.SkillFlight;
import net.yvanchuxiuzhen.system.skill.SkillMovement;
import net.yvanchuxiuzhen.system.skill.api.SkillBook;
import net.yvanchuxiuzhen.system.skill.api.SkillKind;
import net.yvanchuxiuzhen.system.skill.api.Skills;
import net.yvanchuxiuzhen.system.skill.data.SkillData;
import net.yvanchuxiuzhen.system.skill.data.SkillMovementState;
import net.yvanchuxiuzhen.system.skill.data.SkillState;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionState;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;

/** 身法输入到服务端和本人位移的主路径，以及飞行扣费、严格资源门槛与禁空；不重复旧神通。 */
final class SkillMovementCheck extends SystemCheck {
    private static final String FLIGHT_DEATH_CONTRIBUTION = "smoke:skillmovement_flight_death";
    private ConstitutionState.MovementFlight oldMovement;
    private double oldLevelNumberCorrect;
    private SkillState original;
    private SkillMovementState originalMovement;
    private ItemStack chest;
    private GameType gameMode;
    private double power;
    private double rank;
    private double startZ;
    private boolean flying;
    private boolean mayFly;
    private boolean abilityFlying;
    private ActionCheck actions;

    SkillMovementCheck(List<String> report, String levelId) {
        super("身法轻功", report, levelId);
        actions = new ActionCheck("身法轻功", report, levelId) {
            {
                script(
                new Action(4, p -> {
                    original = Skills.state(p);
                    originalMovement = p.getData(SkillData.MOVEMENT);
                    chest = p.getItemBySlot(EquipmentSlot.CHEST).copy();
                    gameMode = p.gameMode.getGameModeForPlayer();
                    power = Cultivation.get(p, CultivationValue.POWER);
                    rank = Cultivation.get(p, CultivationValue.LEVEL_NUMBER);
                    flying = Skills.flying(p);
                    mayFly = p.getAbilities().mayfly;
                    abilityFlying = p.getAbilities().flying;
                    oldMovement = Cultivation.tizhi(p).movement();
                    oldLevelNumberCorrect = Cultivation.modifier(p, ConstitutionModifier.LEVEL_NUMBER_CORRECT);
                    p.setData(SkillData.MOVEMENT, SkillMovementState.EMPTY);
                    Arena.level(p);
                    p.connection.teleport(p.getX(), p.getY(), p.getZ(), 0, 0);
                    startZ = p.getZ();
                    Skills.setFlying(p, false);
                    Skills.setMovement(p, owned(p, SkillKind.MOVEMENT, "yvanchuxiuzhen:book_012 分形捉影 1 1 无 双击W。 30 60 20 60 1.5 0 0 0 1"));
                    tap("anjian_w");
                }),
                new Action(7, p -> tap("anjian_w")),
                new Action(8, p -> {
                    expectTrue("双击按键经网络使本人实际前移并累加身法冷却", p.getZ() > startZ + .3 && p.getData(SkillData.MOVEMENT).cooldownTicks() > 0 && p.hasEffect(MobEffects.MOVEMENT_SPEED));
                    ItemStack armor = new ItemStack(Items.IRON_CHESTPLATE);
                    armor.enchant(p.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchants.key("flyingskill")), 10);
                    p.setItemSlot(EquipmentSlot.CHEST, armor);
                    p.setData(SkillData.MOVEMENT, p.getData(SkillData.MOVEMENT).withCooldownTicks(5));
                    SkillMovement.tick(p);
                    expect("身法附魔十级让每刻冷却减少一点三", 3.7, p.getData(SkillData.MOVEMENT).cooldownTicks());
                    p.setItemSlot(EquipmentSlot.CHEST, ItemStack.EMPTY);
                    p.setGameMode(GameType.SURVIVAL);
                    Skills.setFlight(p, ItemStack.EMPTY);
                    Cultivation.set(p, CultivationValue.LEVEL_NUMBER, 31);
                    Cultivation.set(p, CultivationValue.POWER, 200);
                    Cultivation.setModifier(p, ConstitutionModifier.LEVEL_NUMBER_CORRECT, 0);
                    tap("fanjian");
                }),
                new Action(8, p -> {
                    expectTrue("F 按下只切换一次，元婴无书起飞并同步本人能力", Skills.flying(p) && Skills.flying(minecraft.player) && p.getAbilities().flying && minecraft.player.getAbilities().mayfly);
                    Skills.setFlight(p, owned(p, SkillKind.FLIGHT, "yvanchuxiuzhen:book_012 御风 1 1 无 飞行。 4 1.5 云雾"));
                    ItemStack armor = new ItemStack(Items.IRON_CHESTPLATE);
                    armor.enchant(p.registryAccess().registryOrThrow(Registries.ENCHANTMENT).getHolderOrThrow(Enchants.key("flying")), 1);
                    p.setItemSlot(EquipmentSlot.CHEST, armor);
                    Cultivation.set(p, CultivationValue.POWER, 100);
                    Cultivation.setMovement(p, m -> m.withFlyDrainTick(19).withSwoop(true, 2, 1.2));
                    SkillFlight.tick(p);
                    expect("每秒按附魔、掠空与档位扣费，喷射先清零不另扣", 84.4, Cultivation.get(p, CultivationValue.POWER));
                    expectTrue("掠空叠加档位和一次喷射速度", Math.abs(p.getDeltaMovement().length() - 3.2) < .001 && Cultivation.tizhi(p).movement().superJet() == 0);
                    Cultivation.set(p, CultivationValue.POWER, 4);
                    SkillFlight.tick(p);
                    expectTrue("灵力等于基础消耗时停止飞行", !Skills.flying(p) && !p.getAbilities().mayfly && !p.getAbilities().flying);
                    Cultivation.set(p, CultivationValue.POWER, 200);
                    Skills.toggleFlight(p);
                    Cultivation.setMovement(p, m -> m.withSwoop(true, 2, m.superJet()));
                    StatusEffects.add(p, StatusEffects.NO_FLY, 40, 0);
                }),
                new Action(8, p -> expectTrue("禁空每刻关闭轻功并清空掠空速度且同步本人", !Skills.flying(p) && !Skills.flying(minecraft.player) && !p.getAbilities().mayfly
                        && !Cultivation.tizhi(p).movement().swoopActive() && Cultivation.tizhi(p).movement().swoopSpeed() == 0)),
                new Action(1, p -> {
                    StatusEffects.remove(p, StatusEffects.NO_FLY);
                    Skills.setFlight(p, owned(p, SkillKind.FLIGHT, "yvanchuxiuzhen:book_012 御风 1 1 无 飞行。 4 1.5 云雾"));
                    PlayerAttributes.setContribution(p, FLIGHT_DEATH_CONTRIBUTION,
                            new Contribution(Layer.BASE, Map.of(Stat.POWER_MAX, 500.0)));
                    Cultivation.set(p, CultivationValue.POWER, 200);
                    Cultivation.set(p, CultivationValue.LEVEL_NUMBER, 31);
                    p.setGameMode(GameType.SURVIVAL);
                    Skills.toggleFlight(p);
                    expectTrue("死亡前技能飞行附件和原生飞行能力均开启", Skills.flying(p) && p.getAbilities().mayfly && p.getAbilities().flying);
                    p.kill();
                })
                );
            }

            @Override
            protected void cleanup(ServerPlayer player) {
            }
        };
    }

    @Override
    protected boolean step(int step, int local) {
        return switch (step) {
            case 0 -> actions.tick(local);
            case 1 -> respawned(local);
            case 2 -> {
                if (!inWorld(local)) yield false;
                onServer(p -> {
                    expectTrue("死亡重生后服务端保留技能飞行附件", Skills.flying(p));
                    expectTrue("死亡重生后客户端收到技能飞行附件", Skills.flying(minecraft.player));
                    expectTrue("重生恢复灵力高于飞行耗费，未触发耗尽关闭", Cultivation.get(p, CultivationValue.POWER) > 4);
                    expectTrue("死亡重生后原生飞行能力按来源保持关闭", !p.getAbilities().mayfly && !p.getAbilities().flying
                            && !minecraft.player.getAbilities().mayfly && !minecraft.player.getAbilities().flying);
                });
                yield true;
            }
            default -> {
                onServer(this::cleanup);
                finish();
                yield true;
            }
        };
    }

    private ItemStack owned(ServerPlayer player, SkillKind kind, String arguments) {
        ItemStack stack = Skills.createBook(kind, List.of(arguments.split(" ")));
        SkillBook book = Skills.book(stack).orElseThrow();
        stack.set(SkillData.SKILL.get(), book.withOwner(player.getUUID(), player.getName().getString()));
        return stack;
    }

    private void tap(String name) {
        minecraft.execute(() -> {
            KeyMapping key = Arrays.stream(minecraft.options.keyMappings).filter(k -> k.getName().equals("key.yvanchuxiuzhen." + name)).findFirst().orElseThrow();
            key.setDown(false);
            key.setDown(true);
            key.setDown(true);
            key.setDown(false);
        });
    }

    protected void cleanup(ServerPlayer player) {
        PlayerAttributes.clearContribution(player, FLIGHT_DEATH_CONTRIBUTION);
        StatusEffects.remove(player, StatusEffects.NO_FLY);
        player.removeEffect(MobEffects.MOVEMENT_SPEED);
        player.setData(SkillData.STATE, original);
        Skills.setFlying(player, flying);
        Cultivation.editTizhi(player, tizhi -> {
            tizhi.setMovement(tizhi.movement()
                    .withFlyDrainTick(oldMovement.flyDrainTick())
                    .withSwoop(oldMovement.swoopActive(), oldMovement.swoopSpeed(), oldMovement.superJet()));
            tizhi.setModifier(ConstitutionModifier.LEVEL_NUMBER_CORRECT, oldLevelNumberCorrect);
        });
        Cultivation.set(player, CultivationValue.POWER, power);
        Cultivation.set(player, CultivationValue.LEVEL_NUMBER, rank);
        player.setData(SkillData.MOVEMENT, originalMovement);
        player.setItemSlot(EquipmentSlot.CHEST, chest);
        player.setGameMode(gameMode);
        player.getAbilities().mayfly = mayFly;
        player.getAbilities().flying = abilityFlying;
        player.onUpdateAbilities();
    }
}
