package dev.kuruma.menu.screens.style6;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Style 6's background look in whole numbers: the box blur's edge windows and the 80 % grey. */
class Style6LookTest {

    @Test
    void greyTakesEightyPercentTowardsLuma() {
        // luma (16 * 77 + 32 * 150 + 48 * 29) >> 8 = 29; steps truncated towards zero.
        assertEquals(0xFF1A1E21, Style6Look.grey(0xFF102030));
        assertEquals(0x80FFFFFF, Style6Look.grey(0x80FFFFFF));
        assertEquals(0x00000000, Style6Look.grey(0x00000000));
    }

    @Test
    void blurAveragesTheWindowInsideThePicture() {
        int[] row = {0xFF000000, 0xFF0A0000, 0xFF140000, 0xFF1E0000, 0xFF280000};
        int[] out = new int[5];
        Style6Look.blur(row, out, 5, 1, true);
        assertArrayEquals(new int[] {0xFF0A0000, 0xFF0F0000, 0xFF140000, 0xFF190000, 0xFF1E0000}, out);
        int[] column = new int[5];
        Style6Look.blur(out, column, 5, 1, false);
        assertArrayEquals(out, column);
    }

    @Test
    void clearPixelsBlurInWithTheirAlpha() {
        int[] row = {0x00000000, 0xFFFFFFFF, 0x00000000};
        int[] out = new int[3];
        Style6Look.blur(row, out, 3, 1, true);
        // every window holds all three pixels: (0 + 255 + 0) / 3 = 85 in each channel
        assertArrayEquals(new int[] {0x55555555, 0x55555555, 0x55555555}, out);
    }
}
