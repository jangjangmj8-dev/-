package com.example.myjaddon.common.stand.wou;

import com.example.myjaddon.ExampleAddon;
import com.example.myjaddon.common.register.EffectRegistry;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

/**
 * Reads and writes Wonder of U's calamity and Obladi stacks.
 */
public final class WonderOfUCalamity {
    /** Tag applied while the level-10 ultimate is resolving. */
    public static final String DOOM_TAG = "thehandtheworld_calamity_doom";

    private WonderOfUCalamity() {
    }

    /**
     * @param entity living entity to read
     * @return calamity level from 0 to 10
     */
    public static int level(LivingEntity entity) {
        return stacks(entity, EffectRegistry.CALAMITY.get(), 10);
    }

    /**
     * @param entity living entity to read
     * @return Obladi stacks, starting at 0
     */
    public static int obladiStacks(LivingEntity entity) {
        return stacks(entity, EffectRegistry.OBLADI.get(), Integer.MAX_VALUE);
    }

    /**
     * Adds calamity levels and refreshes the 3 minute duration.
     *
     * @param entity living entity receiving calamity
     * @param amount levels to add
     */
    public static void add(LivingEntity entity, int amount) {
        add(entity, EffectRegistry.CALAMITY.get(), amount, 10, WonderOfUBalance.CALAMITY_DURATION);
        ExampleAddon.LOGGER.info("Calamity on {} is now {}", entity.getName().getString(), level(entity));
    }

    /**
     * Adds one permanent Obladi stack.
     *
     * @param entity living entity the rock stuck to
     */
    public static void addObladi(LivingEntity entity) {
        add(entity, EffectRegistry.OBLADI.get(), 1, Integer.MAX_VALUE, MobEffectInstance.INFINITE_DURATION);
    }

    private static int stacks(LivingEntity entity, MobEffect effect, int cap) {
        MobEffectInstance current = entity.getEffect(effect);
        if (current == null) {
            return 0;
        }
        return Math.min(cap, current.getAmplifier() + 1);
    }

    private static void add(LivingEntity entity, MobEffect effect, int amount, int cap, int duration) {
        int next = Math.min(cap, stacks(entity, effect, cap) + amount);
        entity.removeEffect(effect);
        if (next <= 0) {
            return;
        }
        entity.addEffect(new MobEffectInstance(effect, duration, next - 1, false, true, true));
    }
}
