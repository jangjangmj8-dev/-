package com.example.myjaddon;

import com.example.myjaddon.common.register.EffectRegistry;
import com.example.myjaddon.common.register.EntityTypeRegistry;
import com.example.myjaddon.common.register.MoveTypeRegistry;
import com.example.myjaddon.common.register.SoundRegistry;
import com.example.myjaddon.common.register.StandTypeRegistry;
import com.example.myjaddon.common.stand.TheHandTheWorldTimestopHits;
import com.example.myjaddon.common.stand.wou.WonderOfUDoom;
import com.example.myjaddon.common.stand.wou.WonderOfUPassives;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

public final class ExampleAddon {
    public static final String MOD_ID = "thehandtheworld";
    public static final String BASE_CONTROLLER = "base_controller";
    /** Shared logger for addon registration and combat events. */
    public static final Logger LOGGER = LogUtils.getLogger();

    /**
     * Registers entities, stand types, sounds, effects, and combat hooks.
     */
    public static void init() {
        EntityTypeRegistry.REGISTRY.register();
        StandTypeRegistry.REGISTRY.register();
        MoveTypeRegistry.REGISTRY.register();
        SoundRegistry.REGISTRY.register();
        EffectRegistry.REGISTRY.register();
        EntityTypeRegistry.registerAttributes();
        TheHandTheWorldTimestopHits.register();
        WonderOfUPassives.register();
        WonderOfUDoom.register();
        LOGGER.info("Registered The Hand: The World and Wonder of U");
    }

    /**
     * Builds a resource location in the {@code thehandtheworld} namespace.
     *
     * @param path path inside the namespace
     * @return the resource location
     */
    public static ResourceLocation id(String path) {
        return new ResourceLocation(MOD_ID, path);
    }
}
