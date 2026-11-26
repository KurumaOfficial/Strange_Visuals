package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class DeathBurstsTest {

    @Test
    void shatterIsOptInAndUsesItsOwnSteppedSettings() {
        var feature = new KillEffectFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<KillEffectFeature.Variant>) feature.setting("variant").orElseThrow();
        var scale = (FloatSetting) feature.setting("shattersize").orElseThrow();
        var duration = (FloatSetting) feature.setting("shatterduration").orElseThrow();
        assertEquals(KillEffectFeature.Variant.STYLE1, variant.value());
        assertFalse(scale.group().orElseThrow().isVisible());

        variant.set(KillEffectFeature.Variant.SHATTER);
        assertTrue(scale.group().orElseThrow().isVisible());
        assertFalse(feature.setting("style2").orElseThrow().isVisible());
        assertEquals(0xFFAFC6FF, feature.setting("shattercolor").orElseThrow().value());
        assertEquals(1.0f, scale.get());
        assertEquals(4.5f, duration.get());
        scale.set(1.078f);
        duration.set(9.0f);
        assertEquals(1.1f, scale.get());
        assertEquals(8.0f, duration.get());

        variant.set(KillEffectFeature.Variant.STYLE2);
        assertTrue(feature.setting("style2").orElseThrow().isVisible());
        assertFalse(scale.group().orElseThrow().isVisible());
    }

    @Test
    void cracksAndBurstOverlapAtTheEndOfTheFrozenPose() {
        assertEquals(1.0f, ShatterGeometry.hold(0.16f));
        assertEquals(0.5f, ShatterGeometry.hold(0.24f), 1.0e-6f);
        assertEquals(0.0f, ShatterGeometry.burstProgress(0.28f));
        assertTrue(ShatterGeometry.hold(0.30f) > 0.02f);
        assertTrue(ShatterGeometry.burstProgress(0.30f) > 0.0f);
        assertEquals(0.0f, ShatterGeometry.hold(0.32f));
        assertEquals(1.0f, ShatterGeometry.burstProgress(1.0f));
    }

    @Test
    void allFourEffectsFitWhileCracksShardsSparksAndRingsOverlap() {
        var mesh = new ShatterGeometry();
        assertDoesNotThrow(() -> {
            for (int slot = 0; slot < DeathBursts.EFFECT_LIMIT; slot++) {
                mesh.add(Vec3.ZERO, new Vec3(slot * 3.0, 1.0, 2.0), 1.95f, 0.8f,
                    0.30f, 1.35f, slot, 0xFFAFC6FF);
            }
        });
    }

    @Test
    void soulPortalAndTornadoShareTheGroupOfShatter() {
        var feature = new KillEffectFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<KillEffectFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("shatter").orElseThrow();
        for (var style : new KillEffectFeature.Variant[] {KillEffectFeature.Variant.SOUL, KillEffectFeature.Variant.PORTAL,
            KillEffectFeature.Variant.TORNADO, KillEffectFeature.Variant.SHATTER}) {
            variant.set(style);
            assertTrue(group.isVisible(), style.name());
            assertFalse(feature.setting("style2").orElseThrow().isVisible());
        }
        variant.set(KillEffectFeature.Variant.STYLE1);
        assertFalse(group.isVisible());
    }

    @Test
    void theSoulRisesSwellsAndFadesOnTheReferenceCurves() {
        assertEquals(0.85f * 1.8f, SoulGeometry.climb(1.8f, 0.0f), 1.0e-6f);
        assertEquals(1.8f * 0.85f + (1.8f * 2.0f + 4.5f), SoulGeometry.climb(1.8f, 1.0f), 1.0e-5f);
        assertEquals(1.0f, SoulGeometry.bodyScale(0.0f));
        assertEquals(1.14f, SoulGeometry.bodyScale(0.5f), 1.0e-6f);
        assertEquals(0.19f, SoulGeometry.bodyScale(1.0f), 1.0e-6f);
        assertEquals(0.0f, SoulGeometry.presence(0.0f));
        assertEquals(1.0f, SoulGeometry.presence(0.2f));
        assertEquals(1.0f, SoulGeometry.presence(0.6f));
        assertEquals(0.0f, SoulGeometry.presence(1.0f));
        assertEquals(0.0f, FeatherWings.profile(0.0f), 1.0e-6f);
        assertTrue(FeatherWings.profile(0.4f) > 0.9f);
        assertEquals(0.0f, FeatherWings.profile(1.0f), 1.0e-3f);
    }

    @Test
    void echoesFollowTheOpeningSoundsAfterTheReferenceDelays() {
        assertEquals(140_000_000L, DeathBursts.Style.SHATTER.echoNanos);
        assertEquals(600_000_000L, DeathBursts.Style.SOUL.echoNanos);
        assertEquals(320_000_000L, DeathBursts.Style.PORTAL.echoNanos);
        assertEquals(450_000_000L, DeathBursts.Style.TORNADO.echoNanos);
        assertTrue(DeathBursts.Style.PORTAL.lens());
        assertTrue(DeathBursts.Style.TORNADO.lens());
        assertFalse(DeathBursts.Style.SOUL.lens());
    }

    @Test
    void fourSoulsFitTheirMesh() {
        var soul = new SoulGeometry();
        assertDoesNotThrow(() -> {
            for (int slot = 0; slot < DeathBursts.EFFECT_LIMIT; slot++) {
                soul.add(Vec3.ZERO, new Vec3(slot * 3.0, 1.0, 4.0), 30.0f, 1.8f, 0.72f, 0.5f, 12.5f, slot, 0xAFC6FF, 1.0f);
            }
        });
    }
}
