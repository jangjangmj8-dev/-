package com.example.myjaddon.common.stand;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Keeps The Hand: The World balance numbers intentional and comparable.
 */
class TheHandTheWorldBalanceTest {
    /**
     * Grab-confirm erase must stay a large buff over special 1 erase damage.
     */
    @Test
    void grabEraseDamageIsLargeBuffOverSpecial1() {
        assertEquals(12.0f, TheHandTheWorldBalance.ERASE_DAMAGE);
        assertEquals(50.0f, TheHandTheWorldBalance.GRAB_ERASE_DAMAGE);
        assertTrue(TheHandTheWorldBalance.GRAB_ERASE_DAMAGE
                > TheHandTheWorldBalance.ERASE_DAMAGE);
    }

    /**
     * Special 2 stomp barrage totals 24 across six hits plus finisher.
     */
    @Test
    void stompBarrageTotalsTwentyFour() {
        assertEquals(24.0f, TheHandTheWorldBalance.STOMP_BARRAGE_TOTAL_DAMAGE);
    }

    /**
     * Timestop cooldown is 20 seconds shorter than The World's 1400 ticks.
     */
    @Test
    void timestopCooldownIsTwentySecondsShorterThanTheWorld() {
        assertEquals(1000, TheHandTheWorldBalance.TIME_STOP_COOLDOWN);
        assertEquals(1400 - 400, TheHandTheWorldBalance.TIME_STOP_COOLDOWN);
    }

    /**
     * Timestop windup stays one second faster than The World's 45-tick pose.
     */
    @Test
    void timestopWindupIsOneSecondFasterThanTheWorld() {
        assertEquals(25, TheHandTheWorldBalance.TIME_STOP_WINDUP);
        assertEquals(32, TheHandTheWorldBalance.TIME_STOP_MOVE_DURATION);
    }
}
