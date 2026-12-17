package com.example.myjaddon.client.register;

import com.example.myjaddon.client.renderer.TheHandTheWorldRenderer;
import com.example.myjaddon.client.renderer.WonderOfURenderer;
import com.example.myjaddon.common.register.EntityTypeRegistry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

import java.util.function.Supplier;

public interface EntityRendererRegister {
    /**
     * Registers every stand and helper entity renderer in this addon.
     *
     * @param registrar platform-specific renderer registrar
     */
    static void register(EntityRendererRegistrar registrar) {
        registrar.register(EntityTypeRegistry.THE_HAND_THE_WORLD, TheHandTheWorldRenderer::new);
        registrar.register(EntityTypeRegistry.WONDER_OF_U, WonderOfURenderer::new);
        registrar.register(EntityTypeRegistry.OBLADI_PROJECTILE, ThrownItemRenderer::new);
        registrar.register(EntityTypeRegistry.RAIN_CLOUD, NoopRenderer::new);
        registrar.register(EntityTypeRegistry.AIRPLANE_DOOR, NoopRenderer::new);
        registrar.register(EntityTypeRegistry.DODO, NoopRenderer::new);
    }

    @FunctionalInterface
    interface EntityRendererRegistrar {
        <T extends Entity> void register(Supplier<? extends EntityType<? extends T>> type,
                                         EntityRendererProvider<T> rendererProvider);
    }
}
