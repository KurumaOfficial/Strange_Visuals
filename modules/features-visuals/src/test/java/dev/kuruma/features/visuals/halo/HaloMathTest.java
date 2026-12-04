package dev.kuruma.features.visuals.halo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The sprite halo's places and the torus halo's grid and light. */
final class HaloMathTest {

    @Test
    void theOuterRingSitsOnItsRadiusAndTheInnerOneIsSmallerAndFainter() {
        double[] out = new double[HaloSprites.LENGTH];
        for (int i = 0; i < 12; i++) {
            HaloSprites.place(false, i, 12, 3.0, 0.78f, 0.3f, out);
            assertEquals(0.78, Math.hypot(out[HaloSprites.X], out[HaloSprites.Z]), 0.031);
            assertTrue(out[HaloSprites.SIZE] >= 0.3 * 0.82 && out[HaloSprites.SIZE] <= 0.3 + 1.0e-9);
            assertTrue(out[HaloSprites.ALPHA] >= 0.7 && out[HaloSprites.ALPHA] <= 1.0 + 1.0e-9);
            assertTrue(Math.abs(out[HaloSprites.Y]) < 0.04);
        }
        assertEquals(6, HaloSprites.innerCount(12));
        assertEquals(4, HaloSprites.innerCount(6), "never fewer than four");
        for (int i = 0; i < 6; i++) {
            HaloSprites.place(true, i, 6, 3.0, 0.78f, 0.3f, out);
            assertEquals(0.78 * 0.62, Math.hypot(out[HaloSprites.X], out[HaloSprites.Z]), 1.0e-6);
            assertEquals(0.3 * 0.64, out[HaloSprites.SIZE], 1.0e-6);
            assertEquals(0.44, out[HaloSprites.ALPHA], 1.0e-9);
            assertTrue(out[HaloSprites.Y] > 0.03 && out[HaloSprites.Y] < 0.1, "a little above the outer ring: " + out[HaloSprites.Y]);
        }
    }

    @Test
    void theRingsTurnOppositeWaysAndSpritesAreSpreadEvenly() {
        double[] a = new double[HaloSprites.LENGTH];
        double[] b = new double[HaloSprites.LENGTH];
        HaloSprites.place(false, 0, 12, 0.0, 1.0f, 0.3f, a);
        HaloSprites.place(false, 0, 12, 0.1, 1.0f, 0.3f, b);
        double outerTurn = Math.atan2(b[HaloSprites.Z], b[HaloSprites.X]) - Math.atan2(a[HaloSprites.Z], a[HaloSprites.X]);
        HaloSprites.place(true, 0, 6, 0.0, 1.0f, 0.3f, a);
        HaloSprites.place(true, 0, 6, 0.1, 1.0f, 0.3f, b);
        double innerTurn = Math.atan2(b[HaloSprites.Z], b[HaloSprites.X]) - Math.atan2(a[HaloSprites.Z], a[HaloSprites.X]);
        assertTrue(outerTurn > 0.09 && innerTurn < -0.07, outerTurn + " " + innerTurn);
        HaloSprites.place(false, 3, 12, 0.0, 1.0f, 0.3f, a);
        assertEquals(Math.PI / 2, Math.atan2(a[HaloSprites.Z], a[HaloSprites.X]), 0.05, "a quarter of the way round");
    }

    @Test
    void theGridIsCoarserAtADistance() {
        int[] level = new int[3];
        HaloTorus.level(HaloTorus.Quality.MEDIUM, 3.0, level);
        assertEquals(96, level[0]);
        assertEquals(24, level[1]);
        assertEquals(2, level[2]);
        HaloTorus.level(HaloTorus.Quality.ULTRA, 20.0, level);
        assertEquals(88, level[0]);
        assertEquals(19, level[1]);
        assertEquals(1, level[2], "one glow ring from 12 blocks");
        HaloTorus.level(HaloTorus.Quality.ULTRA, 40.0, level);
        assertEquals(32, level[0]);
        assertEquals(10, level[1]);
        assertEquals(0, level[2], "no glow from 32 blocks");
        HaloTorus.level(HaloTorus.Quality.LOW, 20.0, level);
        assertEquals(35, level[0]);
        assertEquals(10, level[1], "never fewer than ten round the tube");
    }

    @Test
    void theTorusNodesLieOnTheTubeAndTheLightStaysInRange() {
        var torus = new HaloTorus();
        torus.ensure(96, 24);
        assertEquals(96, torus.major());
        assertEquals(24, torus.minor());
        torus.shade(0.0f, 0.0f, 1.0f, 0.3f, 0.9f, 0.2f);
        float lowest = 1.0f;
        float highest = 0.0f;
        for (int i = 0; i < 96; i++) {
            for (int j = 0; j < 24; j++) {
                float x = torus.x(i, j, 0.36f, 0.03f);
                float y = torus.y(j, 0.03f);
                float z = torus.z(i, j, 0.36f, 0.03f);
                double fromCentre = Math.hypot(Math.hypot(x, z) - 0.36, y);
                assertEquals(0.03, fromCentre, 1.0e-5, "on the tube's surface");
                float light = torus.brightness(i, j);
                assertTrue(light >= 0.0f && light <= 1.0f);
                lowest = Math.min(lowest, light);
                highest = Math.max(highest, light);
            }
        }
        assertTrue(highest - lowest > 0.3f, "the tube is shaded: " + lowest + " to " + highest);
        assertEquals(torus.brightness(0, 0), torus.brightness(96, 24), 0.0f, "the grid wraps round");
        assertEquals(torus.x(0, 0, 0.36f, 0.03f), torus.x(96, 24, 0.36f, 0.03f), 1.0e-6f);
    }

    @Test
    void theTorusFacingTheLightIsBrighterThanTheOneTurnedAway() {
        var torus = new HaloTorus();
        torus.ensure(32, 12);
        torus.shade(0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f);
        // Node 0 round the tube is the outer rim (normal +X); a quarter turn is the top (normal +Y).
        assertTrue(torus.brightness(0, 3) > torus.brightness(0, 9), "top is lit, underside is not");
    }
}
