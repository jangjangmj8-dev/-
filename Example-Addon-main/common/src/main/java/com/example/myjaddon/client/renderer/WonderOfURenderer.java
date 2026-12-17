package com.example.myjaddon.client.renderer;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.register.StandTypeRegistry;
import com.example.myjaddon.common.stand.wou.WonderOfUEntity;
import net.arna.jcraft.client.renderer.entity.stands.StandEntityRenderer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

/**
 * Renders Wonder of U with its dedicated geo and skin textures.
 */
@Environment(EnvType.CLIENT)
public class WonderOfURenderer extends StandEntityRenderer<WonderOfUEntity> {
    private static final ResourceLocation MODEL = ExampleAddon.id("geo/wonder_of_u.geo.json");

    /**
     * @param context renderer context supplied by Minecraft
     */
    public WonderOfURenderer(EntityRendererProvider.Context context) {
        super(context,
                builder -> builder
                        .setRenderType(stand -> StandEntityRenderer.renderTypeOf(stand, texture(stand)))
                        .addRenderLayer(new StandEntityRenderer.StandHandItemsRenderLayer<>()),
                stand -> MODEL,
                WonderOfURenderer::texture,
                StandTypeRegistry.WONDER_OF_U.get(),
                false, false, 0f, 0f, 90f);
    }

    /**
     * @param stand stand being drawn
     * @return skin texture for the current skin index
     */
    public static ResourceLocation texture(WonderOfUEntity stand) {
        int skin = Math.min(stand.getSkin(), 3);
        String file = skin == 0 ? "default" : "skin" + skin;
        return ExampleAddon.id("textures/entity/stands/wonder_of_u/" + file + ".png");
    }
}
