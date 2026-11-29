package net.yvanchuxiuzhen.system.skill;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import net.yvanchuxiuzhen.platform.ModId;
import net.yvanchuxiuzhen.system.combat.api.Enchants;
import net.yvanchuxiuzhen.system.combat.api.StatusEffects;
import net.yvanchuxiuzhen.system.particle.api.Particles;
import net.yvanchuxiuzhen.system.skill.api.FlightEnchantmentEvent;
import net.yvanchuxiuzhen.system.skill.api.SkillBook;
import net.yvanchuxiuzhen.system.skill.api.Skills;
import net.yvanchuxiuzhen.system.xiulian.api.ConstitutionModifier;
import net.yvanchuxiuzhen.system.xiulian.api.Cultivation;
import net.yvanchuxiuzhen.system.xiulian.api.CultivationValue;

/** 轻功的开关、掠空、每秒耗灵力与禁空；玩法状态由服务端写入，原生能力和速度通知本人。 */
public final class SkillFlight {
    private SkillFlight() {
    }

    public static void toggle(ServerPlayer player) {
        SkillBook book = Skills.book(Skills.flight(player)).orElse(null);
        boolean advanced = Cultivation.get(player, CultivationValue.LEVEL_NUMBER)
                + Cultivation.modifier(player, ConstitutionModifier.LEVEL_NUMBER_CORRECT) >= 31;
        if (!player.isCreative() && (book == null || book.name().isEmpty()) && !advanced) {
            message(player, "message.yvanchuxiuzhen.skill.flight.not_equipped");
        } else if (!player.isCreative() && (book == null || !book.ownedBy(player.getUUID())) && !advanced) {
            message(player, book == null || book.owner().isEmpty() ? "message.yvanchuxiuzhen.skill.flight.not_learned"
                    : "message.yvanchuxiuzhen.skill.flight.other_owner");
        } else if (!player.isCreative() && player.level().dimension().location().equals(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, "fabao_009weidu"))) {
            message(player, "message.yvanchuxiuzhen.skill.flight.forbidden_dimension");
        } else {
            boolean starting = !Skills.flying(player);
            if (starting) {
                sound(player, "flybegin", 1.2f);
                beginVisuals(player, book);
                SkillMovement.move(player, new Vec3(0, .5, 0));
                abilities(player, true);
            } else if (!player.isCreative()) {
                abilities(player, false);
            }
            Skills.setFlying(player, starting);
            resetGliding(player);
        }
    }

    private static void message(ServerPlayer player, String key) {
        player.displayClientMessage(Component.translatable(key).withStyle(ChatFormatting.DARK_RED), false);
    }

    private static void abilities(ServerPlayer player, boolean flying) {
        player.getAbilities().mayfly = flying;
        player.getAbilities().flying = flying;
        player.onUpdateAbilities();
    }

    private static void resetGliding(ServerPlayer player) {
        Cultivation.setMovement(player, m -> m.withSwoop(false, 0, 0));
    }

    static void accelerate(ServerPlayer player) {
        var movement = Cultivation.tizhi(player).movement();
        if (!movement.swoopActive()) {
            sound(player, "flyspeeedbegin", 1.3f);
            int jet = Enchants.armorSum(player, Enchants.key("jet"));
            Cultivation.setMovement(player, m -> m.withSwoop(true, m.swoopSpeed(), jet != 0 ? 1 + jet * .2 : m.superJet()));
            if (jet != 0) {
                player.serverLevel().sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY(), player.getZ(), 30, 0, 0, 0, 1);
                player.serverLevel().sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY(), player.getZ(), 30, 1, 0, 1, 0);
            }
        } else if (movement.swoopSpeed() < 4) {
            Cultivation.setMovement(player, m -> m.withSwoop(m.swoopActive(), m.swoopSpeed() + 1, m.superJet()));
        }
    }

    static void decelerate(ServerPlayer player) {
        var movement = Cultivation.tizhi(player).movement();
        double speed = movement.swoopSpeed();
        if (speed > 0) {
            Cultivation.setMovement(player, m -> m.withSwoop(m.swoopActive(), Math.max(0, speed - 1), m.superJet()));
        } else if (movement.swoopActive()) {
            Cultivation.setMovement(player, m -> m.withSwoop(false, m.swoopSpeed(), m.superJet()));
            abilities(player, true);
        }
    }

    public static void tick(ServerPlayer player) {
        SkillBook book = Skills.book(Skills.flight(player)).orElse(null);
        boolean own = book != null && book.ownedBy(player.getUUID());
        if (Skills.flying(player)) {
            if (!player.isCreative()) {
                double cost = own ? book.flight().consumption() : 12;
                if (StatusEffects.has(player, "skillwind_04")) cost = Math.max(1, cost - StatusEffects.amplifier(player, "skillwind_04") - 1);
                if (Cultivation.get(player, CultivationValue.POWER) > cost) {
                    player.fallDistance = 0;
                    var movement = Cultivation.tizhi(player).movement();
                    double ticks = movement.flyDrainTick() + 1;
                    Cultivation.setMovement(player, m -> m.withFlyDrainTick(ticks >= 20 ? 0 : ticks));
                    if (ticks >= 20) {
                        FlightEnchantmentEvent ornaments = NeoForge.EVENT_BUS.post(new FlightEnchantmentEvent(player));
                        int levels = Enchants.armorSum(player, Enchants.key("flying")) + ornaments.levels();
                        double discount = 1 - levels * .05;
                        if (discount > 0) cost *= discount;
                        if (movement.swoopActive()) cost *= 2;
                        double speed = movement.swoopSpeed();
                        if (speed > 0) cost += speed * speed * 2;
                        Cultivation.add(player, CultivationValue.POWER, -cost);
                    }
                    flightVisuals(player, book);
                } else {
                    Skills.setFlying(player, false);
                    abilities(player, false);
                    Cultivation.setMovement(player, m -> m.withSwoop(false, m.swoopSpeed(), m.superJet()));
                }
            }
            var movement = Cultivation.tizhi(player).movement();
            if (movement.swoopActive()) {
                double speed = own ? book.flight().speed() : player.isCreative() ? 2 : 1;
                double throttle = movement.swoopSpeed();
                double jet = movement.superJet();
                double extra = 0;
                if (throttle > 0 || jet > 0) {
                    extra = throttle / 4;
                    if (jet > 0) {
                        extra += jet;
                        Cultivation.setMovement(player, m -> m.withSwoop(m.swoopActive(), m.swoopSpeed(), 0));
                        // 来源先清零再读取扣费值，因此喷射的额外灵力扣费为零。
                    }
                }
                SkillMovement.move(player, player.getLookAngle().scale(speed + extra));
            }
        }
        if (StatusEffects.consumeEntityFlightBlock(player)) {
            Skills.setFlying(player, false);
            if (!player.isCreative()) abilities(player, false);
            Cultivation.setMovement(player, m -> m.withAirStep(false));
        }
    }

    /** 禁空的每刻过程保留来源的互斥顺序：鞘翅下坠、关闭轻功、恢复重力。 */
    public static void forbid(LivingEntity entity) {
        if (entity instanceof ServerPlayer player) {
            if (!player.isCreative()) {
                if (player.isFallFlying()) {
                    SkillMovement.move(player, new Vec3(0, -1, 0));
                } else if (Skills.flying(player)) {
                    abilities(player, false);
                    resetGliding(player);
                    Skills.setFlying(player, false);
                } else if (player.isNoGravity()) {
                    player.setNoGravity(false);
                }
            }
        } else if (entity instanceof Mob && entity.isNoGravity()) {
            entity.setNoGravity(false);
        }
    }

    private static void sound(ServerPlayer player, String id, float volume) {
        player.serverLevel().playSound(null, player.blockPosition(), BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.fromNamespaceAndPath(ModId.VALUE, id)), SoundSource.NEUTRAL, volume, 1);
    }

    /** 来源的 addParticle 圆环只在本人的客户端可见，逐个发送给本人，保留原式把角度数值直接用作弧度。 */
    static void cloudRing(ServerPlayer player, int count, int step, double radius, double y, double velocity) {
        for (int i = 1; i <= count; i++) {
            double x = Math.cos(i * step) * radius;
            double z = Math.sin(i * step) * radius;
            player.serverLevel().sendParticles(player, ParticleTypes.CLOUD, false, player.getX() + x, player.getY() + y, player.getZ() + z, 0,
                    x * velocity, 0, z * velocity, 1);
        }
    }

    private static void beginVisuals(ServerPlayer player, SkillBook book) {
        String effect = book == null ? "" : book.flight().effect();
        if (effect.equals("云雾") || effect.equals("两行云雾") || effect.equals("拔空术")) {
            cloudRing(player, 72, 5, 1, 1, .2);
        } else if (effect.equals("血雾")) {
            player.serverLevel().sendParticles(Particles.type("flyskill_06"), player.getX(), player.getY(), player.getZ(), 30, 0, 0, 0, 2);
        } else if (effect.equals("火花")) {
            player.serverLevel().sendParticles(ParticleTypes.FLAME, player.getX(), player.getY(), player.getZ(), 20, 0, 0, 0, .5);
        }
    }

    private static void flightVisuals(ServerPlayer player, SkillBook book) {
        String effect = book == null ? "" : book.flight().effect();
        switch (effect) {
            case "云雾" -> player.serverLevel().sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY() - .2, player.getZ(), 10, .4, .2, .4, .05);
            case "黄色祥云", "蓝色祥云", "红色祥云" -> {
                String id = switch (effect) {
                    case "黄色祥云" -> "flyskill_02";
                    case "蓝色祥云" -> "flyskill_03";
                    default -> "flyskill_04";
                };
                player.serverLevel().sendParticles(Particles.type(id), player.getX(), player.getY() - .2, player.getZ(), 2, .5, .2, .5, 0);
            }
            case "血光" -> player.serverLevel().sendParticles(Particles.type("flyskill_05"), player.getX(), player.getY(), player.getZ(), 1, 0, 0, 0, 0);
            case "血雾" -> player.serverLevel().sendParticles(Particles.type("flyskill_06"), player.getX(), player.getY() + 1, player.getZ(), 10, 1, 1, 1, 0);
            case "疾风" -> player.serverLevel().sendParticles(Particles.type("wind_03"), player.getX(), player.getY() + 1, player.getZ(), 2, 2, 2, 2, 0);
            case "两行云雾" -> {
                for (int offset : new int[]{90, -90}) {
                    player.serverLevel().sendParticles(ParticleTypes.CLOUD, player.getX() + Math.cos(player.getYRot() + offset), player.getY() + 1,
                            player.getZ() + Math.sin(player.getYRot() + offset), 1, 0, 0, 0, 0);
                }
            }
            case "黑雾", "大黑雾" -> {
                player.serverLevel().sendParticles(ParticleTypes.LARGE_SMOKE, player.getX(), player.getY() - .2, player.getZ(), effect.equals("黑雾") ? 5 : 2, .5, .2, .5, 0);
                if (effect.equals("大黑雾")) player.serverLevel().sendParticles(ParticleTypes.LARGE_SMOKE, player.getX(), player.getY() - .5, player.getZ(), 20, 3, .5, 3, 0);
            }
            case "火花" -> player.serverLevel().sendParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 1, player.getZ(), 5, 1, 1, 1, 0);
            default -> { }
        }
    }
}
