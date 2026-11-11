package dev.kuruma.features.client.trails;

import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrailTest {
    @Test
    void interpolatesBetweenEndpoints() {
        Trail trail = new Trail(
            new Vec3(0.0, 0.0, 0.0),
            new Vec3(1.0, 2.0, 3.0),
            0xFFFFFFFF,
            1.8f,
            1000L,
            System.currentTimeMillis()
        );

        Vec3 midpoint = trail.interpolate(0.5f);
        assertEquals(0.5, midpoint.x, 1.0e-6);
        assertEquals(1.0, midpoint.y, 1.0e-6);
        assertEquals(1.5, midpoint.z, 1.0e-6);
        assertEquals(new Vec3(1.0, 2.0, 3.0), trail.to());
    }

    @Test
    void expiresAfterLifetime() {
        long now = System.currentTimeMillis();
        Trail expired = new Trail(
            Vec3.ZERO,
            Vec3.ZERO,
            0xFFFFFFFF,
            1.8f,
            1L,
            now - 10L
        );
        Trail alive = new Trail(
            Vec3.ZERO,
            Vec3.ZERO,
            0xFFFFFFFF,
            1.8f,
            10_000L,
            now
        );

        assertTrue(expired.expired(now));
        assertFalse(alive.expired(now));
        assertTrue(alive.alpha() > 0.99f);
    }

    @Test
    void colorAnimationMatchesSoup() {
        assertEquals(0xFFFF0000, dev.kuruma.features.client.render.PaletteColor.wave(
            new int[]{0xFFFF0000}, 1, 0L, 1.0f, 0
        ));
        assertEquals(0xFF7F007F, dev.kuruma.features.client.render.PaletteColor.mix(
            0xFFFF0000, 0xFF0000FF, 0.5f
        ));
        assertEquals(0x80FF0000, dev.kuruma.features.client.render.PaletteColor.multiplyAlpha(
            0xFFFF0000, 0.5f
        ));
    }
}
