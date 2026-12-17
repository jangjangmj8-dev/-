package com.example.myjaddon.common.register;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.attack.TheHandTheWorldEraseAttack;
import com.example.myjaddon.common.attack.TheHandTheWorldEraseGroundAttack;
import com.example.myjaddon.common.attack.TheHandTheWorldStomp2Attack;
import com.example.myjaddon.common.attack.wou.WonderOfUBarrageAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUCalamitySimpleAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUCounterAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUDodoMove;
import com.example.myjaddon.common.attack.wou.WonderOfUGrabHitAttack;
import com.example.myjaddon.common.attack.wou.WonderOfUObladiMove;
import com.example.myjaddon.common.attack.wou.WonderOfURainMove;
import com.example.myjaddon.common.attack.wou.WonderOfUUltimateCounter;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.arna.jcraft.api.JRegistries;
import net.arna.jcraft.api.attack.MoveType;

/**
 * Registers custom move codecs used by this addon.
 */
public interface MoveTypeRegistry {
    DeferredRegister<MoveType<?>> REGISTRY =
            DeferredRegister.create(ExampleAddon.MOD_ID, JRegistries.MOVE_TYPE_REGISTRY_KEY);

    RegistrySupplier<MoveType<?>> ERASE = REGISTRY.register(
            "the_hand_the_world_erase", () -> TheHandTheWorldEraseAttack.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> ERASE_GROUND = REGISTRY.register(
            "the_hand_the_world_erase_ground", () -> TheHandTheWorldEraseGroundAttack.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> STOMP2 = REGISTRY.register(
            "the_hand_the_world_stomp2", () -> TheHandTheWorldStomp2Attack.Type.INSTANCE);

    RegistrySupplier<MoveType<?>> WOU_CALAMITY_HIT = REGISTRY.register(
            "wonder_of_u_calamity_hit", () -> WonderOfUCalamitySimpleAttack.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_BARRAGE = REGISTRY.register(
            "wonder_of_u_barrage", () -> WonderOfUBarrageAttack.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_COUNTER = REGISTRY.register(
            "wonder_of_u_counter", () -> WonderOfUCounterAttack.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_RAIN = REGISTRY.register(
            "wonder_of_u_rain", () -> WonderOfURainMove.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_OBLADI = REGISTRY.register(
            "wonder_of_u_obladi", () -> WonderOfUObladiMove.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_DODO = REGISTRY.register(
            "wonder_of_u_dodo", () -> WonderOfUDodoMove.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_GRAB_HIT = REGISTRY.register(
            "wonder_of_u_grab_hit", () -> WonderOfUGrabHitAttack.Type.INSTANCE);
    RegistrySupplier<MoveType<?>> WOU_ULTIMATE = REGISTRY.register(
            "wonder_of_u_ultimate", () -> WonderOfUUltimateCounter.Type.INSTANCE);
}
