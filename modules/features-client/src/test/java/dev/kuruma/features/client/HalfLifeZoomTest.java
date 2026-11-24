package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The sixth style's zoom against the reference's half-life, snapping and wheel. */
final class HalfLifeZoomTest {

    @Test
    void theFieldOfViewHalvesItsDistanceEvery20Milliseconds() {
        assertEquals(60.0, HalfLifeZoom.step(70.0, 50.0, 0.02), 1e-9);
        assertEquals(55.0, HalfLifeZoom.step(70.0, 50.0, 0.04), 1e-9);
        assertEquals(50.0, HalfLifeZoom.step(50.15, 50.0, 0.0), 1e-9);
        assertEquals(50.0, HalfLifeZoom.step(50.3, 50.0, 0.02), 1e-9);
        assertEquals(50.3 - 0.3 * (1.0 - Math.sqrt(0.5)), HalfLifeZoom.step(50.3, 50.0, 0.01), 1e-9);
    }

    @Test
    void theWheelSlowsNearTheFloorAndStaysWithinTheBase() {
        assertEquals(50.0 - 20.0 * 45.0 / 65.0, HalfLifeZoom.scrolled(50.0, 70.0, 1.0), 1e-9);
        assertEquals(70.0, HalfLifeZoom.scrolled(50.0, 70.0, -2.0), 1e-9);
        assertEquals(5.0, HalfLifeZoom.scrolled(6.0, 70.0, 10.0), 1e-9);
    }

    @Test
    void aPressZoomsToTheStartingFieldAndAReleaseComesBack() {
        HalfLifeZoom zoom = new HalfLifeZoom();
        zoom.frame(1_000_000_000L, false, 70, 50);
        assertEquals(1.0f, zoom.factor());
        assertFalse(zoom.scroll(1.0));
        zoom.frame(1_020_000_000L, true, 70, 50);
        assertEquals(60.0 / 70.0, zoom.factor(), 1e-6);
        assertTrue(zoom.scroll(1.0));
        for (long t = 1_040_000_000L; t < 2_000_000_000L; t += 20_000_000L) {
            zoom.frame(t, true, 70, 50);
        }
        assertEquals((50.0 - 20.0 * 45.0 / 65.0) / 70.0, zoom.factor(), 1e-6);
        for (long t = 2_000_000_000L; t < 3_000_000_000L; t += 20_000_000L) {
            zoom.frame(t, false, 70, 50);
        }
        assertEquals(1.0f, zoom.factor(), 1e-6);
        zoom.frame(3_000_000_000L, true, 70, 120);
        assertEquals(1.0f, zoom.factor(), 1e-6);
    }
}
