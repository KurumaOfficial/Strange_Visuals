package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The ninja run pose's numbers (ADR-0474). */
final class NinjaRunTest {

    @Test
    void thePoseIsTakenFromATenthOfWalkingSpeedAndIsFullAtWalkingSpeed() {
        assertEquals(0.0f, NinjaRun.run(0.0), 0.0f);
        assertEquals(0.0f, NinjaRun.run(0.009), 0.0f, "standing about is not running");
        assertEquals(0.1f, NinjaRun.run(0.01), 1.0e-6f);
        assertEquals(1.0f, NinjaRun.run(0.1), 1.0e-6f);
        assertEquals(1.0f, NinjaRun.run(0.6), 0.0f, "sprinting does not go past full");
    }

    @Test
    void atAFullRunTheArmsAreWellBackTheBodyLeansAndTheHeadDips() {
        assertEquals(0.45f, NinjaRun.lean(1.0f), 1.0e-6f);
        float lowest = Float.MAX_VALUE;
        float highest = -Float.MAX_VALUE;
        for (int tick = 0; tick < 40; tick++) {
            float back = NinjaRun.armBack(1.0f, tick * 0.25f);
            lowest = Math.min(lowest, back);
            highest = Math.max(highest, back);
        }
        // 1.25 + 0.45 = 1.7 rad (about 97 degrees) with a swing of 0.2 either way.
        assertEquals(1.5f, lowest, 0.01f);
        assertEquals(1.9f, highest, 0.01f);
        assertEquals(0.55f, NinjaRun.armRoll(1.0f), 1.0e-6f);
        assertEquals(0.10f, NinjaRun.armTurn(1.0f), 1.0e-6f);
        assertTrue(NinjaRun.headDip(1.0f) < 0.0f);
    }

    @Test
    void halfARunIsHalfThePose() {
        assertEquals(NinjaRun.lean(1.0f) / 2.0f, NinjaRun.lean(0.5f), 1.0e-6f);
        assertEquals(NinjaRun.armRoll(1.0f) / 2.0f, NinjaRun.armRoll(0.5f), 1.0e-6f);
        assertEquals(NinjaRun.headDip(1.0f) / 2.0f, NinjaRun.headDip(0.5f), 1.0e-6f);
    }
}
