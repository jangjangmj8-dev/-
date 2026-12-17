package com.example.myjaddon.common.register;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.stand.wou.WonderOfUCalamityEffect;
import com.example.myjaddon.common.stand.wou.WonderOfUObladiEffect;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;

/**
 * Status effects added by this addon.
 */
public interface EffectRegistry {
    DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ExampleAddon.MOD_ID, Registries.MOB_EFFECT);

    RegistrySupplier<MobEffect> CALAMITY = REGISTRY.register("calamity", WonderOfUCalamityEffect::new);

    RegistrySupplier<MobEffect> OBLADI = REGISTRY.register("obladi", WonderOfUObladiEffect::new);
}
