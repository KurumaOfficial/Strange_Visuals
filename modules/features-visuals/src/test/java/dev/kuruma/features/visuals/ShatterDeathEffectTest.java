package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.Setting;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class ShatterDeathEffectTest {

    @Test
    void shatterIsOptInAndUsesItsOwnSteppedSettings() {
        var feature = new KillEffectFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<KillEffectFeature.Variant>) feature.setting("variant").orElseThrow();
        var scale = (FloatSetting) feature.setting("shattersize").orElseThrow();
        var duration = (FloatSetting) feature.setting("shatterduration").orElseThrow();
        assertEquals(KillEffectFeature.Variant.SOUP, variant.value());
        assertFalse(scale.group().orElseThrow().isVisible());

        variant.set(KillEffectFeature.Variant.SHATTER);
        assertTrue(scale.group().orElseThrow().isVisible());
        assertFalse(feature.setting("strange").orElseThrow().isVisible());
        assertEquals(0xFFAFC6FF, feature.setting("shattercolor").orElseThrow().value());
        assertEquals(1.0f, scale.get());
        assertEquals(4.5f, duration.get());
        scale.set(1.078f);
        duration.set(9.0f);
        assertEquals(1.1f, scale.get());
        assertEquals(8.0f, duration.get());

        variant.set(KillEffectFeature.Variant.STRANGE);
        assertTrue(feature.setting("strange").orElseThrow().isVisible());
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
            for (int slot = 0; slot < ShatterDeathEffect.EFFECT_LIMIT; slot++) {
                mesh.add(Vec3.ZERO, new Vec3(slot * 3.0, 1.0, 2.0), 1.95f, 0.8f,
                    0.30f, 1.35f, slot, 0xFFAFC6FF);
            }
        });
    }
}
