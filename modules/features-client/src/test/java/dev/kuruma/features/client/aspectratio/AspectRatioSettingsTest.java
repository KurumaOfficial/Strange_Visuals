package dev.kuruma.features.client.aspectratio;

import dev.kuruma.api.setting.Setting;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AspectRatioSettingsTest {
    @Test
    void mirrorsSoupDefaults() {
        AspectRatioSettings settings = new AspectRatioSettings();

        assertEquals(3, settings.all().size());
        assertFalse(settings.usePreset());
        assertEquals(AspectPreset.RATIO_16_9, settings.preset());
        assertEquals(1.0f, settings.factor());
    }

    @Test
    void settingIdsMatchSoupNames() {
        List<String> ids = new AspectRatioSettings().all().stream().map(Setting::id).toList();

        assertEquals(List.of("usepreset", "preset", "factor"), ids);
    }

    @Test
    void factorMatchesSoupRange() {
        AspectRatioSettings settings = new AspectRatioSettings();
        Setting<?> factor = settings.all().get(2);

        assertEquals(0.5, factor.minimum());
        assertEquals(1.5, factor.maximum());
    }

    @Test
    void presetAndFactorVisibilityAreExclusive() {
        AspectRatioSettings settings = new AspectRatioSettings();
        Setting<?> usePreset = settings.all().get(0);
        Setting<?> preset = settings.all().get(1);
        Setting<?> factor = settings.all().get(2);

        assertFalse(preset.isVisible());
        assertTrue(factor.isVisible());

        set(usePreset, true);
        assertTrue(preset.isVisible());
        assertFalse(factor.isVisible());

        set(usePreset, false);
        assertFalse(preset.isVisible());
        assertTrue(factor.isVisible());
    }

    @Test
    void presetsUseSoupRatios() {
        assertEquals(1.7777778f, AspectPreset.RATIO_16_9.ratio());
        assertEquals(1.25f, AspectPreset.RATIO_5_4.ratio());
        assertEquals(1.3333334f, AspectPreset.RATIO_4_3.ratio());
        assertEquals(2.3333333f, AspectPreset.RATIO_21_9.ratio());
    }

    @SuppressWarnings("unchecked")
    private static void set(Setting<?> setting, Object value) {
        ((Setting<Object>) setting).set(value);
    }
}
