package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.EnumSetting;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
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
        var shape = (EnumSetting<WalkTrail.Shape>) feature.setting("style6trailtype").orElseThrow();
        assertEquals(WalkTrail.Shape.SOLID, shape.value());
        assertTrue(feature.setting("style6length").orElseThrow().isVisible());
        assertFalse(feature.setting("style6ribbonsize").orElseThrow().isVisible());
        shape.set(WalkTrail.Shape.RIBBONS);
        assertFalse(feature.setting("style6length").orElseThrow().isVisible());
        assertEquals(0.7f, feature.setting("style6ribbonduration").orElseThrow().value());
        assertEquals(0.35f, feature.setting("style6ribbonsize").orElseThrow().value());
        assertEquals(40.0f, feature.setting("style6ribbonglow").orElseThrow().value());
        assertTrue(feature.setting("style6ribbonsize").orElseThrow().isVisible());
        mode.set(WalkTrail.Mode.PARTICLES);
        assertFalse(shape.isVisible());
        assertFalse(feature.setting("style6ribbonsize").orElseThrow().isVisible());
        mode.set(WalkTrail.Mode.TRAIL_AND_PARTICLES);
        assertTrue(feature.setting("style6particlecount").orElseThrow().isVisible());
        assertEquals(TexturedParticles.Texture.FLARE, feature.setting("style6particletexture").orElseThrow().value());
        assertEquals(TexturedParticles.Motion.NO_COLLISION, feature.setting("style6particlemotion").orElseThrow().value());
        assertEquals(true, feature.setting("style6particlegradient").orElseThrow().value());
        assertEquals(0xFFFF0088, feature.setting("style6particleendcolor").orElseThrow().value());
    }

    @Test
    void ribbonSamplesMovementAndDiscardsThePathAfterTeleporting() {
        var ribbon = new TrailRibbons();
        ribbon.record(new Vec3(2.0, 4.0, 6.0), 20_000_000L);
        ribbon.record(new Vec3(4.0, 8.0, 10.0), 60_000_000L);
        var sampled = new Vector3d();
        ribbon.sample(40_000_000L, sampled);
        assertEquals(new Vector3d(3.0, 6.0, 8.0), sampled);

        ribbon.record(new Vec3(20.0, 80.0, 90.0), 100_000_000L);
        ribbon.sample(40_000_000L, sampled);
        assertEquals(new Vector3d(20.0, 80.0, 90.0), sampled);
    }

    @Test
    void ribbonsFadeInWithMovementAndFadeOutAtRest() {
        assertEquals(0.5f, TrailRibbons.nextVisibility(0.0f, 1.0, 0.09f), 1.0e-6f);
        assertEquals(0.8f, TrailRibbons.nextVisibility(1.0f, 0.0, 0.09f), 1.0e-6f);
        assertEquals(1.0f, TrailRibbons.nextVisibility(0.96f, 1.0, 1.0f), 1.0e-6f);
    }

    @Test
    void dashesAreTwoTicksOnAndTwoOff() {
        assertTrue(WalkTrail.dash(0L));
        assertTrue(WalkTrail.dash(1L));
        assertFalse(WalkTrail.dash(2L));
        assertFalse(WalkTrail.dash(3L));
        assertTrue(WalkTrail.dash(4L));
    }

    @Test
    void aFadingBandIsFullWhenFreshAndGoneAtItsLifetime() {
        assertEquals(1.0f, WalkTrail.fadeAlpha(0.0, 1.2f), 1e-6f);
        assertEquals(0.25f, WalkTrail.fadeAlpha(0.6, 1.2f), 1e-6f);
        assertEquals(0.0f, WalkTrail.fadeAlpha(1.2, 1.2f), 1e-6f);
        assertEquals(0.0f, WalkTrail.fadeAlpha(5.0, 1.2f), 1e-6f);
    }

    @Test
    void theTrailShapesFollowTheReferenceOrder() {
        assertEquals(java.util.List.of("SOLID", "DASHED", "FADING", "RIBBONS", "ECHO"),
            java.util.Arrays.stream(WalkTrail.Shape.values()).map(Enum::name).toList());
    }
}
