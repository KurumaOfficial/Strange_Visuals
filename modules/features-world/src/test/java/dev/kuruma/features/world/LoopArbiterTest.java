package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import org.junit.jupiter.api.Test;

/**
 * One background loop at a time, turns by whole cycles, falls and rises without a cut, and the Halloween accents only over
 * the Halloween loop (ADR-0357). The recorded loops move like the game's: 0.05 a tick, stopped once fallen.
 */
final class LoopArbiterTest {

    private static final String DOWNPOUR = "weather/downpour";
    private static final String STORM = "weather/storm";
    private static final String HALLOWEEN = "weather/halloween";

    private final RecordingSounds recorded = new RecordingSounds();
    private final LoopArbiter arbiter = new LoopArbiter();
    private final LoopArbiter.Slot time = arbiter.slot();
    private final LoopArbiter.Slot sky = arbiter.slot();
    private int ticks;

    private LoopArbiterTest() {
        arbiter.bind(recorded);
    }

    /** One game tick: the sound engine ticks the loops, then both features offer what they want. */
    private void tick(String timeWants, String skyWants) {
        recorded.tick();
        time.offer(timeWants, 0.8f);
        sky.offer(skyWants, 0.6f);
        ticks++;
        long audible = recorded.loops.stream().filter(RecordingSounds.RecordedLoop::sounds).count();
        assertTrue(audible <= 1, "at tick " + ticks + " " + audible + " loops sound");
    }

    private void run(int count, String timeWants, String skyWants) {
        for (int i = 0; i < count; i++) {
            tick(timeWants, skyWants);
        }
    }

