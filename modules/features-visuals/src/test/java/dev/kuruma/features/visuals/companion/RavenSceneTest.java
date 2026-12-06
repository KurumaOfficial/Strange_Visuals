package dev.kuruma.features.visuals.companion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The raven's scene, as arithmetic over time (ADR-0483). */
final class RavenSceneTest {

    private final double[] at = new double[5];

    @Test
    void itPlaysOnceForItsLengthAndAPressWhilePlayingDoesNotRestartIt() {
        RavenScene scene = new RavenScene();
        assertFalse(scene.active(0L));
        scene.start(1000L);
        assertEquals(0L, scene.elapsed(1000L));
        scene.start(3000L);
        assertEquals(2000L, scene.elapsed(3000L), "the second press is ignored");
        assertFalse(scene.active(1000L + RavenScene.LENGTH));
        assertEquals(-1L, scene.elapsed(1000L + RavenScene.LENGTH));
        scene.start(1000L + RavenScene.LENGTH);
        assertTrue(scene.active(1000L + RavenScene.LENGTH), "once over it can be played again");
        scene.stop();
        assertFalse(scene.active(1000L + RavenScene.LENGTH));
    }

    @Test
    void theRavenRisesHoldsAndComesBack() {
        assertEquals(0.0f, RavenScene.rise(-1L));
        assertEquals(0.0f, RavenScene.rise(0L));
        assertEquals(1.0f, RavenScene.rise(RavenScene.RISE));
        assertEquals(1.0f, RavenScene.rise(RavenScene.LENGTH - RavenScene.RETURN - 1L));
        assertEquals(0.0f, RavenScene.rise(RavenScene.LENGTH), 1.0e-6f);
    }

    @Test
    void theFlockGathersOntoTheBodyAndBreaksAway() {
        assertFalse(RavenScene.bird(0, RavenScene.RISE - 1L, at), "no bird before the rise is over");
        long circling = RavenScene.RISE + RavenScene.GATHER + RavenScene.CIRCLE / 2;
        for (int i = 0; i < RavenScene.FLOCK; i++) {
            assertTrue(RavenScene.bird(i, circling, at), "bird " + i + " circles");
            double radius = Math.hypot(at[0], at[2]);
            assertTrue(radius < 1.0, "close to the body: " + radius);
            assertTrue(at[1] > 0.0 && at[1] < 2.0, "within the body's height: " + at[1]);
            assertEquals(1.0, at[4], 1.0e-9, "full size");
        }
        long breaking = RavenScene.RISE + RavenScene.GATHER + RavenScene.CIRCLE + RavenScene.BURST * 3 / 4;
        assertTrue(RavenScene.bird(5, breaking, at));
        assertTrue(Math.hypot(at[0], at[2]) > 4.0, "flung outward");
        assertTrue(at[4] < 0.5, "and fading");
        assertFalse(RavenScene.bird(5, RavenScene.LENGTH - RavenScene.RETURN, at), "gone once the raven returns");
    }

    @Test
    void aCirclingBirdFacesAlongTheRing() {
        long circling = RavenScene.RISE + RavenScene.GATHER + 1000L;
        RavenScene.bird(1, circling, at);
        double yaw = Math.toRadians(at[3]);
        double fx = -Math.sin(yaw);
        double fz = Math.cos(yaw);
        double radial = (fx * at[0] + fz * at[2]) / Math.hypot(at[0], at[2]);
        assertEquals(0.0, radial, 1.0e-6, "its heading is at right angles to the line from the body");
    }

    @Test
    void theSmokeComesWithTheFlockAndGoesWithIt() {
        assertEquals(0.0f, RavenScene.smoke(0L));
        assertEquals(1.0f, RavenScene.smoke(RavenScene.RISE + RavenScene.GATHER + 10L));
        assertEquals(0.0f, RavenScene.smoke(RavenScene.LENGTH - RavenScene.RETURN));
    }
}
