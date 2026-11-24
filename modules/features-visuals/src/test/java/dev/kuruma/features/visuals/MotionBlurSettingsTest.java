package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class MotionBlurSettingsTest {
    @Test
    void leavesExistingFiltersIndependentAndUsesTheReferenceIntensityRange() {
        var feature = new ScreenFiltersFeature();
        var motion = (BooleanSetting) feature.setting("motionblur").orElseThrow();
        var intensity = (FloatSetting) feature.setting("motionblurintensity").orElseThrow();
        var saturation = (FloatSetting) feature.setting("saturation").orElseThrow();

        assertFalse(motion.get());
        assertFalse(intensity.isVisible());
        assertEquals(50f, intensity.get());
        saturation.set(0.5f);
        motion.set(true);
        assertTrue(intensity.isVisible());
        assertEquals(0.5f, saturation.get());
        intensity.set(57f);
        assertEquals(55f, intensity.get());
        intensity.set(2f);
        assertEquals(5f, intensity.get());
        intensity.set(95f);
        assertEquals(90f, intensity.get());
        motion.set(false);
        assertFalse(intensity.isVisible());
        assertEquals(90f, intensity.get());
        assertEquals(0.5f, saturation.get());
    }

    @Test
    void theCameraKindHasItsOwnStrengthAndKeepsTheFrameIntensity() {
        var feature = new ScreenFiltersFeature();
        var motion = (BooleanSetting) feature.setting("motionblur").orElseThrow();
        @SuppressWarnings("unchecked")
        var kind = (EnumSetting<ScreenFiltersFeature.MotionBlurKind>) feature.setting("motionblurkind").orElseThrow();
        var intensity = (FloatSetting) feature.setting("motionblurintensity").orElseThrow();
        var strength = (FloatSetting) feature.setting("camerablurstrength").orElseThrow();

        assertEquals(ScreenFiltersFeature.MotionBlurKind.FRAMES, kind.value());
        assertFalse(kind.isVisible());
        assertFalse(strength.isVisible());
        assertEquals(50f, strength.get());
        motion.set(true);
        assertTrue(kind.isVisible());
        assertTrue(intensity.isVisible());
        assertFalse(strength.isVisible());
        kind.set(ScreenFiltersFeature.MotionBlurKind.CAMERA);
        assertFalse(intensity.isVisible());
        assertTrue(strength.isVisible());
        strength.set(0f);
        assertEquals(1f, strength.get());
        strength.set(100.4f);
        assertEquals(100f, strength.get());
        strength.set(36.6f);
        assertEquals(37f, strength.get());
        assertEquals(50f, intensity.get());
    }
}
