package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Style4ParticlesTest {

    @Test
    void starFadesInAndStartsFadingOutLaterAtHigherSpeed() {
        assertEquals(0f, Style4Particles.opacity(0f, 1f));
        assertEquals(0.5f, Style4Particles.opacity(0.075f, 1f));
        assertEquals(1f, Style4Particles.opacity(0.5f, 1f));
        assertEquals(0.5f, Style4Particles.opacity(0.85f, 1f), 1.0e-6f);
        assertEquals(1f, Style4Particles.opacity(0.85f, 2f), 1.0e-6f);
        assertEquals(0f, Style4Particles.opacity(1f, 2f));
    }
}
