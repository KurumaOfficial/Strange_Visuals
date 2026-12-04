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

    @Test
    void halloweenAndAutumnComeInAndGoOutLikeTheOtherWeathers() {
        WeatherState state = new WeatherState(8);
        WeatherState.Wanted w = new WeatherState.Wanted();
        w.spooky = true;
        run(state, w, 4.0f, 0.05f);
        assertTrue(state.spooky > 0.95f);
        assertEquals(0.0f, state.autumn, 1.0e-6f);
        assertTrue(state.windX != 0.0f || state.windZ != 0.0f, "a breeze");
        w.spooky = false;
        w.autumn = true;
        run(state, w, 6.0f, 0.05f);
        assertTrue(state.spooky < 0.01f && state.autumn > 0.95f);
        assertEquals(state.autumn, state.autumnSky(), 1.0e-4f, "a dry autumn has its sky");
        // The clouds are carried by the wind, modulo twice their pattern's 256 blocks.
        run(state, w, 600.0f, 0.1f);
        assertTrue(state.cloudX >= 0.0f && state.cloudX < 512.0f && state.cloudZ >= 0.0f && state.cloudZ < 512.0f);
        assertTrue(state.cloudX != 0.0f || state.cloudZ != 0.0f);
    }

    @Test
    void autumnsSkyGivesWayToPrecipitation() {
        WeatherState state = new WeatherState(9);
        WeatherState.Wanted w = downpour(1.0f, 0.0f, false);
        w.autumn = true;
        run(state, w, 6.0f, 0.05f);
        assertTrue(state.autumn > 0.95f && state.autumnSky() < 0.05f);
        w.precipitation = 0.0f;
        run(state, w, 6.0f, 0.05f);
        assertTrue(state.autumnSky() > 0.95f);
    }

    @Test
    void embersRiseAndLeavesFall() {
        assertTrue(WeatherState.fallSpeed(2, 0.0f) < 0.0f);
        assertTrue(WeatherState.fallSpeed(3, 0.0f) > 0.0f && WeatherState.fallSpeed(3, 0.0f) < WeatherState.fallSpeed(0, 0.0f));
        WeatherState state = new WeatherState(10);
        run(state, downpour(0.0f, 0.0f, false), 2.0f, 0.05f);
        double ember = state.latticeY[2];
        double leaf = state.latticeY[3];
        state.step(1.0f, downpour(0.0f, 0.0f, false), 0, 0);
        assertEquals(1.0, state.latticeY[2] - ember, 1.0e-6, "embers rise");
        assertEquals(-1.1, state.latticeY[3] - leaf, 1.0e-6, "leaves fall");
    }

    @Test
    void wispsFloatOverTheGroundNearTheCameraFadeInAndOutAndAreFewerWhenFewerAreAsked() {
        WeatherState state = new WeatherState(12);
        WeatherState.Wanted w = new WeatherState.Wanted();
        w.spooky = true;
        WeatherState.Ground ground = (x, z) -> 64.0;
        float peak = 0.0f;
        for (float t = 0; t < 60.0f; t += 0.05f) {
            state.step(0.05f, w, 0, 0);
            state.wisps(0.05f, 0.0, 66.0, 0.0, 6, ground);
            for (int i = 0; i < WeatherState.WISPS; i++) {
                if (state.wispLight[i] > 0.0f) {
                    assertTrue(i < 6, "only the asked slots live");
                    double distance = Math.hypot(state.wispX[i], state.wispZ[i]);
                    assertTrue(distance < 40.0, "near: " + distance);
                    assertTrue(state.wispY[i] > 63.5 && state.wispY[i] < 67.5, "about a block over the ground: " + state.wispY[i]);
                    peak = Math.max(peak, state.wispLight[i]);
                }
            }
        }
        assertTrue(peak > 0.6f && peak <= 1.0f, "peak " + peak);
        assertTrue(state.wispCount >= 1 && state.wispCount <= 6);
        // Asked for none, they fade and go.
        for (float t = 0; t < 10.0f; t += 0.05f) {
            state.step(0.05f, w, 0, 0);
            state.wisps(0.05f, 0.0, 66.0, 0.0, 0, ground);
        }
        assertEquals(0, state.wispCount);
        // Halloween gone: none, whatever is asked.
        w.spooky = false;
        for (float t = 0; t < 20.0f; t += 0.05f) {
            state.step(0.05f, w, 0, 0);
            state.wisps(0.05f, 0.0, 66.0, 0.0, 8, ground);
        }
        assertEquals(0, state.wispCount);
    }

    @Test
    void aStepOfWispsAllocatesNothing() {
        WeatherState state = new WeatherState(13);
        WeatherState.Wanted w = new WeatherState.Wanted();
        w.spooky = true;
        WeatherState.Ground ground = (x, z) -> 64.0;
        for (int i = 0; i < 4000; i++) {
            state.step(0.05f, w, 0, 0);
            state.wisps(0.05f, 0.0, 66.0, 0.0, 8, ground);
        }
        com.sun.management.ThreadMXBean bean = (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory.getThreadMXBean();
        long thread = Thread.currentThread().threadId();
        long before = bean.getThreadAllocatedBytes(thread);
        for (int i = 0; i < 20_000; i++) {
            state.step(0.05f, w, 0, 0);
            state.wisps(0.05f, 0.0, 66.0, 0.0, 8, ground);
        }
        assertTrue(bean.getThreadAllocatedBytes(thread) - before < 4096);
    }
}
