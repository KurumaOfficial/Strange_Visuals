package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class ColorGradingSettingsTest {

    @Test
    void gradingIsOffAndNeutralWithTheReferenceRangesAndSteps() {
        var feature = new ScreenFiltersFeature();
        var grading = (BooleanSetting) feature.setting("grading").orElseThrow();
        var tint = (ColorSetting) feature.setting("gradingtint").orElseThrow();
        var vibrance = (FloatSetting) feature.setting("vibrance").orElseThrow();
        var exposure = (FloatSetting) feature.setting("gradingexposure").orElseThrow();

        assertFalse(grading.get());
        assertFalse(tint.isVisible());
        assertEquals(0xFFFFFFFF, tint.get());
        assertEquals(0f, vibrance.get());
        assertEquals(0f, exposure.get());
        grading.set(true);
        assertTrue(tint.isVisible() && vibrance.isVisible() && exposure.isVisible());
        vibrance.set(-3f);
        assertEquals(-1f, vibrance.get());
        exposure.set(1.37f);
        assertEquals(1.35f, exposure.get(), 1e-6f);
        exposure.set(9f);
        assertEquals(2f, exposure.get());
    }
}
