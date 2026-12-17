package com.example.myjaddon.common.register;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.entity.wou.WonderOfUAirplaneDoorEntity;
import com.example.myjaddon.common.entity.wou.WonderOfUDodoEntity;
import com.example.myjaddon.common.entity.wou.WonderOfUObladiProjectile;
import com.example.myjaddon.common.entity.wou.WonderOfURainCloudEntity;
import com.example.myjaddon.common.stand.TheHandTheWorldEntity;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import dev.architectury.registry.level.entity.EntityAttributeRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public interface EntityTypeRegistry {
    DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(ExampleAddon.MOD_ID, Registries.ENTITY_TYPE);

    RegistrySupplier<EntityType<TheHandTheWorldEntity>> THE_HAND_THE_WORLD = REGISTRY.register("the_hand_the_world", () ->
            EntityType.Builder.of((EntityType.EntityFactory<TheHandTheWorldEntity>)
                            (t, level) -> new TheHandTheWorldEntity(level),
                            MobCategory.CREATURE)
                    .sized(0.6f, 1.8f)
                    .build("the_hand_the_world"));

    RegistrySupplier<EntityType<WonderOfUEntity>> WONDER_OF_U = REGISTRY.register("wonder_of_u", () ->
            EntityType.Builder.of((EntityType.EntityFactory<WonderOfUEntity>)
                            (t, level) -> new WonderOfUEntity(level),
                            MobCategory.CREATURE)
                    .sized(0.6f, 1.8f)
                    .build("wonder_of_u"));

    RegistrySupplier<EntityType<WonderOfUObladiProjectile>> OBLADI_PROJECTILE = REGISTRY.register("obladi_projectile", () ->
            EntityType.Builder.<WonderOfUObladiProjectile>of(WonderOfUObladiProjectile::new, MobCategory.MISC)
                    .sized(0.4f, 0.4f)
                    .clientTrackingRange(8)
                    .build("obladi_projectile"));

    RegistrySupplier<EntityType<WonderOfUDodoEntity>> DODO = REGISTRY.register("dodo", () ->
            EntityType.Builder.of(WonderOfUDodoEntity::new, MobCategory.CREATURE)
                    .sized(0.7f, 1.0f)
                    .build("dodo"));

    RegistrySupplier<EntityType<WonderOfURainCloudEntity>> RAIN_CLOUD = REGISTRY.register("rain_cloud", () ->
            EntityType.Builder.of(WonderOfURainCloudEntity::new, MobCategory.MISC)
                    .sized(1.5f, 0.6f)
                    .clientTrackingRange(10)
                    .build("rain_cloud"));

    RegistrySupplier<EntityType<WonderOfUAirplaneDoorEntity>> AIRPLANE_DOOR = REGISTRY.register("airplane_door", () ->
            EntityType.Builder.of(WonderOfUAirplaneDoorEntity::new, MobCategory.MISC)
                    .sized(1.2f, 2.0f)
                    .clientTrackingRange(12)
                    .build("airplane_door"));

    /**
     * Registers default mob attributes for every stand entity in this addon.
     */
    static void registerAttributes() {
        EntityAttributeRegistry.register(THE_HAND_THE_WORLD, TheHandTheWorldEntity::createMobAttributes);
        EntityAttributeRegistry.register(WONDER_OF_U, WonderOfUEntity::createMobAttributes);
        EntityAttributeRegistry.register(DODO, WonderOfUDodoEntity::createAttributes);
    }
}
