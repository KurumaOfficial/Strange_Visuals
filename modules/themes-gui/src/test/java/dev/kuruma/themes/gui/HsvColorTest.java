package dev.kuruma.themes.gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HsvColorTest {
    @Test
    void roundTripsOpaqueColors() {
        int[] colors = {
            0xFFFF0000,
            0xFF00FF00,
            0xFF0000FF,
            0xFFFFFFFF,
            0xFF000000,
            0xFF808080,
            0xFFE91E63,
            0xFF3574F0,
            0xFF9B59B6,
            0xFFF9C12B,
            0xFF123456,
            0xFFABCDEF
        };
        HsvColor hsv = new HsvColor();
        for (int color : colors) {
            hsv.setFromArgb(color);
            assertEquals(color, hsv.toArgb(), () -> "round-trip failed for " + Integer.toHexString(color));
        }
    }

    @Test
    void roundTripsAlphaChannel() {
        HsvColor hsv = new HsvColor();
        hsv.setFromArgb(0x00E91E63);
        assertEquals(0x00E91E63, hsv.toArgb());
        hsv.setFromArgb(0x80E91E63);
        assertEquals(0x80E91E63, hsv.toArgb());
        hsv.setFromArgb(0xFFE91E63);
        assertEquals(0xFFE91E63, hsv.toArgb());
    }

    @Test
    void keepsHueWhenSaturationReachesZero() {
        HsvColor hsv = new HsvColor();
        hsv.setFromArgb(0xFFFF0000);
        float hue = hsv.hue();

        hsv.saturationBrightness(0.0f, 1.0f);
        assertEquals(0xFFFFFFFF, hsv.toArgb());

        hsv.saturationBrightness(1.0f, 1.0f);
        assertEquals(0xFFFF0000, hsv.toArgb());
        assertEquals(hue, hsv.hue(), 0.0001f);
    }

    @Test
    void hueRulerUsesSectorBoundaries() {
        assertEquals(0xFFFF0000, HsvColor.hueColor(0.0f));
        assertEquals(0xFFFFFF00, HsvColor.hueColor(1.0f / 6.0f));
        assertEquals(0xFF00FF00, HsvColor.hueColor(2.0f / 6.0f));
        assertEquals(0xFF00FFFF, HsvColor.hueColor(3.0f / 6.0f));
        assertEquals(0xFF0000FF, HsvColor.hueColor(4.0f / 6.0f));
        assertEquals(0xFFFF00FF, HsvColor.hueColor(5.0f / 6.0f));
        assertEquals(0xFFFF0000, HsvColor.hueColor(1.0f));
    }

    @Test
    void packsBlackAndTransparent() {
        assertEquals(0xFF000000, HsvColor.pack(0.0f, 0.0f, 0.0f, 1.0f));
        assertEquals(0x00000000, HsvColor.pack(0.0f, 0.0f, 0.0f, 0.0f));
    }
}
