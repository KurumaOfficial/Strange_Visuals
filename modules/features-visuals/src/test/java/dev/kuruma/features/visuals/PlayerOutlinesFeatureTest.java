package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.PlayerOutlines.Look;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

final class PlayerOutlinesFeatureTest {

    @Test
    void captureUsesTheCurrentBoundedOutlineSettings() {
        var feature = new PlayerOutlinesFeature();
        assertEquals(new Look(0xFFFFFFFF, 1.0f, 2.2f, 1.1f), feature.look());
        ((ColorSetting) feature.setting("color").orElseThrow()).set(0xA0EE7744);
        ((FloatSetting) feature.setting("radius").orElseThrow()).set(30.0f);
        ((FloatSetting) feature.setting("sharpness").orElseThrow()).set(-1.0f);
        assertEquals(new Look(0xA0EE7744, 5.0f, 2.2f, 0.0f), feature.look());
    }

    @Test
    @SuppressWarnings("unchecked")
    void theMaskGlowIsAModeWithItsOwnBoundedSettings() {
        var feature = new PlayerOutlinesFeature();
        var mode = (EnumSetting<PlayerOutlinesFeature.Mode>) feature.setting("mode").orElseThrow();
        var clientColor = (BooleanSetting) feature.setting("glowclientcolor").orElseThrow();
        var color = (ColorSetting) feature.setting("glowcolor").orElseThrow();
        var strength = (FloatSetting) feature.setting("glowstrength").orElseThrow();
        assertEquals(PlayerOutlinesFeature.Mode.SILHOUETTE, mode.value());
        assertFalse(feature.look().glow());
        assertFalse(strength.isVisible());

        mode.set(PlayerOutlinesFeature.Mode.GLOW);
        assertTrue(strength.isVisible());
        assertTrue(clientColor.isVisible());
        assertFalse(color.isVisible());
        assertEquals(new Look(0xFFFFFFFF, 0f, 1.0f, 0f, true), feature.look());
        clientColor.set(false);
        assertTrue(color.isVisible());
        color.set(0xFF3366CC);
        strength.set(9f);
        assertEquals(new Look(0xFF3366CC, 0f, 3.0f, 0f, true), feature.look());
        strength.set(-1f);
        assertEquals(0f, feature.look().intensity());
    }
}
