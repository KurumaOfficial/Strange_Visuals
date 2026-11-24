package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Style4AmbientParticlesTest {

    @Test
    void cometsFadeInAndOutLongerThanTheOtherModes() {
        assertEquals(1f, Style4AmbientParticles.opacity(0.1f, false));
        assertEquals(0.4f, Style4AmbientParticles.opacity(0.1f, true));
        assertEquals(1f, Style4AmbientParticles.opacity(0.8f, false));
        assertEquals(0.5f, Style4AmbientParticles.opacity(0.8f, true), 1e-6f);
        assertEquals(0f, Style4AmbientParticles.opacity(1f, true));
    }
}
