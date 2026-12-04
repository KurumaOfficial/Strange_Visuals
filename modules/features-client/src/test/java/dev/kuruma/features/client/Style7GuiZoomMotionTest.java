package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class Style7GuiZoomMotionTest {

    private static final long FRAME = 16_000_000L;

    private static long run(Style7GuiZoomMotion zoom, long now, int frames, boolean held, float x, float y) {
        for (int i = 0; i < frames; i++) {
            now += FRAME;
            zoom.frame(now, held, x, y);
        }
        return now;
    }

    @Test
    void aPressGrowsToTwoAboutTheCursorAndReleaseGoesBackToOne() {
        Style7GuiZoomMotion zoom = new Style7GuiZoomMotion();
        long now = run(zoom, 1_000_000_000L, 1, false, 100f, 80f);
        assertFalse(zoom.active());
        now = run(zoom, now, 1, true, 100f, 80f);
        assertEquals(100f, zoom.pivotX());
        assertEquals(80f, zoom.pivotY());
        now = run(zoom, now, 200, true, 100f, 80f);
        assertEquals(Style7GuiZoomMotion.START_SCALE, zoom.scale());
        assertTrue(zoom.active());
        now = run(zoom, now, 200, false, 100f, 80f);
        assertEquals(1.0f, zoom.scale());
        assertFalse(zoom.active());
    }

    @Test
    void theCursorStaysOnTheSameContentWhileTheFactorGrows() {
        // The pivot is the cursor: the content under it is the cursor itself at every factor.
        for (float scale : new float[] {1.0f, 1.3f, 2.0f, 4.7f}) {
            assertEquals(100f, Style7GuiZoomMotion.unmap(100f, 100f, scale), 1.0e-4f);
        }
    }

    @Test
    void theMappingIsTheInverseOfTheDrawnScale() {
        float pivot = 120f;
        float scale = 2.5f;
        float content = 37f;
        float drawn = pivot + scale * (content - pivot);
        assertEquals(content, Style7GuiZoomMotion.unmap(drawn, pivot, scale), 1.0e-4f);
    }

    @Test
    void theFactorApproachesAlongAnExponentialAndSnapsCloseToItsGoal() {
        float next = Style7GuiZoomMotion.approach(1.0f, 2.0f, 1.0 / 60, Style7GuiZoomMotion.SCALE_RATE);
        assertEquals(1.0 + (1.0 - Math.exp(-18.0 / 60)), next, 1.0e-6);
        assertEquals(2.0f, Style7GuiZoomMotion.approach(1.999f, 2.0f, 0.016, Style7GuiZoomMotion.SCALE_RATE));
    }

    @Test
    void theWheelMovesAFifthOfTheFactorBetweenOneAndFive() {
        assertEquals(2.4f, Style7GuiZoomMotion.scrolled(2.0f, 1.0), 1.0e-6f);
        assertEquals(1.6f, Style7GuiZoomMotion.scrolled(2.0f, -1.0), 1.0e-6f);
        assertEquals(1.0f, Style7GuiZoomMotion.scrolled(1.2f, -10.0));
        assertEquals(5.0f, Style7GuiZoomMotion.scrolled(4.8f, 3.0));
    }

    @Test
    void theWheelIsTakenOnlyWhileZoomingAndMovesTheTarget() {
        Style7GuiZoomMotion zoom = new Style7GuiZoomMotion();
        assertFalse(zoom.scroll(1.0));
        long now = run(zoom, 1_000_000_000L, 2, true, 10f, 10f);
        assertTrue(zoom.scroll(1.0));
        now = run(zoom, now, 300, true, 10f, 10f);
        assertEquals(2.4f, zoom.scale(), 1.0e-5f);
    }

    @Test
    void theFixedPointFollowsTheMouseAndSettlesOnIt() {
        Style7GuiZoomMotion zoom = new Style7GuiZoomMotion();
        long now = run(zoom, 1_000_000_000L, 2, true, 10f, 10f);
        now = run(zoom, now, 1, true, 200f, 100f);
        assertTrue(zoom.pivotX() > 10f && zoom.pivotX() < 200f);
        run(zoom, now, 300, true, 200f, 100f);
        assertEquals(200f, zoom.pivotX());
        assertEquals(100f, zoom.pivotY());
    }

    @Test
    void aLongStallDoesNotJumpTheFactor() {
        Style7GuiZoomMotion zoom = new Style7GuiZoomMotion();
        zoom.frame(1_000_000_000L, true, 0f, 0f);
        zoom.frame(11_000_000_000L, true, 0f, 0f);
        // One frame counts at most a tenth of a second: 1 - exp(-1.8) of the way, not all of it.
        assertEquals(1.0 + (1.0 - Math.exp(-1.8)), zoom.scale(), 1.0e-5);
    }

    @Test
    void resetPutsEverythingAtRest() {
        Style7GuiZoomMotion zoom = new Style7GuiZoomMotion();
        run(zoom, 1_000_000_000L, 100, true, 10f, 10f);
        zoom.reset();
        assertEquals(1.0f, zoom.scale());
        assertFalse(zoom.zooming());
        assertFalse(zoom.scroll(1.0));
    }
}
