package com.example.myjaddon.common.register;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.attack.TheHandTheWorldEraseAttack;
import com.example.myjaddon.common.attack.TheHandTheWorldEraseGroundAttack;
import com.example.myjaddon.common.attack.TheHandTheWorldStomp2Attack;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.arna.jcraft.api.JRegistries;
import net.arna.jcraft.api.attack.MoveType;

/**
 * Registers custom move codecs used by The Hand: The World.
 */
public interface MoveTypeRegistry {
    DeferredRegister<MoveType<?>> REGISTRY =
            DeferredRegister.create(ExampleAddon.MOD_ID, JRegistries.MOVE_TYPE_REGISTRY_KEY);

    RegistrySupplier<MoveType<?>> ERASE = REGISTRY.register(
            "the_hand_the_world_erase",
            () -> TheHandTheWorldEraseAttack.Type.INSTANCE);

    RegistrySupplier<MoveType<?>> ERASE_GROUND = REGISTRY.register(
            "the_hand_the_world_erase_ground",
            () -> TheHandTheWorldEraseGroundAttack.Type.INSTANCE);

    RegistrySupplier<MoveType<?>> STOMP2 = REGISTRY.register(
            "the_hand_the_world_stomp2",
            () -> TheHandTheWorldStomp2Attack.Type.INSTANCE);
}
