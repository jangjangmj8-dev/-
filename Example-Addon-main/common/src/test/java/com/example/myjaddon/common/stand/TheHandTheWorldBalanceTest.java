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
        assertEquals(8.0f, TheHandTheWorldBalance.ERASE_DAMAGE);
        assertEquals(24.0f, TheHandTheWorldBalance.GRAB_ERASE_DAMAGE);
        assertTrue(TheHandTheWorldBalance.GRAB_ERASE_DAMAGE
                >= TheHandTheWorldBalance.ERASE_DAMAGE * 3.0f - 0.01f);
    }
}
