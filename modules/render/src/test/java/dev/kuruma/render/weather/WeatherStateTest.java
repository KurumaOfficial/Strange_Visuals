package dev.kuruma.render.weather;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeatherStateTest {

    private static WeatherState.Wanted downpour(float precipitation, float thunder, boolean snow) {
        WeatherState.Wanted w = new WeatherState.Wanted();
        w.precipitation = precipitation;
        w.thunder = thunder;
        w.snowing = snow;
        return w;
    }

    private static void run(WeatherState state, WeatherState.Wanted wanted, float seconds, float step) {
        for (float t = 0; t < seconds; t += step) {
            state.step(step, wanted, 0, 0);
        }
    }

    @Test
    void downpourFadesInWetGathersAndDriesSlowly() {
        WeatherState state = new WeatherState(1);
        run(state, downpour(1.0f, 0.0f, false), 3.0f, 0.05f);
        assertTrue(state.downpour > 0.95f);
        assertEquals(0.0f, state.snow, 1.0e-6f);
        assertTrue(state.wet > 0.1f && state.wet < 0.4f);
        run(state, downpour(1.0f, 0.0f, false), 20.0f, 0.05f);
        assertEquals(1.0f, state.wet, 1.0e-6f);
        run(state, downpour(0.0f, 0.0f, false), 10.0f, 0.05f);
        assertTrue(state.downpour < 0.001f);
        assertTrue(state.wet > 0.8f, "dries slowly");
    }

    @Test
    void snowLaysCoverAndDriesTheGround() {
        WeatherState state = new WeatherState(2);
        state.wet = 1.0f;
        run(state, downpour(1.0f, 0.0f, true), 60.0f, 0.1f);
        assertTrue(state.snow > 0.99f);
        assertEquals(0.0f, state.downpour, 1.0e-3f);
        assertEquals(1.0f, state.cover, 1.0e-6f);
        assertEquals(0.0f, state.wet, 1.0e-6f);
    }

    @Test
    void theClockAndTheDriftsWrap() {
        WeatherState state = new WeatherState(3);
        state.clock = WeatherState.CLOCK_WRAP - 0.1;
        state.step(0.5f, downpour(1.0f, 0.0f, false), 0, 0);
        assertTrue(state.clock < 1.0);
        assertEquals(10.0f, WeatherState.wrap(522.0f, 512.0f), 1.0e-4f);
        assertEquals(500.0f, WeatherState.wrap(-12.0f, 512.0f), 1.0e-4f);
    }

    @Test
    void theFlashFlaresDipsAndFades() {
        assertEquals(0.0f, WeatherState.flashAt(-1.0f));
        assertEquals(1.0f, WeatherState.flashAt(0.0f), 1.0e-6f);
        assertTrue(WeatherState.flashAt(0.12f) < 0.5f);
        assertTrue(WeatherState.flashAt(0.17f) > WeatherState.flashAt(0.12f), "the second flare");
        assertTrue(WeatherState.flashAt(3.0f) < 0.01f);
    }

    @Test
    void aStormStrikesWithAThunderLaterByTheDistance() {
        WeatherState state = new WeatherState(4);
        WeatherState.Wanted storm = downpour(1.0f, 1.0f, false);
        run(state, storm, 60.0f, 0.05f);
        assertNotNull(state.bolt);
        assertTrue(state.bolt.count > 40);
        double distance = Math.hypot(state.bolt.footX, state.bolt.footZ);
        assertTrue(distance >= 69.9 && distance <= 200.1);
        // a clear sky has no strikes
        WeatherState calm = new WeatherState(5);
        run(calm, downpour(0.0f, 0.0f, false), 60.0f, 0.05f);
        assertNull(calm.bolt);
        assertFalse(calm.thunderDue);
    }

    @Test
    void thunderComesAtTheSpeedOfSound() {
        WeatherState state = new WeatherState(6);
        WeatherState.Wanted storm = downpour(1.0f, 1.0f, false);
        float waited = 0.0f;
        while (state.bolt == null && waited < 120.0f) {
            state.step(0.05f, storm, 0, 0);
            waited += 0.05f;
        }
        assertNotNull(state.bolt);
        float expected = (float) (Math.hypot(state.bolt.footX, state.bolt.footZ) / WeatherState.SOUND_SPEED);
        assertEquals(expected, state.thunderIn, 0.06f);
        assertFalse(state.thunderDue);
        run(state, storm, expected + 0.2f, 0.02f);
        assertTrue(state.thunderDue);
    }

    @Test
    void theLatticesFallAndDrift() {
        WeatherState state = new WeatherState(7);
        run(state, downpour(1.0f, 0.0f, false), 2.0f, 0.05f);
        assertTrue(state.latticeY[0] < -20.0, "downpour falls");
        assertTrue(state.latticeY[1] > state.latticeY[0], "snow falls slower");
    }
}
