package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class InventoryItemMotionTest {

    private static final long START = 1_000_000_000L;

    @Test
    void inventoryAnimationDefaultsToOff() {
        assertFalse((Boolean) new SmoothInterfaceFeature().setting("smoothinventory").orElseThrow().value());
    }

    @Test
    void onlyTheFocusedSlotGrowsAndChangingFocusReleasesThePreviousSlot() {
        var motion = new InventoryItemMotion();
        motion.frame(4, false, START);
        assertEquals(1.0f, motion.slotScale(4));
        for (int i = 1; i <= 60; i++) {
            motion.frame(4, false, START + i * 16_000_000L);
        }
        assertEquals(1.07f, motion.slotScale(4), 1.0e-5f);
        motion.frame(5, false, START + 61 * 16_000_000L);
        assertEquals(1.0f, motion.slotScale(4));
        assertTrue(motion.slotScale(5) > 1.0f);
    }

    @Test
    void slotPopPeaksAtEightyMillisecondsAndExpiresAtHalfASecond() {
        var motion = new InventoryItemMotion();
        motion.press(3, START);
        motion.frame(-1, false, START + 80_000_000L);
        assertEquals(1.34f, motion.slotScale(3), 1.0e-5f);
        assertEquals(1.0f, motion.slotScale(4));
        assertEquals(1.0f, motion.cursorScale());
        motion.frame(-1, false, START + 500_000_000L);
        assertEquals(1.0f, motion.slotScale(3));
    }

    @Test
    void heldItemGrowsAndOpeningAnotherContainerClearsItsMotion() {
        var motion = new InventoryItemMotion();
        motion.frame(-1, true, START);
        motion.frame(-1, true, START + 16_000_000L);
        assertTrue(motion.cursorScale() > 1.0f);
        motion.reset();
        motion.frame(-1, false, START + 32_000_000L);
        assertEquals(1.0f, motion.cursorScale());
    }
}