    @Test
    void aLoneSourceIsNeverCutAtTheEndOfACycle() {
        run(5000, DOWNPOUR, null);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut);
        assertEquals(0.8f, recorded.loops.get(0).level, 1.0e-5f);
    }

    @Test
    void twoSourcesTakeTurnsByWholeCyclesWithTheFallAtTheEndOfEach() {
        run(1, DOWNPOUR, HALLOWEEN);
        assertEquals(1, recorded.loops.size(), "the first to ask begins; the other waits");
        assertEquals(DOWNPOUR, recorded.loops.get(0).event);
        run(LoopArbiter.leaveAt(0.8f) - 2, DOWNPOUR, HALLOWEEN);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut, "the cycle is not over yet");
        // The downpour falls over its last second, and ends with its cycle.
        run(3, DOWNPOUR, HALLOWEEN);
        RecordingSounds.RecordedLoop downpour = recorded.loops.get(0);
        assertTrue(downpour.fadedOut);
        assertEquals(1, recorded.loops.size(), "the other waits for the fall");
        int fallTicks = 0;
        while (!downpour.isStopped()) {
            tick(DOWNPOUR, HALLOWEEN);
            fallTicks++;
        }
        assertTrue(fallTicks <= 17, "fell within the second left: " + fallTicks);
        assertTrue(downpour.age >= LoopArbiter.CYCLE_TICKS - 2 && downpour.age <= LoopArbiter.CYCLE_TICKS,
            "the downpour stopped at the end of its cycle, at " + downpour.age);
        run(1, DOWNPOUR, HALLOWEEN);
        assertEquals(2, recorded.loops.size());
        RecordingSounds.RecordedLoop night = recorded.loops.get(1);
        assertEquals(HALLOWEEN, night.event);
        assertEquals(SoundSource.WEATHER, night.category);
        assertEquals(0.6f, night.start);
        // It rises from silence, and plays its whole cycle; then the downpour comes back.
        run(40, DOWNPOUR, HALLOWEEN);
        assertEquals(0.6f, night.level, 1.0e-5f);
        while (recorded.loops.size() < 3) {
            tick(DOWNPOUR, HALLOWEEN);
            assertTrue(ticks < 3000, "the turns go on");
        }
        assertTrue(night.age >= LoopArbiter.CYCLE_TICKS - 2, "a whole cycle of the Halloween loop: " + night.age);
        assertEquals(DOWNPOUR, recorded.loops.get(2).event);
    }

    @Test
    void whenTheOtherLeavesTheLoneOneKeepsSoundingWithoutACut() {
        run(100, DOWNPOUR, HALLOWEEN);
        run(2000, DOWNPOUR, null);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut);
    }

    @Test
    void theOneThatSoundsLeavingHandsOverAtOnceAfterItsOwnFall() {
        run(100, DOWNPOUR, HALLOWEEN);
        // The weather stops: the downpour falls over a second, and then the sky's loop begins.
        run(1, null, HALLOWEEN);
        assertTrue(recorded.loops.get(0).fadedOut);
        assertEquals(1, recorded.loops.size());
        run(30, null, HALLOWEEN);
        assertEquals(2, recorded.loops.size());
        assertEquals(HALLOWEEN, recorded.loops.get(1).event);
        assertFalse(recorded.loops.get(1).fadedOut);
    }

    @Test
    void aChangeOfTheRecordingOfTheOneThatSoundsFallsFirstAndThenTheNewOneBegins() {
        run(50, DOWNPOUR, null);
        run(1, STORM, null);
        RecordingSounds.RecordedLoop downpour = recorded.loops.get(0);
        assertTrue(downpour.fadedOut);
        assertEquals(1, recorded.loops.size());
        run(30, STORM, null);
        assertEquals(2, recorded.loops.size());
        assertEquals(STORM, recorded.loops.get(1).event);
    }

    @Test
    void releasingTheOneThatSoundsStopsItAtOnceAndTheWaitingOneBegins() {
        run(100, DOWNPOUR, HALLOWEEN);
        time.release();
        assertTrue(recorded.loops.get(0).stoppedNow);
        assertEquals(2, recorded.loops.size(), "no wait: the loop was stopped, not left to fall");
        assertEquals(HALLOWEEN, recorded.loops.get(1).event);
        sky.release();
        assertTrue(recorded.loops.get(1).stoppedNow);
        sky.release();
        time.release();
        assertEquals(2, recorded.loops.size());
    }

    @Test
    void releasingTheOneThatWaitsChangesNothingForTheOneThatSounds() {
        run(100, DOWNPOUR, HALLOWEEN);
        sky.release();
        run(1200, DOWNPOUR, null);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut);
    }

    @Test
    void theSoundsServiceMissingMeansSilence() {
        LoopArbiter bare = new LoopArbiter();
        LoopArbiter.Slot slot = bare.slot();
        slot.offer(DOWNPOUR, 1.0f);
        assertFalse(slot.sounding());
        slot.release();
        assertTrue(recorded.loops.isEmpty());
    }

    @Test
    void theVolumeOfTheOneThatSoundsIsFollowed() {
        time.offer(DOWNPOUR, 0.3f);
        time.offer(DOWNPOUR, 0.9f);
        assertEquals(0.3f, recorded.loops.get(0).start);
        assertEquals(0.9f, recorded.loops.get(0).target);
        assertNotNull(recorded.loops.get(0));
    }

    @Test
    void theLeavingAgeLeavesTheTimeToFallFromAnyVolume() {
        assertEquals(LoopArbiter.CYCLE_TICKS - 20, LoopArbiter.leaveAt(1.0f));
        assertEquals(LoopArbiter.CYCLE_TICKS - 40, LoopArbiter.leaveAt(2.0f));
        assertEquals(LoopArbiter.CYCLE_TICKS - 2, LoopArbiter.leaveAt(0.1f));
        assertTrue(LoopArbiter.leaveAt(0.0f) >= 1);
    }

    @Test
    void theHalloweenAccentsDoNotSoundOverTheDownpourButComeOverTheirOwnLoop() {
        WeatherSounds downpour = new WeatherSounds(arbiter);
        WeatherSounds night = new WeatherSounds(arbiter);
        downpour.bind(recorded);
        night.bind(recorded);
        RandomSource random = RandomSource.create(3);
        // The downpour begins first and sounds over many accent intervals: the night's accents wait.
        for (int tick = 0; tick < 420; tick++) {
            recorded.tick();
            downpour.follow(DOWNPOUR, false, 0.8f, random);
            night.follow(HALLOWEEN, true, 0.6f, random);
            assertTrue(recorded.flats.isEmpty(), "an accent over the downpour at tick " + tick);
        }
        // The turn comes to the Halloween loop: from then on accents come, and only while it sounds.
        int flatsBefore = 0;
        boolean sawNightLoop = false;
        for (int tick = 0; tick < 3000; tick++) {
            recorded.tick();
            downpour.follow(DOWNPOUR, false, 0.8f, random);
            night.follow(HALLOWEEN, true, 0.6f, random);
            boolean nightSounds = recorded.loops.stream().anyMatch(loop -> loop.event.equals(HALLOWEEN) && loop.sounds()
                && !loop.fadedOut);
            sawNightLoop |= nightSounds;
            if (recorded.flats.size() > flatsBefore) {
                assertTrue(nightSounds, "an accent while the Halloween loop did not sound, at tick " + tick);
                flatsBefore = recorded.flats.size();
            }
        }
        assertTrue(sawNightLoop);
        assertTrue(recorded.flats.size() >= 3, "accents came in the night's turns: " + recorded.flats.size());
    }

    @Test
    void twoSourcesThatWantTheSameRecordingAreOneLoopAtTheLoudestVolumeAndKeepItWhenOneGoes() {
        // The Halloween weather and the Halloween sky (ADR-0407): no turns between them, and no second loop.
        run(2000, HALLOWEEN, HALLOWEEN);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut, "no turn is taken between equals");
        assertEquals(0.8f, recorded.loops.get(0).level, 1.0e-5f, "the louder of the two");
        run(10, HALLOWEEN, null);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut);
        // The one that sounded goes while the other still asks: it keeps the loop, uncut.
        run(1, HALLOWEEN, HALLOWEEN);
        time.release();
        assertFalse(recorded.loops.get(0).stoppedNow);
        run(600, null, HALLOWEEN);
        assertEquals(1, recorded.loops.size());
        assertFalse(recorded.loops.get(0).fadedOut);
        assertEquals(0.6f, recorded.loops.get(0).level, 1.0e-5f);
        assertTrue(sky.sounding(), "the heir may play the accents");
        assertFalse(time.sounding());
    }

    @Test
    void aBlizzardAndItsInsideRecordingTakeTheOneTurnLikeTheOthers() {
        run(1, "weather/blizzard", null);
        assertEquals("weather/blizzard", recorded.loops.get(0).event);
        run(1, "weather/blizzard_inside", null);
        assertTrue(recorded.loops.get(0).fadedOut, "a roof over the player: the outside loop falls");
        run(40, "weather/blizzard_inside", null);
        assertEquals("weather/blizzard_inside", recorded.loops.get(1).event);
    }
}
