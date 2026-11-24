package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class StrikeEffectsTest {

    @Test
    void impactAndShockShareTheirOwnSteppedSettings() {
        var feature = new HitParticlesFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<HitParticlesFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("strike").orElseThrow();
        var size = (FloatSetting) feature.setting("strikesize").orElseThrow();
        var duration = (FloatSetting) feature.setting("strikeduration").orElseThrow();
        assertEquals(HitParticlesFeature.Variant.SOUP, variant.value());
        assertFalse(group.isVisible());
        assertEquals(0xFFAFC6FF, feature.setting("strikecolor").orElseThrow().value());
        assertEquals(1.0f, size.get());
        assertEquals(0.5f, duration.get());

        variant.set(HitParticlesFeature.Variant.IMPACT);
        assertTrue(group.isVisible());
        variant.set(HitParticlesFeature.Variant.SHOCK);
        assertTrue(group.isVisible());
        variant.set(HitParticlesFeature.Variant.STRANGE_SLASH);
        assertFalse(group.isVisible());

        size.set(0.1f);
        duration.set(1.53f);
        assertEquals(0.3f, size.get());
        assertEquals(1.5f, duration.get());
        size.set(1.27f);
        assertEquals(1.25f, size.get(), 1.0e-6f);
    }

    @Test
    void theClockStepsAtMostFiftyMillisecondsAFrame() {
        var strikes = new StrikeEffects();
        assertEquals(0.0f, strikes.advance(1_000_000_000L));
        assertEquals(0.016f, strikes.advance(1_016_000_000L), 1.0e-6f);
        assertEquals(0.066f, strikes.advance(3_000_000_000L), 1.0e-6f);
    }

    @Test
    void aMarkStandsBackTowardsTheEyeWithAMinimumCharge() {
        var strikes = new StrikeEffects();
        strikes.advance(0L);
        strikes.add(Vec3.ZERO, new Vec3(0.0, 0.0, 2.0), 0.1f);
        assertEquals(1.7, strikes.z(0), 1.0e-6);
        assertEquals(0.0, strikes.x(0), 1.0e-6);
        assertEquals(0.35f, strikes.force(0));
        assertEquals(0.0f, strikes.age(0, 0.5f));
        strikes.advance(40_000_000L);
        assertEquals(0.08f, strikes.age(0, 0.5f), 1.0e-6f);
        assertTrue(strikes.age(1, 0.5f) < 0.0f);

        strikes.add(Vec3.ZERO, Vec3.ZERO, 0.9f);
        assertEquals(-0.3, strikes.z(1), 1.0e-6);
        assertEquals(0.9f, strikes.force(1));
    }

    @Test
    void theNinthMarkReplacesTheOldest() {
        var strikes = new StrikeEffects();
        strikes.advance(0L);
        for (int i = 0; i <= StrikeEffects.POOL; i++) {
            strikes.add(Vec3.ZERO, new Vec3(i, 0.0, 1.0), 1.0f);
        }
        assertTrue(strikes.x(0) > 7.0);
        strikes.clear();
        assertTrue(strikes.age(0, 0.5f) < 0.0f);
    }

    @Test
    void glowColoursRoundAsTheReferenceDoes() {
        assertEquals(0x73AFC6FF, GlowMesh.argb(0xAFC6FF, 0.45f));
        assertEquals(0xFFFFFFFF, GlowMesh.argb(0xFFFFFF, 2.0f));
        assertEquals(0x00123456, GlowMesh.argb(0x123456, -1.0f));
        assertEquals(0xDBE5FF, GlowMesh.lift(0xAFC6FF, 0.55f) & 0xFFFFFF);
        assertEquals(0x8C9ECC, GlowMesh.deepen(0xAFC6FF, 0.2f));
        assertEquals(0.5f, GlowMesh.smoothstep(0.0f, 1.0f, 0.5f));
        float first = GlowMesh.noise(1);
        assertTrue(first >= 0.0f && first <= 1.0f);
        assertEquals(first, ShatterGeometry.noise(1));
    }
}
