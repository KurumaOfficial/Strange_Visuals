package dev.kuruma.features.client.targetrender;

import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class TargetGhostOrbitTest {
    private static final float WIDTH = 1.0f;
    private static final float RADIUS_MODIFIER = 1.6f;
    private static final float HALF_HEIGHT = 0.5f;

    @Test
    void spiralUsesConfiguredTrailLength() {
        Vector3f shortTrail = offset(
            new TargetGhostOrbit(TargetGhostTrajectory.SPIRAL, 4, 10, WIDTH, RADIUS_MODIFIER,
                HALF_HEIGHT, 1.0f, 0.0),
            0,
            1.0f
        );
        Vector3f longTrail = offset(
            new TargetGhostOrbit(TargetGhostTrajectory.SPIRAL, 4, 13, WIDTH, RADIUS_MODIFIER,
                HALF_HEIGHT, 1.0f, 0.0),
            0,
            1.0f
        );
        double shortRadians = Math.toRadians(5.0);
        double longRadians = Math.toRadians(6.5);

        assertEquals(
            Math.cos(shortRadians) * WIDTH * RADIUS_MODIFIER,
            shortTrail.x,
            1.0e-5
        );
        assertEquals(
            Math.cos(longRadians) * WIDTH * RADIUS_MODIFIER,
            longTrail.x,
            1.0e-5
        );
        assertNotEquals(shortTrail.x, longTrail.x);
    }

    @Test
    void standardTrajectoryUsesRadiusModifier() {
        Vector3f offset = offset(
            new TargetGhostOrbit(TargetGhostTrajectory.STANDARD, 4, 13, WIDTH, RADIUS_MODIFIER,
                HALF_HEIGHT, 1.0f, 0.0),
            0,
            0.0f
        );

        assertEquals(0.0f, offset.x, 1.0e-6);
        assertEquals(HALF_HEIGHT + WIDTH * RADIUS_MODIFIER * 0.7, offset.y, 1.0e-6);
        assertEquals(-WIDTH * RADIUS_MODIFIER * 0.7, offset.z, 1.0e-6);
    }

    @Test
    void atomicTrajectoryUsesTimePhaseAndPreservesRadius() {
        TargetGhostOrbit orbit = new TargetGhostOrbit(
            TargetGhostTrajectory.ATOMIC,
            4,
            13,
            WIDTH,
            RADIUS_MODIFIER,
            HALF_HEIGHT,
            1.0f,
            10.0
        );
        Vector3f offset = offset(orbit, 0, 0.0f);
        double radius = WIDTH * RADIUS_MODIFIER;
        double distance = Math.sqrt(
            offset.x * offset.x
                + (offset.y - HALF_HEIGHT) * (offset.y - HALF_HEIGHT)
                + offset.z * offset.z
        );

        assertEquals(radius, distance, 1.0e-5);

        TargetGhostOrbit later = new TargetGhostOrbit(
            TargetGhostTrajectory.ATOMIC,
            4,
            13,
            WIDTH,
            RADIUS_MODIFIER,
            HALF_HEIGHT,
            1.0f,
            40.0
        );
        assertNotEquals(
            orbit.atomicTrig(0, null).cosX(),
            later.atomicTrig(0, null).cosX(),
            1.0e-6
        );
    }

    private static Vector3f offset(TargetGhostOrbit orbit, int ghost, float step) {
        Vector3f out = new Vector3f();
        orbit.offset(
            ghost,
            step,
            orbit.phaseShift(ghost),
            orbit.atomicTrig(ghost, null),
            out
        );
        return out;
    }
}
