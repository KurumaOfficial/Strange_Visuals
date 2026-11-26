package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BlockPatternFillTest {

    @Test
    void animationIsPeriodicAndSpeedScalesThePhase() {
        assertEquals(0, BlockPatternFill.phaseStep(0, 1f));
        assertEquals(8_000, BlockPatternFill.phaseStep(3_000_000_000L, 1f));
        assertEquals(16_000, BlockPatternFill.phaseStep(3_000_000_000L, 2f));
        assertEquals(8_000, BlockPatternFill.phaseStep(15_000_000_000L, 1f));
    }

    @Test
    void phaseFitsTheSignedVertexAttributeEvenAfterLongSessions() {
        for (float speed : new float[] {0.1f, 1f, 5f}) {
            int step = BlockPatternFill.phaseStep(Long.MAX_VALUE, speed);
            assertTrue(step >= 0 && step < 32_000);
        }
        assertEquals(24_000, BlockPatternFill.phaseStep(-3_000_000_000L, 1f));
    }
}
