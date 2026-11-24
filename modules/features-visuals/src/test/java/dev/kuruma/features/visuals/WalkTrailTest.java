package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import org.junit.jupiter.api.Test;

/** The sixth style's trail against the reference's fade and settings. */
final class WalkTrailTest {

    @Test
    void theNewestPointIsWholeAndOlderOnesFadeBack() {
        assertEquals(200, WalkTrail.alphaAt(8, 8, 0.5f, 200));
        assertEquals(0, WalkTrail.alphaAt(0, 8, 0.5f, 200));
        assertEquals((int) (200 * (3 - 0.5f) / 7.0f), WalkTrail.alphaAt(3, 8, 0.5f, 200));
        assertEquals(200, WalkTrail.alphaAt(7, 8, 0.0f, 200));
        assertEquals(255, WalkTrail.alphaAt(1, 1, 0.3f, 255));
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSixthStyleSettingsFollowTheReference() {
        TrailsFeature feature = new TrailsFeature();
        var variant = (EnumSetting<TrailsFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style6").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(TrailsFeature.Variant.STYLE6);
        assertTrue(group.isVisible());
        var mode = (EnumSetting<WalkTrail.Mode>) feature.setting("style6mode").orElseThrow();
        assertEquals(WalkTrail.Mode.TRAIL, mode.value());
        assertEquals(false, feature.setting("style6firstperson").orElseThrow().value());
        assertEquals(8.0f, feature.setting("style6length").orElseThrow().value());
        assertEquals(0xFF00FF88, feature.setting("style6color").orElseThrow().value());
        assertFalse(feature.setting("style6particlecount").orElseThrow().isVisible());
        mode.set(WalkTrail.Mode.TRAIL_AND_PARTICLES);
        assertTrue(feature.setting("style6particlecount").orElseThrow().isVisible());
        assertEquals(TexturedParticles.Texture.FLARE, feature.setting("style6particletexture").orElseThrow().value());
        assertEquals(TexturedParticles.Motion.NO_COLLISION, feature.setting("style6particlemotion").orElseThrow().value());
        assertEquals(true, feature.setting("style6particlegradient").orElseThrow().value());
        assertEquals(0xFFFF0088, feature.setting("style6particleendcolor").orElseThrow().value());
    }
}
