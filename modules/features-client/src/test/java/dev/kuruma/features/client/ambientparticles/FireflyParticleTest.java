package dev.kuruma.features.client.ambientparticles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
}
