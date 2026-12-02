package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The spheres' places follow the reference's formulas at known moments. */
class OrbitSpheresTest {

    private static final OrbitSpheres.Params P = new OrbitSpheres.Params(0.42f, 0.05f, 1.85f, 0.0f, 1.25f, 0.22f, 2.4f,
        0.12f, 0.0f, 0.0f);

    private static double[] at(OrbitSpheres.Mode mode, int index, float seconds) {
        double[] out = new double[4];
        OrbitSpheres.place(mode, index, seconds, 10, 64, -3, 0, 1.8f, P, out);
        return out;
    }

    @Test
    void staticSpheresStandOneThirdOfATurnApartAtWaistHeight() {
        // Body yaw 0: the offsets are 180, -90 and 360 degrees, so the three stand at -x, -z and +x of the player.
        double[] a = at(OrbitSpheres.Mode.STATIC, 0, 0);
        double[] b = at(OrbitSpheres.Mode.STATIC, 1, 0);
        double[] c = at(OrbitSpheres.Mode.STATIC, 2, 0);
        assertEquals(10 - 0.42, a[0], 1e-6);
        assertEquals(-3, a[2], 1e-6);
        assertEquals(10, b[0], 1e-6);
        assertEquals(-3 - 0.42, b[2], 1e-6);
        assertEquals(10 + 0.42, c[0], 1e-6);
        assertEquals(-3, c[2], 1e-6);
        // Waist height 64 + 0.9 + 0.05, bobbing by at most 0.102.
        for (double[] sphere : new double[][] {a, b, c}) {
            assertEquals(64.95, sphere[1], 0.11);
            assertEquals(1.0, sphere[3], 0);
        }
    }

    @Test
    void orbitingSpheresStayOnTheirCircleAndMove() {
        double[] early = at(OrbitSpheres.Mode.ORBIT, 0, 1.0f);
        double[] later = at(OrbitSpheres.Mode.ORBIT, 0, 1.5f);
        assertEquals(0.42, Math.hypot(early[0] - 10, early[2] + 3), 1e-6);
        assertEquals(0.42, Math.hypot(later[0] - 10, later[2] + 3), 1e-6);
        assertTrue(Math.abs(early[0] - later[0]) + Math.abs(early[2] - later[2]) > 0.1);
    }

    @Test
    void spiralSpheresRiseAndFallThroughTheColumnAndFadeAtItsEnds() {
        double top = 64 + 1.8 + 0.05 + 1.25;
        double bottom = 64 + 0.05 - 1.25;
        boolean faded = false;
        for (float t = 0; t < 12; t += 0.07f) {
            double[] s = at(OrbitSpheres.Mode.SPIRAL, 0, t);
            assertTrue(s[1] <= top + 1e-6 && s[1] >= bottom - 1e-6, "y " + s[1]);
            if (s[3] < 0.05f) {
                faded = true;
            }
        }
        assertTrue(faded);
        assertEquals(0, OrbitSpheres.spiralFade(0), 0);
        assertEquals(0, OrbitSpheres.spiralFade(1), 0);
        assertEquals(1, OrbitSpheres.spiralFade(0.5f), 0);
    }

    @Test
    void theSecondSpiralHasSixSpheresWithTheLastThreeOnTheFarSide() {
        assertEquals(3, OrbitSpheres.count(OrbitSpheres.Mode.WAVES));
        assertEquals(6, OrbitSpheres.count(OrbitSpheres.Mode.SPIRAL_V2));
        double[] near = at(OrbitSpheres.Mode.SPIRAL_V2, 0, 2.0f);
        double[] far = at(OrbitSpheres.Mode.SPIRAL_V2, 3, 2.0f);
        // The same height (same progress), opposite sides of the centre.
        assertEquals(near[1], far[1], 1e-9);
        assertEquals(near[0] - 10, -(far[0] - 10), 1e-6);
        assertEquals(near[2] + 3, -(far[2] + 3), 1e-6);
    }

    @Test
    void wavesRideAboveTheHeadWithinTheirAmplitude() {
        double head = 64 + 1.8 + 0.05;
        for (float t = 0; t < 6; t += 0.1f) {
            double[] s = at(OrbitSpheres.Mode.WAVES, 1, t);
            assertEquals(head, s[1], 0.22 + 0.11);
        }
    }

    @Test
    void sideAndForwardOffsetsAreRelativeToTheBody() {
        OrbitSpheres.Params moved = new OrbitSpheres.Params(0.42f, 0.05f, 1.85f, 0.0f, 1.25f, 0.22f, 2.4f, 0.12f, 1.0f, 2.0f);
        double[] out = new double[4];
        double[] base = new double[4];
        // Yaw 90: forward is -x (-sin 90), right is (cos 90, -(-1)) -> (0, +z)... the vectors are (fz, -fx) = (0, 1).
        OrbitSpheres.place(OrbitSpheres.Mode.STATIC, 2, 0, 0, 0, 0, 90, 1.8f, moved, out);
        OrbitSpheres.place(OrbitSpheres.Mode.STATIC, 2, 0, 0, 0, 0, 90, 1.8f, P, base);
        assertEquals(-2.0, out[0] - base[0], 1e-6);
        assertEquals(1.0, out[2] - base[2], 1e-6);
    }

    @Test
    void shadingDarkensTheEdgeAndKeepsAlpha() {
        int face = OrbitSpheres.shade(0, 0, 1, 0, 0, 1, 0xC8FFC864);
        int edge = OrbitSpheres.shade(1, 0, 0, 0, 0, 1, 0xC8FFC864);
        assertEquals(0xC8, face >>> 24);
        assertEquals(0xC8, edge >>> 24);
        assertEquals(0xFF, face >> 16 & 0xFF);
        assertEquals((int) (0xFF * 0.62), edge >> 16 & 0xFF, 1);
    }

    @Test
    void trailsFadeAndTheFieryOneHeatsUp() {
        float[] plain = new float[4];
        float[] fire = new float[4];
        OrbitSpheres.trailColor(0xFF6496FF, 0, 10, 1.0f, false, plain);
        OrbitSpheres.trailColor(0xFF6496FF, 0, 10, 1.0f, true, fire);
        assertEquals(0.6f, plain[3], 1e-5);
        assertTrue(fire[3] > plain[3] && fire[0] > plain[0] && fire[2] < 1.0f);
        float[] tail = new float[4];
        OrbitSpheres.trailColor(0xFF6496FF, 9, 10, 1.0f, false, tail);
        assertEquals(0, tail[3], 1e-6);
        assertTrue(OrbitSpheres.trailSize(0.12f, 0, 10) > OrbitSpheres.trailSize(0.12f, 9, 10));
    }
}
