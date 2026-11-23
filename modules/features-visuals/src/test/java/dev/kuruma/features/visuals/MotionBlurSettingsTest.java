package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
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
}
