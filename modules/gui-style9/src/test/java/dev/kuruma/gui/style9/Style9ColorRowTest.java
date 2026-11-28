package dev.kuruma.gui.style9;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The picker's colour arithmetic. */
class Style9ColorRowTest {

    @Test
    void primariesSitAtThirdsOfTheHueStrip() {
        assertEquals(0xFF0000, Style9ColorRow.hsvToRgb(0, 1, 1));
        assertEquals(0x00FF00, Style9ColorRow.hsvToRgb(1f / 3, 1, 1));
        assertEquals(0x0000FF, Style9ColorRow.hsvToRgb(2f / 3, 1, 1));
        assertEquals(0xFFFFFF, Style9ColorRow.hsvToRgb(0.4f, 0, 1));
        assertEquals(0x000000, Style9ColorRow.hsvToRgb(0.4f, 1, 0));
    }

    @Test
    void aColourSurvivesAThroughHsv() {
        float[] hsv = new float[3];
        for (int rgb : new int[] {0xC794F4, 0x336699, 0xFF8800, 0x808080}) {
            Style9ColorRow.rgbToHsv(rgb, hsv);
            assertEquals(rgb, Style9ColorRow.hsvToRgb(hsv[0], hsv[1], hsv[2]));
        }
    }
}
