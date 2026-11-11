package dev.kuruma.features.hud;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HudParticleGeometryTest {
    private static final float EPSILON = 1.0e-4f;

    @Test
    void cubeAtRestKeepsSoupCornersAndReusesTheBuffer() {
        float[] out = new float[HudParticleGeometry.CUBE_PROJECTION_LENGTH];

        assertSame(out, HudParticleGeometry.projectCube(2.0f, 0.0f, out));
        assertEquals(-1.0f, out[0], EPSILON);
        assertEquals(-1.0f, out[1], EPSILON);
        assertEquals(1.0f, out[2], EPSILON);
        assertEquals(-1.0f, out[3], EPSILON);
        assertEquals(1.0f, out[4], EPSILON);
        assertEquals(1.0f, out[5], EPSILON);
        assertEquals(-1.0f, out[14], EPSILON);
        assertEquals(1.0f, out[15], EPSILON);
    }

    @Test
    void pyramidAtRestUsesSoupVertices() {
        float[] out = new float[HudParticleGeometry.PYRAMID_PROJECTION_LENGTH];

        assertSame(out, HudParticleGeometry.projectPyramid(2.0f, 0.0f, out));
        assertEquals(0.0f, out[0], EPSILON);
        assertEquals(0.0f, out[1], EPSILON);
        assertEquals(-1.0f, out[2], EPSILON);
        assertEquals(-0.57735f, out[3], EPSILON);
        assertEquals(1.0f, out[4], EPSILON);
        assertEquals(-0.57735f, out[5], EPSILON);
        assertEquals(0.0f, out[6], EPSILON);
        assertEquals(1.1547f, out[7], EPSILON);
    }

    @Test
    void edgeTablesMatchSoupWireframes() {
        assertEquals(12, HudParticleGeometry.CUBE_EDGES.length);
        assertEquals(6, HudParticleGeometry.PYRAMID_EDGES.length);
        assertEquals(7, HudParticleGeometry.CUBE_EDGES[11][1]);
        assertEquals(2, HudParticleGeometry.PYRAMID_EDGES[5][1]);
    }

    @Test
    void undersizedBuffersAreRejected() {
        assertThrows(
            IllegalArgumentException.class,
            () -> HudParticleGeometry.projectCube(1.0f, 0.0f, new float[15])
        );
        assertThrows(
            IllegalArgumentException.class,
            () -> HudParticleGeometry.projectPyramid(1.0f, 0.0f, new float[7])
        );
    }
}
