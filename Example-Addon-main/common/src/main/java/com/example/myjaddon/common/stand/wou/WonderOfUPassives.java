package com.example.myjaddon.common.stand.wou;

import com.example.myjaddon.ExampleAddon;
import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.EntityEvent;
import net.arna.jcraft.api.stand.StandEntity;
import net.arna.jcraft.common.util.JUtils;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * Flow miss chance and Soft &amp; Wet: Go Beyond damage multiplier.
 */
public final class WonderOfUPassives {
    private WonderOfUPassives() {
    }

    /**
     * Registers living-hurt hooks for Wonder of U passives.
     */
    public static void register() {
        EntityEvent.LIVING_HURT.register(WonderOfUPassives::onHurt);
        ExampleAddon.LOGGER.info("Registered Wonder of U passives");
    }

    private static EventResult onHurt(LivingEntity entity, DamageSource source, float amount) {
        if (entity.level().isClientSide() || amount <= 0f) {
            return EventResult.pass();
        }
        if (isWonderOfUSide(entity) && shouldFlowMiss(source)) {
            ExampleAddon.LOGGER.info("Flow made an attack miss Wonder of U");
            return EventResult.interruptFalse();
        }
        if (isWonderOfUSide(entity) && isGoBeyondUltimate(source)) {
            entity.hurt(source, amount * (WonderOfUBalance.GO_BEYOND_MULTIPLIER - 1.0f));
            ExampleAddon.LOGGER.info("Go Beyond dealt 5x damage to Wonder of U");
        }
        return EventResult.pass();
    }

    private static boolean isWonderOfUSide(LivingEntity entity) {
        if (entity instanceof WonderOfUEntity) {
            return true;
        }
        if (entity instanceof Player player) {
            StandEntity<?, ?> stand = JUtils.getStand(player);
            return stand instanceof WonderOfUEntity;
        }
        return false;
    }

    private static boolean shouldFlowMiss(DamageSource source) {
        Entity attacker = source.getEntity();
        if (!(attacker instanceof LivingEntity living) || living instanceof Player && isWonderOfUSide(living)) {
            return false;
        }
        LivingEntity sourceLiving = livingAttacker(attacker);
        if (sourceLiving == null || WonderOfUCalamity.level(sourceLiving) < WonderOfUBalance.ULTIMATE_EXECUTE_LEVEL) {
            return false;
        }
        // Area freezes and similar environmental sources are excluded by requiring a living attacker.
        return sourceLiving.getRandom().nextFloat() < WonderOfUBalance.FLOW_MISS_CHANCE;
    }

    private static boolean isGoBeyondUltimate(DamageSource source) {
        Entity attacker = source.getEntity();
        if (attacker instanceof StandEntity<?, ?> stand) {
            String id = stand.getStandType().getId().toString();
            return id.contains("go_beyond") || id.contains("soft_and_wet_go_beyond");
        }
        if (attacker instanceof LivingEntity living) {
            StandEntity<?, ?> stand = JUtils.getStand(living);
            if (stand != null) {
                String id = stand.getStandType().getId().toString();
                return id.contains("go_beyond") || id.contains("soft_and_wet_go_beyond");
            }
        }
        return false;
    }

    private static LivingEntity livingAttacker(Entity attacker) {
        if (attacker instanceof StandEntity<?, ?> stand) {
            LivingEntity user = stand.getUser();
            return user != null ? user : stand;
        }
        if (attacker instanceof LivingEntity living) {
            return living;
        }
        return null;
    }
}

