package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The lotus flower opens tier by tier, the outer petals first and widest. */
final class JumpLotusFlowersTest {

    @Test
    void theTiersOpenOneAfterAnotherAndEndWideOpen() {
        assertEquals(0.0f, JumpLotusFlowers.bloom(0, 0.0f), 0.0f);
        assertTrue(JumpLotusFlowers.bloom(0, 0.1f) > JumpLotusFlowers.bloom(1, 0.1f));
        assertTrue(JumpLotusFlowers.bloom(1, 0.1f) > JumpLotusFlowers.bloom(2, 0.1f));
        for (int tier = 0; tier < JumpLotusFlowers.PETALS.length; tier++) {
            assertEquals(1.0f, JumpLotusFlowers.bloom(tier, 0.6f), 0.0f);
        }
    }

    @Test
    void petalsLeanFromNearlyUprightToTheirTierAngle() {
        float closed = (float) Math.toRadians(84.0);
        assertEquals(closed, JumpLotusFlowers.elevation(0, 0.0f), 1e-6f);
        assertEquals((float) Math.toRadians(14.0), JumpLotusFlowers.elevation(0, 1.0f), 1e-6f);
        assertEquals((float) Math.toRadians(66.0), JumpLotusFlowers.elevation(2, 1.0f), 1e-6f);
        assertTrue(JumpLotusFlowers.elevation(1, 0.5f) < closed);
    }
}
