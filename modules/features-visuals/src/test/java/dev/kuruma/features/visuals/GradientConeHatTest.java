package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import java.awt.Color;
import org.junit.jupiter.api.Test;

/** The sixth style's China hat against the reference's brim, hue swing and settings. */
final class GradientConeHatTest {

    @Test
    void theBrimGoesRoundTwiceWithAHalfSineHueSwing() {
        assertEquals(720.0, Math.toDegrees(GradientConeHat.STEP_RADIANS * (GradientConeHat.POINTS - 1)), 1e-3);
        assertEquals(0.5f, GradientConeHat.hue(0.5f, 0), 1e-6f);
        assertEquals(0.58f, GradientConeHat.hue(0.5f, 90), 1e-6f);
        assertEquals(0.5f, GradientConeHat.hue(0.5f, 180), 1e-6f);
        // Past red the hue wraps round.
        assertEquals(0.03f, GradientConeHat.hue(0.95f, 90), 1e-5f);
    }

    @Test
    void theColoursKeepSaturationAndBrightness() {
        GradientConeHat hat = new GradientConeHat();
        int[] colors = hat.colors(0xFF64B4FF);
        assertEquals(0x64B4FF, colors[0]);
        float[] middle = Color.RGBtoHSB(colors[90] >> 16 & 0xFF, colors[90] >> 8 & 0xFF, colors[90] & 0xFF, null);
        float[] base = Color.RGBtoHSB(0x64, 0xB4, 0xFF, null);
        assertEquals(base[0] + 0.08f, middle[0], 0.01f);
        assertEquals(base[1], middle[1], 0.01f);
        assertEquals(base[2], middle[2], 0.01f);
    }

    @Test
    void theBrimSitsLowerUnderAHelmetAndAlphaRoundsDown() {
        assertEquals(0.38f, GradientConeHat.brimDrop(false), 1e-6f);
        assertEquals(0.49f, GradientConeHat.brimDrop(true), 1e-6f);
        assertEquals(63, GradientConeHat.alphaByte(0.25f));
        assertEquals(255, GradientConeHat.alphaByte(1.0f));
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleSettingsFollowTheReference() {
        ChinaHatFeature feature = new ChinaHatFeature();
        var variant = (EnumSetting<ChinaHatFeature.Variant>) feature.setting("variant").orElseThrow();
        var height = (FloatSetting) feature.setting("style6height").orElseThrow();
        var alpha = (FloatSetting) feature.setting("style6alpha").orElseThrow();
        var outline = (BooleanSetting) feature.setting("style6outline").orElseThrow();
        var clientColor = (BooleanSetting) feature.setting("style6clientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("style6color").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(ChinaHatFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        assertEquals(0.3f, height.get());
        assertEquals(0.5f, alpha.get());
        assertTrue(outline.get());
        assertTrue(clientColor.get());
        assertFalse(color.isVisible());
        clientColor.set(false);
        assertTrue(color.isVisible());
        assertEquals(0xFF64B4FF, color.get());
        height.set(0.37f);
        assertEquals(0.35f, height.get(), 1e-6f);
        height.set(0.9f);
        assertEquals(0.6f, height.get(), 1e-6f);
        alpha.set(0.02f);
        assertEquals(0.1f, alpha.get(), 1e-6f);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theWitchShapeIsAChoiceOfTheSixthStyleAndKeepsTheConeByDefault() {
        ChinaHatFeature feature = new ChinaHatFeature();
        var variant = (EnumSetting<ChinaHatFeature.Variant>) feature.setting("variant").orElseThrow();
        var shape = (EnumSetting<ChinaHatFeature.Shape>) feature.setting("style6shape").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(ChinaHatFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        assertTrue(shape.isVisible());
        assertEquals(ChinaHatFeature.Shape.CHINESE, shape.value());
        assertEquals(2, ChinaHatFeature.Shape.values().length);
    }

    @Test
    void theWitchHatHasANarrowTallCrownRoundAFlatBrim() {
        float brim = 0.6f;
        assertEquals(brim, GradientConeHat.footRadius(GradientConeHat.Shape.CONE, brim), 0.0f);
        assertEquals(0.3f, GradientConeHat.footRadius(GradientConeHat.Shape.WITCH, brim), 1e-6f);
        assertEquals(0.3f, GradientConeHat.tipHeight(GradientConeHat.Shape.CONE, 0.3f), 0.0f);
        assertEquals(0.6f, GradientConeHat.tipHeight(GradientConeHat.Shape.WITCH, 0.3f), 1e-6f);
    }
}
