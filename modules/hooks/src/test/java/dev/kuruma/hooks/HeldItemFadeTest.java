package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class HeldItemFadeTest {

    @AfterEach
    void stop() {
        HeldItemFade.end();
    }

    @Test
    void fadesOnlyBetweenBeginAndEnd() {
        assertFalse(HeldItemFade.fading());
        HeldItemFade.begin(0.4f);
        assertTrue(HeldItemFade.fading());
        HeldItemFade.end();
        assertFalse(HeldItemFade.fading());
    }

    @Test
    void aMarkedArrayKeepsTheColoursAndTheOpacityItWasMarkedWith() {
        int[] tints = {0xFF336699, 0x80FFFFFF};
        HeldItemFade.begin(0.25f);
        int[] marked = HeldItemFade.mark(tints);
        HeldItemFade.end();
        assertNotSame(tints, marked);
        assertArrayEquals(tints, marked);
        assertEquals(0.25f, HeldItemFade.opacityOf(marked));
        assertEquals(1.0f, HeldItemFade.opacityOf(tints));
    }

    @Test
    void anUntintedItemGetsAnEmptyMarkedArray() {
        HeldItemFade.begin(0.6f);
        int[] marked = HeldItemFade.mark(new int[0]);
        assertEquals(0, marked.length);
        assertEquals(0.6f, HeldItemFade.opacityOf(marked));
    }

    @Test
    void slotsAreReusedSoAFrameDoesNotAllocate() {
        int[] tints = {0xFFFFFFFF};
        HeldItemFade.begin(0.5f);
        int[] first = HeldItemFade.mark(tints);
        for (int round = 0; round < 7; round++) {
            HeldItemFade.mark(tints);
        }
        assertSame(first, HeldItemFade.mark(tints));
    }

    @Test
    void twoHandsKeepTheirOwnOpacity() {
        int[] tints = {0xFFFFFFFF};
        HeldItemFade.begin(0.3f);
        int[] right = HeldItemFade.mark(tints);
        HeldItemFade.begin(0.9f);
        int[] left = HeldItemFade.mark(tints);
        assertEquals(0.3f, HeldItemFade.opacityOf(right));
        assertEquals(0.9f, HeldItemFade.opacityOf(left));
    }
}
