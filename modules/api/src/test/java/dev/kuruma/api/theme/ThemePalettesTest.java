package dev.kuruma.api.theme;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ThemePalettesTest {
    @Test
    void builtInPalettesMatchSoupDefaults() {
        assertEquals(0xFF1A1A20, ThemePalettes.DARK.mainGuiColor());
        assertEquals(0xFFD4D4D8, ThemePalettes.DARK.textColor());
        assertTrue(ThemePalettes.DARK.dark());

        assertEquals(0xFFF5F5F7, ThemePalettes.LIGHT.mainGuiColor());
        assertEquals(0xFF1D1D1F, ThemePalettes.LIGHT.textColor());
        assertFalse(ThemePalettes.LIGHT.dark());

        assertEquals(0xFF262624, ThemePalettes.SOFT_DARK.mainGuiColor());
        assertTrue(ThemePalettes.SOFT_DARK.dark());

        assertEquals(0xFFFAF9F5, ThemePalettes.SOFT_LIGHT.mainGuiColor());
        assertFalse(ThemePalettes.SOFT_LIGHT.dark());
    }

    @Test
    void customPaletteDerivesDarkFlagAndAccents() {
        ThemePalette dark = ThemePalettes.custom(
            0xFF101010,
            0xFF202020,
            0xFF303030,
            0xFF404040,
            0xFF505050,
            0xFFEEEEEE,
            0xFFAAAAAA
        );
        assertTrue(dark.dark());
        assertEquals(0xFF3A3A42, dark.outlineColor());
        assertEquals(0xFF4ADE80, dark.friendColor());

        ThemePalette light = ThemePalettes.custom(
            0xFFF5F5F7,
            0xFFFFFFFF,
            0xFFE8E8EA,
            0xFFC7C7CC,
            0xFFC7C7CC,
            0xFF1D1D1F,
            0xFF86868B
        );
        assertFalse(light.dark());
        assertEquals(0xFFCCCCCC, light.outlineColor());
        assertEquals(0xFF22C55E, light.friendColor());
    }
}
