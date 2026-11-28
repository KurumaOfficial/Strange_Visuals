package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The seventh style's ambient specks: spawning around the player, their five-second life and their release. */
class Style7DriftTest {

    private static final long SECOND = 1_000_000_000L;

    @Test
    void specksAreMadeAroundThePlayerAtTenTimesTheAmountPerSecondAndNoMoreThan200() {
        Style7Drift drift = new Style7Drift();
        drift.update(SECOND, 100.0, 64.0, -50.0, 15.0);
        assertTrue(drift.specks().isEmpty(), "the first frame only starts the clock");
        for (int i = 1; i <= 10; i++) {
            drift.update(SECOND + i * SECOND / 10, 100.0, 64.0, -50.0, 15.0);
        }
        assertTrue(Math.abs(drift.specks().size() - 150) <= 1, "a second at 15 gives 150, got " + drift.specks().size());
        for (Style7Drift.Speck speck : drift.specks()) {
            assertTrue(Math.hypot(speck.x - 100.0, speck.z + 50.0) <= 22.0 + 4.0, "within the spawn disc and its drift");
            assertTrue(Math.abs(speck.y - 64.0) <= 7.0 + 4.0);
            assertTrue(speck.baseSize >= 0.16f && speck.baseSize <= 0.22f);
        }
        for (int i = 11; i <= 40; i++) {
            drift.update(SECOND + i * SECOND / 10, 100.0, 64.0, -50.0, 30.0);
            assertTrue(drift.specks().size() <= Style7Drift.CAPACITY);
        }
    }

    @Test
    void aSpeckLivesFiveSecondsFadingInThenOutAndIsLetGoFarAway() {
        Style7Drift.Speck speck = new Style7Drift.Speck(new double[] {0, 0, 0}, new double[] {1, 0, 0},
            new double[] {0, 0, 0}, 0L, 0.2f, 0.0, 0f, 0f);
        assertTrue(Style7Drift.advance(speck, 0, 0, 0, 0L, 0.0));
        assertEquals(0.0f, speck.alpha, 1.0e-6f);
        assertTrue(Style7Drift.advance(speck, 0, 0, 0, SECOND * 5 / 2, 0.0));
        assertEquals(1.0f, speck.alpha, 1.0e-6f, "fully there in the middle of its life");
        assertTrue(speck.size > 0.15f && speck.size < 0.25f);
        assertTrue(Style7Drift.advance(speck, 0, 0, 0, SECOND * 49 / 10, 0.0));
        assertTrue(speck.alpha < 0.05f, "nearly gone at the end");
        assertFalse(Style7Drift.advance(speck, 0, 0, 0, SECOND * 5, 0.0));
        Style7Drift.Speck far = new Style7Drift.Speck(new double[] {31, 0, 0}, new double[] {31, 0, 0},
            new double[] {0, 0, 0}, 0L, 0.2f, 0.0, 0f, 0f);
        assertFalse(Style7Drift.advance(far, 0, 0, 0, SECOND, 0.0), "thirty blocks away, let go");
        Style7Drift.Speck near = new Style7Drift.Speck(new double[] {29, 0, 0}, new double[] {29, 0, 0},
            new double[] {0, 0, 0}, 0L, 0.2f, 0.0, 0f, 0f);
        assertTrue(Style7Drift.advance(near, 0, 0, 0, SECOND, 0.0));
    }

    @Test
    void aSpeckIsPulledToItsTargetSinksAndNeverExceedsItsSpeedLimit() {
        Style7Drift.Speck speck = new Style7Drift.Speck(new double[] {0, 0, 0}, new double[] {3, 0, 0},
            new double[] {0, 0, 0}, 0L, 0.2f, 0.0, 0f, 0f);
        long now = 0;
        for (int i = 0; i < 60; i++) {
            now += SECOND / 60;
            assertTrue(Style7Drift.advance(speck, 0, 0, 0, now, 1.0 / 60.0));
            assertTrue(Math.sqrt(speck.vx * speck.vx + speck.vy * speck.vy + speck.vz * speck.vz) <= 0.54 + 1.0e-9);
        }
        assertTrue(speck.x > 0.05, "drawn towards the target");
        assertEquals(1.0f, Style7Drift.smootherstep(1.0f), 1.0e-6f);
        assertEquals(0.5f, Style7Drift.smootherstep(0.5f), 1.0e-6f);
    }
}
