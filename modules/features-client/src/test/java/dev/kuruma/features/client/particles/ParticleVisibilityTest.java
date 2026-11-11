package dev.kuruma.features.client.particles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ParticleVisibilityTest {
    @Test
    void missingFrustumKeepsParticleVisible() {
        assertTrue(ParticleVisibility.isVisible(null, 0.0f, 0.0f, 0.0f, 1.0f));
    }

    @Test
    void particleVisibilityCanBeToggled() {
        WorldParticle particle = new WorldParticle(
            0.0f,
            0.0f,
            0.0f,
            0xFFFFFFFF,
            0.0f,
            1.0f,
            0.0f,
            ParticleMode.STARS,
            ParticlePhysics.FLY,
            null,
            0.0f,
            1.0f,
            0.0f
        );

        assertTrue(particle.visible());
        particle.setVisible(false);
        assertFalse(particle.visible());
    }
}
