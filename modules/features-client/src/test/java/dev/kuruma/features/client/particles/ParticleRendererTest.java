package dev.kuruma.features.client.particles;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ParticleRendererTest {
    @Test
    void cubeAndPyramidBloomUsesSoupFiveTimesSize() {
        assertEquals(5.0f, ParticleRenderer.bloomQuadSize(1.0f), 1.0e-6);
        assertEquals(20.0f, ParticleRenderer.bloomQuadSize(4.0f), 1.0e-6);
    }

    @Test
    void geometricModesUseLineGeometry() {
        assertFalse(ParticleMode.CUBE.textured());
        assertFalse(ParticleMode.PYRAMID.textured());
        assertFalse(ParticleMode.NETWORK.textured());
    }
}
