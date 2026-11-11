package dev.kuruma.features.client.trails;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TrailTest {
    @Test
    void interpolatesBetweenEndpoints() {
        Trail trail = new Trail(
            0.0f, 0.0f, 0.0f,
            1.0f, 2.0f, 3.0f,
            0xFFFFFFFF,
            1.8f,
            1000L,
            System.currentTimeMillis()
        );

        assertEquals(0.5f, trail.interpolateX(0.5f), 1.0e-6f);
        assertEquals(1.0f, trail.interpolateY(0.5f), 1.0e-6f);
        assertEquals(1.5f, trail.interpolateZ(0.5f), 1.0e-6f);
        assertEquals(1.0f, trail.toX(), 1.0e-6f);
        assertEquals(2.0f, trail.toY(), 1.0e-6f);
        assertEquals(3.0f, trail.toZ(), 1.0e-6f);
    }

    @Test
    void expiresAfterLifetime() {
        long now = System.currentTimeMillis();
        Trail expired = new Trail(
            0.0f, 0.0f, 0.0f,
            0.0f, 0.0f, 0.0f,
            0xFFFFFFFF,
            1.8f,
            1L,
            now - 10L
        );
        Trail alive = new Trail(
            0.0f, 0.0f, 0.0f,
            0.0f, 0.0f, 0.0f,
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
        assertEquals(0xFFFF0000, dev.kuruma.render.PaletteColor.wave(
            new int[]{0xFFFF0000}, 1, 0L, 1.0f, 0
        ));
        assertEquals(0xFF7F007F, dev.kuruma.render.PaletteColor.mix(
            0xFFFF0000, 0xFF0000FF, 0.5f
        ));
        assertEquals(0x80FF0000, dev.kuruma.render.PaletteColor.multiplyAlpha(
            0xFFFF0000, 0.5f
        ));
    }
}
