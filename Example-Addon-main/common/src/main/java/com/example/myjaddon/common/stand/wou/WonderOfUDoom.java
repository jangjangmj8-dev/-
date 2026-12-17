package com.example.myjaddon.common.stand.wou;

import com.example.myjaddon.ExampleAddon;
import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.InteractionEvent;
import dev.architectury.event.events.common.TickEvent;
import net.arna.jcraft.JCraft;
import net.arna.jcraft.common.util.JUtils;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/**
 * Locks a living entity during Wonder of U's level-10 execution.
 */
public final class WonderOfUDoom {
    private WonderOfUDoom() {
    }

    /**
     * Registers doom tick and interaction locks.
     */
    public static void register() {
        TickEvent.SERVER_POST.register(server -> {
            for (var level : server.getAllLevels()) {
                for (var entity : level.getAllEntities()) {
                    if (!(entity instanceof LivingEntity living) || !living.getTags().contains(WonderOfUCalamity.DOOM_TAG)) {
                        continue;
                    }
                    living.setDeltaMovement(0, Math.min(0, living.getDeltaMovement().y), 0);
                    living.hurtMarked = true;
                    JUtils.cancelMoves(living);
                    JCraft.stun(living, 5, 0);
                    if (living instanceof ServerPlayer player) {
                        player.closeContainer();
                    }
                }
            }
        });
        InteractionEvent.RIGHT_CLICK_ITEM.register((player, hand) -> {
            if (player.getTags().contains(WonderOfUCalamity.DOOM_TAG)) {
                return dev.architectury.event.CompoundEventResult.interruptFalse(player.getItemInHand(hand));
            }
            return dev.architectury.event.CompoundEventResult.pass();
        });
        InteractionEvent.LEFT_CLICK_BLOCK.register((player, hand, pos, face) -> {
            if (player.getTags().contains(WonderOfUCalamity.DOOM_TAG)) {
                return EventResult.interruptFalse();
            }
            return EventResult.pass();
        });
        ExampleAddon.LOGGER.info("Registered Wonder of U doom locks");
    }

    /**
     * Starts the execution lockdown on a target.
     *
     * @param entity victim of the level-10 ultimate
     */
    public static void begin(LivingEntity entity) {
        entity.addTag(WonderOfUCalamity.DOOM_TAG);
        if (entity instanceof Player player) {
            player.closeContainer();
        }
        ExampleAddon.LOGGER.info("Doom locked {}", entity.getName().getString());
    }

    /**
     * Clears the execution lockdown.
     *
     * @param entity previously locked victim
     */
    public static void end(LivingEntity entity) {
        entity.removeTag(WonderOfUCalamity.DOOM_TAG);
    }
}
