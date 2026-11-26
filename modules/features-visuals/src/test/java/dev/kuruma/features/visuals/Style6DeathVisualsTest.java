package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

final class Style6DeathVisualsTest {
    @Test
    @SuppressWarnings("unchecked")
    void existingSpiritIsTheDefaultAndOtherEffectsExposeColor() {
        KillEffectFeature feature = new KillEffectFeature();
        var variant = (EnumSetting<KillEffectFeature.Variant>) feature.setting("variant").orElseThrow();
        variant.set(KillEffectFeature.Variant.SPIRIT);
        var mode = (EnumSetting<Style6DeathVisuals.Mode>) feature.setting("spiriteffect").orElseThrow();
        var color = feature.setting("spiritcolor").orElseThrow();
        var volley = (BooleanSetting) feature.setting("spiritvolley").orElseThrow();
        var starColor = feature.setting("spiritvolleycolor").orElseThrow();
        assertEquals(Style6DeathVisuals.Mode.SPIRIT, mode.value());
        assertFalse(color.isVisible());
        mode.set(Style6DeathVisuals.Mode.LIGHTNING);
        assertTrue(color.isVisible());
        assertEquals(0xFF50A0FF, color.value());
        assertFalse(volley.get());
        assertFalse(starColor.isVisible());
        volley.set(true);
        assertTrue(starColor.isVisible());
        assertEquals(0xFFFFAACC, starColor.value());
    }

    @Test
    void waveExpandsWhileBoltAndSparksFade() {
        assertEquals(0.16f, Style6DeathVisuals.waveRadius(0), 1e-6f);
        assertEquals(5.0f, Style6DeathVisuals.waveRadius(1), 1e-6f);
        assertEquals(1.0f, Style6DeathVisuals.strikeOpacity(0), 1e-6f);
        assertEquals(0.25f, Style6DeathVisuals.strikeOpacity(0.5f), 1e-6f);
        assertEquals(0.0f, Style6DeathVisuals.strikeOpacity(1), 1e-6f);
        assertEquals(0.0f, Style6DeathVisuals.sparkOpacity(0, 3), 1e-6f);
        assertEquals(1.0f, Style6DeathVisuals.sparkOpacity(0.3f, 3), 1e-6f);
        assertEquals(0.5f, Style6DeathVisuals.sparkOpacity(2.5f, 3), 1e-6f);
        assertEquals(0.0f, Style6DeathVisuals.sparkOpacity(3, 3), 1e-6f);
    }
}
