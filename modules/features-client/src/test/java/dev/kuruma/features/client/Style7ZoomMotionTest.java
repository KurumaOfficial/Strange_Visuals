package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class Style7ZoomMotionTest {

    private static final long FRAME = 16_000_000L;

    @Test
    void holdingTakesTheDefaultRatioAndReleasingGoesBackToOne() {
        Style7ZoomMotion zoom = new Style7ZoomMotion();
        long now = 1_000_000_000L;
        zoom.frame(now, true, 5.0);
        assertEquals(1.0f, zoom.factor());
        for (int i = 0; i < 200; i++) {
            now += FRAME;
            zoom.frame(now, true, 5.0);
        }
        assertEquals(0.2f, zoom.factor(), 1.0e-6f);
        for (int i = 0; i < 200; i++) {
            now += FRAME;
            zoom.frame(now, false, 5.0);
        }
        assertEquals(1.0f, zoom.factor());
    }

    @Test
    void theRatioApproachesAlongAnExponential() {
        double next = Style7ZoomMotion.step(1.0, 5.0, 1.0 / 60);
        assertEquals(1.0 + 4.0 * (1.0 - Math.exp(-18.0 / 60)), next, 1.0e-12);
        assertEquals(5.0, Style7ZoomMotion.step(4.999, 5.0, 0.016));
    }

    @Test
    void theWheelMovesATenthOfTheRatioScaledByTheStrengthWithinTheBounds() {
        assertEquals(5.5, Style7ZoomMotion.scrolled(5.0, 1.0, 1.0), 1.0e-12);
        assertEquals(4.5, Style7ZoomMotion.scrolled(5.0, -1.0, 1.0), 1.0e-12);
        assertEquals(6.0, Style7ZoomMotion.scrolled(5.0, 1.0, 2.0), 1.0e-12);
        assertEquals(1.0, Style7ZoomMotion.scrolled(1.0, -5.0, 5.0));
        assertEquals(100.0, Style7ZoomMotion.scrolled(99.0, 50.0, 5.0));
    }

    @Test
    void theWheelIsLeftAloneWhileTheKeyIsUp() {
        Style7ZoomMotion zoom = new Style7ZoomMotion();
        assertFalse(zoom.scroll(1.0, 1.0));
        zoom.frame(1_000_000_000L, true, 5.0);
        assertTrue(zoom.scroll(1.0, 1.0));
    }
}
