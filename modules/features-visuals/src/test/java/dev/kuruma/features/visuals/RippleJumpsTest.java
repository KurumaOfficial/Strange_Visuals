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
    void frostIsTheSixthModeWithItsOwnSizeDurationAndColour() {
        assertEquals(java.util.List.of("CIRCLE", "PARTICLES", "CIRCLE_AND_PARTICLES", "BLOCK_WAVE", "SHADER_WAVE", "FROST", "LOTUS"),
            java.util.Arrays.stream(RippleJumps.Mode.values()).map(Enum::name).toList());
        JumpCirclesFeature feature = new JumpCirclesFeature();
        ((EnumSetting<JumpCirclesFeature.Variant>) feature.setting("variant").orElseThrow()).set(JumpCirclesFeature.Variant.STYLE6);
        var mode = (EnumSetting<RippleJumps.Mode>) feature.setting("style6mode").orElseThrow();
        var size = (FloatSetting) feature.setting("style6frostsize").orElseThrow();
        var duration = (FloatSetting) feature.setting("style6frostduration").orElseThrow();
        var color = feature.setting("style6frostcolor").orElseThrow();
        assertFalse(size.isVisible());
        assertFalse(duration.isVisible());
        assertFalse(color.isVisible());
        mode.set(RippleJumps.Mode.FROST);
        assertTrue(size.isVisible());
        assertTrue(duration.isVisible());
        assertTrue(color.isVisible());
        assertFalse(feature.setting("style6radius").orElseThrow().isVisible());
        assertEquals(1.0f, size.get());
        assertEquals(2.5f, duration.get());
        assertEquals(RippleJumps.FROST_COLOR, color.value());
        assertEquals(true, feature.setting("style6firstperson").orElseThrow().isVisible());
    }

    @Test
    @SuppressWarnings("unchecked")
    void lotusHasItsOwnSizeDurationAndColourShownOnlyInThatMode() {
        JumpCirclesFeature feature = new JumpCirclesFeature();
        ((EnumSetting<JumpCirclesFeature.Variant>) feature.setting("variant").orElseThrow()).set(JumpCirclesFeature.Variant.STYLE6);
        var mode = (EnumSetting<RippleJumps.Mode>) feature.setting("style6mode").orElseThrow();
        var size = (FloatSetting) feature.setting("style6lotussize").orElseThrow();
        var duration = (FloatSetting) feature.setting("style6lotusduration").orElseThrow();
        var color = feature.setting("style6lotuscolor").orElseThrow();
        assertFalse(size.isVisible());
        assertFalse(color.isVisible());
        mode.set(RippleJumps.Mode.LOTUS);
        assertTrue(size.isVisible());
        assertTrue(duration.isVisible());
        assertTrue(color.isVisible());
        assertFalse(feature.setting("style6frostsize").orElseThrow().isVisible());
        assertEquals(1.0f, size.get());
        assertEquals(3.0f, duration.get());
        assertEquals(RippleJumps.LOTUS_COLOR, color.value());
    }

    @Test
    void aFrostPrintsLifeRunsFromZeroToOneOverItsDuration() {
        assertEquals(0.0f, RippleJumps.frostProgress(0L, 2.5f), 0.0f);
        assertEquals(0.0f, RippleJumps.frostProgress(-5L, 2.5f), 0.0f);
        assertEquals(0.5f, RippleJumps.frostProgress(1250L, 2.5f), 1e-6f);
        assertEquals(1.0f, RippleJumps.frostProgress(2500L, 2.5f), 0.0f);
        assertEquals(1.0f, RippleJumps.frostProgress(9000L, 2.5f), 0.0f);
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
        assertFalse(feature.setting("style6shaderwidth").orElseThrow().isVisible());
        mode.set(RippleJumps.Mode.SHADER_WAVE);
        assertTrue(feature.setting("style6shaderwidth").orElseThrow().isVisible());
        assertFalse(feature.setting("style6waveradius").orElseThrow().isVisible());
        assertEquals(18.0f, feature.setting("style6shaderspeed").orElseThrow().value());
        assertEquals(24.0f, feature.setting("style6shaderradius").orElseThrow().value());
        assertEquals(1.0f, feature.setting("style6shaderamplitude").orElseThrow().value());
        assertEquals(2.5f, feature.setting("style6shaderwidth").orElseThrow().value());
        assertEquals(1.4f, feature.setting("style6shaderlifetime").orElseThrow().value());
    }

    @Test
    void shaderCrestBuildsThenFadesAcrossTimeAndDistance() {
        assertEquals(0.0f, JumpDistortion.envelope(0.0f, 1.0f, 0.0f), 1e-6f);
        assertEquals(0.5f, JumpDistortion.envelope(0.03f, 1.0f, 0.0f), 1e-6f);
        assertEquals(1.0f, JumpDistortion.envelope(0.1f, 1.0f, 0.45f), 1e-6f);
        assertEquals(1.0f / 32.0f, JumpDistortion.envelope(1.0f, 1.0f, 0.45f), 1e-6f);
        assertEquals(1.0f / 64.0f, JumpDistortion.envelope(0.1f, 1.0f, 1.3f), 1e-6f);
        assertEquals(4.8f, JumpDistortion.retention(1.0f, 8.0f, 3.5f), 1e-6f);
    }
}
