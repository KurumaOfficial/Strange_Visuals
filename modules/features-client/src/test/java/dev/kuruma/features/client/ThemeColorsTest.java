package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.features.client.ThemeFeature.ColorCount;
import org.junit.jupiter.api.Test;

class ThemeColorsTest {

    private static final MultiColor COLORS = new MultiColor(0xFFE91E63, 0xFF3574F0, 0xFF9B59B6, 0xFFF9C12B);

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
    void astolfoFollowsItsThreeStopsAndWrapsAfterSixSeconds() {
        assertEquals(0xFFFF79C6, ThemeColors.astolfo(0, 0));
        assertEquals(0xFFD45FE2, ThemeColors.astolfo(1000, 0));
        assertEquals(0xFFAA46FF, ThemeColors.astolfo(2000, 0));
        assertEquals(0xFF50B5FF, ThemeColors.astolfo(4000, 0));
        assertEquals(0xFFFF79C6, ThemeColors.astolfo(6000, 0));
        assertEquals(ThemeColors.astolfo(1500, 0), ThemeColors.astolfo(0, 90));
        assertEquals(ThemeColors.astolfo(4500, 0), ThemeColors.astolfo(0, -90));
    }

    @Test
    void rainbowSpansAnOpaqueHsvTurnInSixSeconds() {
        assertEquals(0xFFFF0000, ThemeColors.rainbow(0, 0));
        assertEquals(0xFFFFFF00, ThemeColors.rainbow(1000, 0));
        assertEquals(0xFF00FF00, ThemeColors.rainbow(2000, 0));
        assertEquals(0xFF00FFFF, ThemeColors.rainbow(3000, 0));
        assertEquals(0xFF0000FF, ThemeColors.rainbow(4000, 0));
        assertEquals(0xFFFF00FF, ThemeColors.rainbow(5000, 0));
        assertEquals(0xFFFF0000, ThemeColors.rainbow(6000, 0));
        assertEquals(0xFF00FF00, ThemeColors.rainbow(5000, 180));
    }

    @Test
    @SuppressWarnings("unchecked")
    void presetSelectionRetainsCustomColorsAndSpeed() {
        ThemeFeature theme = new ThemeFeature();
        var mode = (EnumSetting<ColorCount>) theme.setting("colormode").orElseThrow();
        var colors = (MultiColorSetting) theme.setting("clientcolor").orElseThrow();
        var speed = (FloatSetting) theme.setting("fadespeed").orElseThrow();

        assertEquals(ColorCount.SOLO, mode.value());
        assertEquals(COLORS.first(), theme.accent());
        assertTrue(colors.isVisible());
        assertFalse(speed.isVisible());

        var custom = new MultiColor(0xFF112233, 0xFF445566, 0xFF778899, 0xFFAABBCC);
        colors.set(custom);
        speed.set(2.0f);
        mode.set(ColorCount.DUO);
        assertTrue(speed.isVisible());
        assertEquals(custom.second(), theme.accentAt(720, 0));

        mode.set(ColorCount.ASTOLFO);
        assertFalse(colors.isVisible());
        assertFalse(speed.isVisible());
        assertEquals(0xFFAA46FF, theme.accentAt(2000, 0));

        mode.set(ColorCount.RAINBOW);
        assertFalse(colors.isVisible());
        assertFalse(speed.isVisible());
        assertEquals(0xFF00FFFF, theme.accentAt(1500, 90));

        mode.set(ColorCount.QUARTET);
        assertTrue(colors.isVisible());
        assertTrue(speed.isVisible());
        assertEquals(custom, colors.value());
        assertEquals(2.0f, speed.get());
        assertEquals(custom.fourth(), theme.accentAt(5400, 0));
    }

    @Test
    void darknessFollowsTheMeanChannel() {
        assertTrue(ThemeColors.dark(0xFF1A1A20));
        assertFalse(ThemeColors.dark(0xFFF5F5F7));
    }
}
