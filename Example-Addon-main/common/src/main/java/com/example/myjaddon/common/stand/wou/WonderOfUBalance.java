package com.example.myjaddon.common.stand.wou;

/**
 * Tunables for Wonder of U. Pure numbers so they can be tested without Minecraft.
 */
public final class WonderOfUBalance {
    /** Light hit cooldown. 8 ticks is 0.4 seconds. */
    public static final int LIGHT_COOLDOWN = 8;
    /** Damage of one cane swing. */
    public static final float LIGHT_DAMAGE = 2.0f;
    /** Crouching trip cooldown. 20 ticks is 1 second. */
    public static final int SWEEP_COOLDOWN = 20;
    /** Crouching trip damage. */
    public static final float SWEEP_DAMAGE = 2.0f;
    /** Heavy cooldown. 100 ticks is 5 seconds. */
    public static final int HEAVY_COOLDOWN = 100;
    /** Heavy damage. */
    public static final float HEAVY_DAMAGE = 6.0f;
    /** How long a calamity application lasts. 3 minutes. */
    public static final int CALAMITY_DURATION = 20 * 60 * 3;
    /** Barrage cooldown. 60 ticks is 3 seconds. */
    public static final int BARRAGE_COOLDOWN = 60;
    /** Damage of each of the first two barrage hits. */
    public static final float BARRAGE_HIT_DAMAGE = 2.0f;
    /** Third barrage hit, treated as one heavy. */
    public static final float BARRAGE_FINISHER_DAMAGE = 6.0f;
    /** Standing utility counter cooldown. 600 ticks is 30 seconds. */
    public static final int COUNTER_COOLDOWN = 600;
    /** Counter pose length. 20 ticks is 1 second. */
    public static final int COUNTER_DURATION = 20;
    /** Missed counter stun. */
    public static final int COUNTER_MISS_STUN = 20;
    /** Calamity levels added by a landed counter. */
    public static final int COUNTER_CALAMITY = 3;
    /** Blocks the countered target is thrown. */
    public static final double COUNTER_THROW_BLOCKS = 7.0;
    /** Pilot toggle cooldown. 20 ticks is 1 second. */
    public static final int PILOT_COOLDOWN = 20;
    /** Furthest the piloted stand may travel from its user. */
    public static final double PILOT_MAX_DISTANCE = 1_200_000.0;
    /** Calamity rain radius. */
    public static final double RAIN_RADIUS = 10.0;
    /** Minimum calamity level that can receive the rain. */
    public static final int RAIN_MIN_LEVEL = 3;
    /** Rain length in ticks. 80 ticks is 4 seconds. */
    public static final int RAIN_DURATION = 80;
    /** Obladi cooldown. 100 ticks is 5 seconds. */
    public static final int OBLADI_COOLDOWN = 100;
    /** Damage before any Obladi stacks. */
    public static final int OBLADI_BASE_DAMAGE = 4;
    /** Extra damage per existing Obladi stack. */
    public static final int OBLADI_DAMAGE_PER_STACK = 2;
    /** Dodo cooldown. 200 ticks is 10 seconds. */
    public static final int DODO_COOLDOWN = 200;
    /** Dodo health. */
    public static final double DODO_HEALTH = 30.0;
    /** Baby-zombie-like movement speed. */
    public static final double DODO_SPEED = 0.35;
    /** Dodo hit damage. */
    public static final float DODO_DAMAGE = 6.0f;
    /** Slowness, blindness, and hunger length. 6 seconds. */
    public static final int DODO_EFFECT_TICKS = 20 * 6;
    /** Grab cooldown. 300 ticks is 15 seconds. */
    public static final int GRAB_COOLDOWN = 300;
    /** Calamity levels added when the grab connects. */
    public static final int GRAB_CALAMITY = 2;
    /** Ultimate cooldown. 1200 ticks is 60 seconds. */
    public static final int ULTIMATE_COOLDOWN = 1200;
    /** Damage of the sub-10 calamity ultimate. */
    public static final float ULTIMATE_DAMAGE = 27.0f;
    /** Calamity level that switches the ultimate to the execution. */
    public static final int ULTIMATE_EXECUTE_LEVEL = 10;
    /** Execution rain length. 6 seconds. */
    public static final int EXECUTE_RAIN_DURATION = 20 * 6;
    /** Execution rain damage each second. */
    public static final int EXECUTE_RAIN_DPS = 4;
    /** Chance that a direct attack from calamity 10 misses the user. */
    public static final float FLOW_MISS_CHANCE = 0.10f;
    /** Soft &amp; Wet: Go Beyond ultimate damage multiplier against this user. */
    public static final float GO_BEYOND_MULTIPLIER = 5.0f;

    private WonderOfUBalance() {
    }

    /**
     * Rain damage per second for a calamity level.
     *
     * @param level calamity level from 0 to 10
     * @return damage each second, or 0 when the level is too low
     */
    public static int rainDamagePerSecond(int level) {
        if (level < RAIN_MIN_LEVEL) {
            return 0;
        }
        if (level <= 5) {
            return 4;
        }
        if (level <= 8) {
            return 5;
        }
        return 7;
    }

    /**
     * Grab confirm damage for the target's current calamity level.
     *
     * @param level calamity level before the grab's own gain
     * @return hit damage
     */
    public static float grabDamage(int level) {
        if (level <= 3) {
            return 8.0f;
        }
        if (level <= 7) {
            return 11.0f;
        }
        return 17.0f;
    }

    /**
     * Obladi hit damage for the stacks already on the target.
     *
     * @param stacks current Obladi stacks, starting at 0
     * @return hit damage
     */
    public static float obladiDamage(int stacks) {
        return OBLADI_BASE_DAMAGE + OBLADI_DAMAGE_PER_STACK * Math.max(0, stacks);
    }
}
