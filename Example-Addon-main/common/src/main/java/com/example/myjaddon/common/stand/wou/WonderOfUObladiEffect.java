package com.example.myjaddon.common.stand.wou;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * Permanent rock-creature stacks. The amplifier is the stack count minus one.
 */
public class WonderOfUObladiEffect extends MobEffect {
    /**
     * Creates the grey Obladi mark.
     */
    public WonderOfUObladiEffect() {
        super(MobEffectCategory.HARMFUL, 0x888888);
    }
}
