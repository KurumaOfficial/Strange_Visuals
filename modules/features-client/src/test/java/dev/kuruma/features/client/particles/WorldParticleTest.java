package dev.kuruma.features.client.particles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorldParticleTest {
    @Test
    void ambientLifetimeUsesSoupRandomRange() {
        WorldParticle particle = particle(ParticlePhysics.FLY, 0.0f, 1.0f);

        int maxAge = particle.maxAge();
        assertTrue(maxAge >= 100);
        assertTrue(maxAge <= 200);
        for (int tick = 0; tick < maxAge; tick++) {
            assertFalse(particle.update());
        }
        assertTrue(particle.update());
    }

    @Test
    void finiteLifetimeKeepsSoupTickCount() {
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
            2.0f,
            1.0f,
            0.0f
        );

        assertEquals(40, particle.maxAge());
    }

    @Test
    void baseMotionFollowsPhysics() {
        for (int index = 0; index < 32; index++) {
            WorldParticle fall = particle(ParticlePhysics.FALL, 0.0f, 1.0f);
            assertEquals(0.0f, fall.motionX());
            assertEquals(0.0f, fall.motionZ());
            assertTrue(fall.motionY() >= -0.2f);
            assertTrue(fall.motionY() <= -0.05f);

            WorldParticle emerge = particle(ParticlePhysics.EMERGE, 0.0f, 1.0f);
            assertTrue(emerge.motionX() >= -0.2f);
            assertTrue(emerge.motionX() <= 0.2f);
            assertTrue(emerge.motionY() >= 0.4f);
            assertTrue(emerge.motionY() <= 0.7f);
            assertTrue(emerge.motionZ() >= -0.2f);
            assertTrue(emerge.motionZ() <= 0.2f);

            WorldParticle fly = particle(ParticlePhysics.FLY, 0.0f, 1.0f);
            assertTrue(fly.motionX() >= -0.4f);
            assertTrue(fly.motionX() <= 0.4f);
            assertTrue(fly.motionY() >= -0.1f);
            assertTrue(fly.motionY() <= 0.1f);
            assertTrue(fly.motionZ() >= -0.4f);
            assertTrue(fly.motionZ() <= 0.4f);
        }
    }

    @Test
    void invisibleParticleFreezesThenAgesInTwentyTickChunks() {
        // The timed lifetime path adds a random 0-20 tick grace period, so its initial alpha can
        // stay clamped at 1 after the first invisible age step. The ambient path starts at
        // exactly maxAge and makes the chunked aging assertion deterministic.
        WorldParticle particle = particle(ParticlePhysics.FLY, 0.0f, 1.0f);
        particle.setVisible(false);
        float initialAlpha = particle.alpha();

        for (int tick = 0; tick < 19; tick++) {
            assertFalse(particle.update());
        }
        assertEquals(initialAlpha, particle.alpha());

        assertFalse(particle.update());
        assertTrue(particle.alpha() < initialAlpha);
    }

    private static WorldParticle particle(
        ParticlePhysics physics,
        float lifeTime,
        float scale
    ) {
        return new WorldParticle(
            0.0f,
            0.0f,
            0.0f,
            0xFFFFFFFF,
            0.0f,
            1.0f,
            0.0f,
            ParticleMode.STARS,
            physics,
            null,
            lifeTime,
            scale,
            0.0f,
            ParticleMotion.BASE
        );
    }
}
