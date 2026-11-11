package dev.kuruma.features.client.ambientparticles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FireflyParticleTest {
    @Test
    void customTrailInterpolatesFromNewestToOldest() {
        FireflyParticle firefly = new FireflyParticle(
            0.0f,
            0.0f,
            0.0f,
            0xFFFF0000,
            new int[]{0xFFFF0000, 0xFF0000FF},
            1.0f,
            20
        );

        assertEquals(0xFF0000FF, firefly.trailColor(0, 2, 1.0f));
        assertEquals(0xFF7F007F, firefly.trailColor(1, 2, 1.0f));
        assertEquals(0x7F7F007F, firefly.trailColor(1, 2, 0.5f));
        assertEquals(1.0f, firefly.alpha());
        assertTrue(firefly.trails().isEmpty());
    }

    @Test
    void singleColorUsesParticleColor() {
        FireflyParticle firefly = new FireflyParticle(
            0.0f,
            0.0f,
            0.0f,
            0xFF112233,
            null,
            1.0f,
            20
        );

        assertEquals(0x7F112233, firefly.trailColor(0, 1, 0.5f));
    }

    @Test
    void trailInterpolatesAndResetsForPoolReuse() {
        FireflyParticle.Trail trail = new FireflyParticle.Trail();
        trail.reset(0.0f, 0.0f, 0.0f, 10.0f, 20.0f, 30.0f, 2);

        assertEquals(5.0f, trail.interpolateX(0.5f), 1.0e-6f);
        assertEquals(10.0f, trail.interpolateY(0.5f), 1.0e-6f);
        assertEquals(15.0f, trail.interpolateZ(0.5f), 1.0e-6f);
        assertEquals(0.5f, trail.animation(0.5f), 1.0e-6f);

        assertFalse(trail.update());
        assertFalse(trail.update());
        assertTrue(trail.update());

        trail.reset(1.0f, 2.0f, 3.0f, 4.0f, 5.0f, 6.0f, 10);
        assertEquals(4.0f, trail.toX(), 1.0e-6f);
        assertEquals(5.0f, trail.toY(), 1.0e-6f);
        assertEquals(6.0f, trail.toZ(), 1.0e-6f);
        assertEquals(0.5f, trail.animation(0.5f), 1.0e-6f);
    }
}
