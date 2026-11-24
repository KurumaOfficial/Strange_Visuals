package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's jump effects against the reference's curves and settings. */
final class RippleJumpsTest {

    @Test
    void theCircleGrowsWithAnExponentialEaseAndLivesBySpeed() {
        assertEquals(0.0f, RippleJumps.grow(0.0f), 1e-6f);
        assertEquals(1.0f - (float) Math.pow(2, -5), RippleJumps.grow(0.5f), 1e-6f);
        assertEquals(1.0f, RippleJumps.grow(1.0f), 1e-6f);
        assertEquals(1500.0f, RippleJumps.circleMillis(2.0f), 1e-3f);
    }

    @Test
    void theWaveFadesWithASineAndPeaksInTheMiddleOfItsShell() {
        assertEquals(1.0f, RippleJumps.waveAlpha(0.0f), 1e-6f);
        assertEquals((float) Math.cos(Math.PI / 4), RippleJumps.waveAlpha(0.5f), 1e-6f);
        assertEquals(0.0f, RippleJumps.waveAlpha(1.0f), 1e-6f);
        assertEquals(1.0f, RippleJumps.shellStrength(4.75, 4.0f, 1.5f, 1.0f), 1e-6f);
        assertEquals(0.1f, RippleJumps.shellStrength(4.0, 4.0f, 1.5f, 1.0f), 1e-6f);
        assertEquals(0.5f, RippleJumps.shellStrength(4.75, 4.0f, 1.5f, 0.5f), 1e-6f);
        assertEquals(0.5f, RippleJumps.shellStrength(4.0, 4.0f, 0.0f, 0.5f), 1e-6f);
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleSettingsFollowTheReference() {
        JumpCirclesFeature feature = new JumpCirclesFeature();
        var variant = (EnumSetting<JumpCirclesFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(JumpCirclesFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        var mode = (EnumSetting<RippleJumps.Mode>) feature.setting("style6mode").orElseThrow();
        assertEquals(RippleJumps.Mode.CIRCLE, mode.value());
        assertTrue(feature.setting("style6radius").orElseThrow().isVisible());
        assertFalse(feature.setting("style6particlecount").orElseThrow().isVisible());
        mode.set(RippleJumps.Mode.CIRCLE_AND_PARTICLES);
        assertTrue(feature.setting("style6particlecount").orElseThrow().isVisible());
        mode.set(RippleJumps.Mode.BLOCK_WAVE);
        assertFalse(feature.setting("style6radius").orElseThrow().isVisible());
        assertEquals(10.0f, ((FloatSetting) feature.setting("style6waveradius").orElseThrow()).get());
        assertEquals(8.0f, ((FloatSetting) feature.setting("style6wavespeed").orElseThrow()).get());
        assertEquals(1.5f, ((FloatSetting) feature.setting("style6ringwidth").orElseThrow()).get());
        assertEquals(0xFF00FFFF, feature.setting("style6wavecolor").orElseThrow().value());
        assertEquals(true, feature.setting("style6firstperson").orElseThrow().value());
    }
}
