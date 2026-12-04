package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.world.phys.AABB;
import org.junit.jupiter.api.Test;

/** The reach test against distances worked out by hand. */
final class ReachProbeTest {

    private static final AABB BOX = new AABB(-0.3, 0.0, -0.3, 0.3, 1.8, 0.3);

    @Test
    void aPointInsideTheBoxIsAtDistanceZero() {
        assertEquals(0.0, ReachProbe.distanceSquared(0.1, 1.0, -0.2, BOX));
        assertTrue(ReachProbe.reaches(0.0, 1.62, 0.0, BOX, 0.0));
    }

    @Test
    void theDistanceToAFaceIsTheGapToThatFace() {
        assertEquals(2.7 * 2.7, ReachProbe.distanceSquared(3.0, 1.0, 0.0, BOX), 1.0e-12);
        assertEquals(1.2 * 1.2, ReachProbe.distanceSquared(0.0, 3.0, 0.0, BOX), 1.0e-12);
    }

    @Test
    void pastAnEdgeTheNearestPointIsTheCornerNotTheFace() {
        // 3 blocks along x and 4 along z from the corner at (0.3, y, 0.3): the corner is the nearest point.
        double x = 0.3 + 3.0;
        double z = 0.3 + 4.0;
        assertEquals(25.0, ReachProbe.distanceSquared(x, 1.0, z, BOX), 1.0e-12);
        assertTrue(ReachProbe.reaches(x, 1.0, z, BOX, 5.0));
        assertFalse(ReachProbe.reaches(x, 1.0, z, BOX, 4.99));
    }

    @Test
    void theEdgeOfTheRangeIsIncludedAndOneStepBeyondIsNot() {
        assertTrue(ReachProbe.reaches(3.3, 1.0, 0.0, BOX, 3.0));
        assertFalse(ReachProbe.reaches(Math.nextUp(3.3), 1.0, 0.0, BOX, 3.0));
    }
}
