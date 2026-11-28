package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.GroupSetting;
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

    @Test
    void theStyle8LookIsOffWithTheReferenceDefaultsRangesAndLooks() {
        var feature = new ScreenFiltersFeature();
        var ambience = (GroupSetting) feature.setting("ambience").orElseThrow();
        var look = (EnumSetting<?>) feature.setting("look").orElseThrow();
        var brightness = (FloatSetting) feature.setting("lookbrightness").orElseThrow();
        var color = (FloatSetting) feature.setting("lookcolor").orElseThrow();
        var edge = (FloatSetting) feature.setting("lookedge").orElseThrow();
        var glow = (FloatSetting) feature.setting("glow").orElseThrow();

        assertTrue(ambience.hasToggle());
        assertFalse(ambience.get());
        assertEquals(ScreenFiltersFeature.Look.CINEMATIC, look.value());
        assertEquals(100f, brightness.get());
        assertEquals(112f, color.get());
        assertEquals(30f, edge.get());
        assertEquals(55f, glow.get());
        brightness.set(10f);
        assertEquals(50f, brightness.get());
        brightness.set(500f);
        assertEquals(180f, brightness.get());
        color.set(250f);
        assertEquals(200f, color.get());
        glow.set(54.4f);
        assertEquals(54f, glow.get());
        assertEquals(5, ScreenFiltersFeature.Look.values().length);
        assertEquals(0.38f, ScreenFiltersFeature.Look.DREAM.grade.glowCutoff());
        assertEquals(0x3F5BD1, ScreenFiltersFeature.Look.COLD_NIGHT.grade.tint());
    }
}
