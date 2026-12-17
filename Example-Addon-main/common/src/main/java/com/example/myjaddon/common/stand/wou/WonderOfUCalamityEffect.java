package com.example.myjaddon.common.stand.wou;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * Harmful calamity mark. The amplifier is the level minus one, capped at 10.
 */
public class WonderOfUCalamityEffect extends MobEffect {
    /**
     * Creates the brown calamity effect.
     */
    public WonderOfUCalamityEffect() {
        super(MobEffectCategory.HARMFUL, 0x6B4F3A);
    }
}
