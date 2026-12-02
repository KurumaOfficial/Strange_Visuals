package dev.kuruma.api.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class MarkRangeTest {

    @Test
    void theOwnersRuleIsTwentyBlocks() {
        // Raising this number would widen what every mark shows: change it only on the owner's word.
        assertEquals(20, MarkRange.BLOCKS);
        assertEquals(400.0, MarkRange.SQUARED);
    }

    @Test
    void theEdgeIsInsideAndTheNextStepIsOut() {
        assertTrue(MarkRange.within(0.0));
        assertTrue(MarkRange.within(400.0));
        assertFalse(MarkRange.within(Math.nextUp(400.0)));
        assertFalse(MarkRange.within(21.0 * 21.0));
    }
}
