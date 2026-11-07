package dev.kuruma.themes.gui;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ColorPresetsTest {
    @Test
    void matchesSoupDefaultSwatchSet() {
        assertEquals(33, ColorPresets.DEFAULT.length);
        assertEquals(0xFF95A5A6, ColorPresets.DEFAULT[0]);
        assertEquals(0xFF64508F, ColorPresets.DEFAULT[32]);
        for (int color : ColorPresets.DEFAULT) {
            assertEquals(0xFF, (color >>> 24) & 0xFF, "presets are opaque");
        }
    }
}
