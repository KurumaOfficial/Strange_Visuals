package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class TargetMarksPriorityTest {

    @Test
    void aTransparentOrFullyFadedMarkCannotTakePriority() {
        assertFalse(TargetMarks.visibleAtFade(new int[] {0x00FF00FF, 0x00123456}, 1.0f));
        assertFalse(TargetMarks.visibleAtFade(null, 0.0f));
        assertFalse(TargetMarks.visibleAtFade(new int[] {0x01FF00FF}, 0.49f));
    }

    @Test
    void anOpaqueOrStillFadingMarkRemainsEligibleForPriority() {
        assertTrue(TargetMarks.visibleAtFade(null, 0.1f));
        assertTrue(TargetMarks.visibleAtFade(new int[] {0x00123456, 0x01FF00FF}, 0.5f));
    }
}
