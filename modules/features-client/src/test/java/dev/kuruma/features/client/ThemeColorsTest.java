package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ThemeColorsTest {

    private static final int[] COLORS = {0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B};

    @Test
    void oneColourIsConstant() {
        assertEquals(0xFFE91E63, ThemeColors.fade(COLORS, 1, 1, 123456, 90));
    }

    @Test
    void twoColoursSwingAndFoldAtHalfATurn() {
        // speed 1: the phase advances 1/8 per millisecond, so 1440 ms is 180 units.
        assertEquals(0xFFE91E63, ThemeColors.fade(COLORS, 2, 1, 0, 0));
        assertEquals(0xFF3574F0, ThemeColors.fade(COLORS, 2, 1, 1440, 0));
        assertEquals(0xFFE91E63, ThemeColors.fade(COLORS, 2, 1, 2880, 0));
    }

    @Test
    void moreColoursLoopOneAfterAnother() {
        // speed 1: 360 units, one colour step, take 3600 ms.
        assertEquals(0xFF3574F0, ThemeColors.fade(COLORS, 3, 1, 3600, 0));
        assertEquals(0xFF9B59B6, ThemeColors.fade(COLORS, 3, 1, 7200, 0));
        assertEquals(0xFFE91E63, ThemeColors.fade(COLORS, 3, 1, 10800, 0));
    }

    @Test
    void darknessFollowsTheMeanChannel() {
        assertTrue(ThemeColors.dark(0xFF1A1A20));
        assertFalse(ThemeColors.dark(0xFFF5F5F7));
    }
}
