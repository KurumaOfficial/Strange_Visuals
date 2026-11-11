package dev.kuruma.features.client.ambientparticles;

import dev.kuruma.features.client.particles.ParticleMode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AmbientParticleModeTest {
    @Test
    void mirrorsSoupModeList() {
        assertEquals(19, AmbientParticleMode.values().length);
        assertEquals(AmbientParticleMode.STARS, AmbientParticleMode.values()[0]);
        assertEquals(AmbientParticleMode.FIREFLY, AmbientParticleMode.values()[15]);
        assertEquals(AmbientParticleMode.NETWORK, AmbientParticleMode.values()[16]);
        assertEquals(AmbientParticleMode.CUBE, AmbientParticleMode.values()[17]);
        assertEquals(AmbientParticleMode.PYRAMID, AmbientParticleMode.values()[18]);
    }

    @Test
    void classifiesStandardGeometricAndFireflyModes() {
        assertTrue(AmbientParticleMode.STARS.standard());
        assertFalse(AmbientParticleMode.STARS.geometric());
        assertEquals(ParticleMode.STARS, AmbientParticleMode.STARS.particleMode());

        assertTrue(AmbientParticleMode.CUBE.standard());
        assertTrue(AmbientParticleMode.CUBE.geometric());
        assertEquals(ParticleMode.CUBE, AmbientParticleMode.CUBE.particleMode());

        assertFalse(AmbientParticleMode.FIREFLY.standard());
        assertTrue(AmbientParticleMode.FIREFLY.firefly());
        assertNull(AmbientParticleMode.FIREFLY.particleMode());
        assertEquals(
            "setting.particles.mode.firefly.name",
            AmbientParticleMode.FIREFLY.translationKey()
        );

        assertTrue(AmbientParticleMode.NETWORK.network());
        assertEquals(
            "setting.particles.mode.network.name",
            AmbientParticleMode.NETWORK.translationKey()
        );
        assertEquals(ParticleMode.LEGACY_LOGO, AmbientParticleMode.LEGACY_LOGO.particleMode());
        assertEquals(
            "setting.particles.mode.legacy_logo.name",
            AmbientParticleMode.LEGACY_LOGO.translationKey()
        );
    }
}
