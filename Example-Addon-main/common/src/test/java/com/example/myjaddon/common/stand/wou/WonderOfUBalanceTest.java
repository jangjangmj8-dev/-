package com.example.myjaddon.common.stand.wou;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks Wonder of U damage brackets without starting Minecraft.
 */
class WonderOfUBalanceTest {
    /**
     * Rain damage follows the 3-5 / 6-8 / 9-10 bands.
     */
    @Test
    void rainDamageFollowsCalamityBands() {
        assertEquals(0, WonderOfUBalance.rainDamagePerSecond(2));
        assertEquals(4, WonderOfUBalance.rainDamagePerSecond(3));
        assertEquals(4, WonderOfUBalance.rainDamagePerSecond(5));
        assertEquals(5, WonderOfUBalance.rainDamagePerSecond(6));
        assertEquals(5, WonderOfUBalance.rainDamagePerSecond(8));
        assertEquals(7, WonderOfUBalance.rainDamagePerSecond(9));
        assertEquals(7, WonderOfUBalance.rainDamagePerSecond(10));
    }

    /**
     * Grab damage steps at levels 4 and 8.
     */
    @Test
    void grabDamageStepsWithCalamity() {
        assertEquals(8.0f, WonderOfUBalance.grabDamage(0));
        assertEquals(8.0f, WonderOfUBalance.grabDamage(3));
        assertEquals(11.0f, WonderOfUBalance.grabDamage(4));
        assertEquals(11.0f, WonderOfUBalance.grabDamage(7));
        assertEquals(17.0f, WonderOfUBalance.grabDamage(8));
        assertEquals(17.0f, WonderOfUBalance.grabDamage(10));
    }

    /**
     * Each existing Obladi stack adds 2 damage, starting at 4.
     */
    @Test
    void obladiDamageRisesByTwo() {
        assertEquals(4.0f, WonderOfUBalance.obladiDamage(0));
        assertEquals(6.0f, WonderOfUBalance.obladiDamage(1));
        assertEquals(8.0f, WonderOfUBalance.obladiDamage(2));
    }
}
