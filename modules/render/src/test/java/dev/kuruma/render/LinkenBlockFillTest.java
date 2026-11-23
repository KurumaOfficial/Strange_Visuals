package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LinkenBlockFillTest {

    @Test
    void animationIsPeriodicAndSpeedScalesThePhase() {
        assertEquals(0, LinkenBlockFill.phaseStep(0, 1f));
        assertEquals(8_000, LinkenBlockFill.phaseStep(3_000_000_000L, 1f));
        assertEquals(16_000, LinkenBlockFill.phaseStep(3_000_000_000L, 2f));
        assertEquals(8_000, LinkenBlockFill.phaseStep(15_000_000_000L, 1f));
    }

    @Test
    void phaseFitsTheSignedVertexAttributeEvenAfterLongSessions() {
        for (float speed : new float[] {0.1f, 1f, 5f}) {
            int step = LinkenBlockFill.phaseStep(Long.MAX_VALUE, speed);
            assertTrue(step >= 0 && step < 32_000);
        }
        assertEquals(24_000, LinkenBlockFill.phaseStep(-3_000_000_000L, 1f));
    }
}
