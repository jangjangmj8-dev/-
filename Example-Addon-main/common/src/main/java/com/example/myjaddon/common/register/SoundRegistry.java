package com.example.myjaddon.common.register;

import com.example.myjaddon.ExampleAddon;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;

/**
 * Sound events for The Hand: The World and Wonder of U.
 * Drop matching {@code .ogg} files in {@code assets/thehandtheworld/sounds/}.
 */
public interface SoundRegistry {
    DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ExampleAddon.MOD_ID, Registries.SOUND_EVENT);

    /** Played when this stand is summoned. File: {@code sounds/the_hand_world_summon.ogg}. */
    RegistrySupplier<SoundEvent> THE_HAND_WORLD_SUMMON = REGISTRY.register("the_hand_world_summon",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("the_hand_world_summon")));

    /** Played when H starts the timestop. File: {@code sounds/the_hand_world_timestop.ogg}. */
    RegistrySupplier<SoundEvent> THE_HAND_WORLD_TIMESTOP = REGISTRY.register("the_hand_world_timestop",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("the_hand_world_timestop")));

    /**
     * Played when the 100-tick stop ends.
     * {@code sounds.json} points this at JCraft's timestop clip until a custom file replaces it.
     */
    RegistrySupplier<SoundEvent> THE_HAND_WORLD_TIMERESUME = REGISTRY.register("the_hand_world_timeresume",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("the_hand_world_timeresume")));

    /** Wonder of U summon line. */
    RegistrySupplier<SoundEvent> WONDER_OF_U_SUMMON = REGISTRY.register("wonder_of_u_summon",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("wonder_of_u_summon")));

    /** Classic flow / calamity dialogue. */
    RegistrySupplier<SoundEvent> WONDER_OF_U_FLOW = REGISTRY.register("wonder_of_u_flow",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("wonder_of_u_flow")));

    /** Longer calamity speech (heavy / ultimate setup). */
    RegistrySupplier<SoundEvent> WONDER_OF_U_CALAMITY = REGISTRY.register("wonder_of_u_calamity",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("wonder_of_u_calamity")));

    /** Counter dialogue. */
    RegistrySupplier<SoundEvent> WONDER_OF_U_COUNTER = REGISTRY.register("wonder_of_u_counter",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("wonder_of_u_counter")));

    /** Ultimate dialogue. */
    RegistrySupplier<SoundEvent> WONDER_OF_U_ULTIMATE = REGISTRY.register("wonder_of_u_ultimate",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("wonder_of_u_ultimate")));

    /** Rain of calamity dialogue. */
    RegistrySupplier<SoundEvent> WONDER_OF_U_RAIN = REGISTRY.register("wonder_of_u_rain",
            () -> SoundEvent.createVariableRangeEvent(ExampleAddon.id("wonder_of_u_rain")));
}
