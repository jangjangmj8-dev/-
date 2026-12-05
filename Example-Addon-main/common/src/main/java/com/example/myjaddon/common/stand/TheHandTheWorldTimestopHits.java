package com.example.myjaddon.common.stand;

import com.example.myjaddon.ExampleAddon;
import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.EntityEvent;
import net.arna.jcraft.api.stand.StandEntity;
import net.arna.jcraft.common.util.JUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;

import java.util.UUID;

/**
 * Marks mobs hit during The Hand: The World timestop so they vanish when time resumes.
 */
public final class TheHandTheWorldTimestopHits {
    private TheHandTheWorldTimestopHits() {
    }

    /**
     * Registers the living-hurt listener used to track timestop victims.
     */
    public static void register() {
        EntityEvent.LIVING_HURT.register(TheHandTheWorldTimestopHits::onHurt);
        ExampleAddon.LOGGER.info("Registered timestop hit tracker for The Hand: The World");
    }

    /**
     * Erases every tracked mob for this stand, then clears the list.
     *
     * @param stand stand whose timestop just ended
     */
    public static void eraseMarkedMobs(TheHandTheWorldEntity stand) {
        if (!(stand.level() instanceof ServerLevel world)) {
            stand.clearTimestopVictims();
            return;
        }
        int erased = 0;
        for (UUID id : stand.drainTimestopVictims()) {
            Entity entity = world.getEntity(id);
            if (!(entity instanceof Mob mob) || !mob.isAlive()) {
                continue;
            }
            mob.discard();
            erased++;
        }
        ExampleAddon.LOGGER.info(
                "The Hand: The World erased {} mob(s) hit during timestop",
                erased);
    }

    private static EventResult onHurt(LivingEntity entity, DamageSource source, float amount) {
        if (amount <= 0f || !(entity instanceof Mob) || entity instanceof Player) {
            return EventResult.pass();
        }
        if (entity.level().isClientSide()) {
            return EventResult.pass();
        }
        TheHandTheWorldEntity stand = findActiveTimestopStand(source);
        if (stand == null) {
            return EventResult.pass();
        }
        stand.markTimestopVictim(entity.getUUID());
        return EventResult.pass();
    }

    private static TheHandTheWorldEntity findActiveTimestopStand(DamageSource source) {
        Entity attacker = source.getEntity();
        if (attacker instanceof TheHandTheWorldEntity stand && stand.isTimestopActive()) {
            return stand;
        }
        if (!(attacker instanceof LivingEntity living)) {
            return null;
        }
        StandEntity<?, ?> stand = JUtils.getStand(living);
        if (stand instanceof TheHandTheWorldEntity thtw && thtw.isTimestopActive()) {
            return thtw;
        }
        return null;
    }
}
