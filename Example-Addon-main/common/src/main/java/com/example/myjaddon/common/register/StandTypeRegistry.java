package com.example.myjaddon.common.register;

import com.example.myjaddon.ExampleAddon;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.arna.jcraft.api.JRegistries;
import net.arna.jcraft.api.stand.StandType;

public interface StandTypeRegistry {
    DeferredRegister<StandType> REGISTRY = DeferredRegister.create(ExampleAddon.MOD_ID, JRegistries.STAND_TYPE_REGISTRY_KEY);

    RegistrySupplier<StandType> THE_HAND_THE_WORLD = REGISTRY.register(ExampleAddon.id("the_hand_the_world"), () ->
            StandType.of(ExampleAddon.id("the_hand_the_world"), EntityTypeRegistry.THE_HAND_THE_WORLD));

    RegistrySupplier<StandType> WONDER_OF_U = REGISTRY.register(ExampleAddon.id("wonder_of_u"), () ->
            StandType.of(ExampleAddon.id("wonder_of_u"), EntityTypeRegistry.WONDER_OF_U));
}
