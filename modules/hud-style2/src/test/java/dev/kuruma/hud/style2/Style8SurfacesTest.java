package dev.kuruma.hud.style2;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The eighth style's corner rounding and glass tint in this module's layouts (ADR-0217). */
final class Style8SurfacesTest {

    @Test
    void theDefaultLevelKeepsEveryLayoutsRadius() {
        assertEquals(5.0f, Kit.cornerRadius(Style2HudLayout.MODERN, 5));
        assertEquals(2.0f, Kit.cornerRadius(Style2HudLayout.CLASSIC, 5));
        assertEquals(3.0f, Kit.cornerRadius(Style2HudLayout.LEGACY, 5));
    }

    @Test
    void theEighthStylesLayoutsFollowTheLevelAndStyle2KeepsItsOwn() {
        for (int level = 0; level <= 10; level++) {
            assertEquals(level, Kit.cornerRadius(Style2HudLayout.MODERN, level), 1e-6f);
            assertEquals(0.4f * level, Kit.cornerRadius(Style2HudLayout.CLASSIC, level), 1e-6f);
            assertEquals(3.0f, Kit.cornerRadius(Style2HudLayout.LEGACY, level));
        }
    }

    @Test
    void glassTintKeepsTheHueAtLessSaturationAndFullValue() {
        // The default accent #AFC6FF: hue 0.61875, saturation 0.3137 x 0.62, value 1.
        assertEquals(0xCDDCFF, Kit.glassTint(0xFFAFC6FF));
        assertEquals(0xFF6161, Kit.glassTint(0xFF0000));
        assertEquals(0xFFFFFF, Kit.glassTint(0x000000));
        assertEquals(0xFFFFFF, Kit.glassTint(0x808080));
    }
}
