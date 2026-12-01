package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ActivityTrackerTest {

    private static final ZoneId UTC = ZoneOffset.UTC;
    private static final long TICK = 50;

    @TempDir
    Path directory;

    private final AtomicLong now = new AtomicLong(at(2026, 11, 28, 12, 0, 0));

    private static long at(int year, int month, int day, int hour, int minute, int second) {
        return LocalDateTime.of(year, month, day, hour, minute, second).toInstant(ZoneOffset.UTC).toEpochMilli();
    }

    private ActivityTracker tracker() {
        return new ActivityTracker(directory, UTC, now::get, Runnable::run);
    }

    /** Runs client ticks for {@code seconds} of game time. */
    private void play(ActivityTracker tracker, long seconds, boolean playing) {
        for (long end = now.get() + seconds * 1000; now.get() < end; now.addAndGet(TICK)) {
            tracker.sample(playing);
        }
    }

    @Test
    void countsOnlyTheTimeBetweenTwoPlayingTicks() {
        ActivityTracker tracker = tracker();
        play(tracker, 600, true);
        // The tick that ends the loop was not sampled yet: ten minutes minus the last step.
        tracker.sample(true);
        assertEquals(600, tracker.secondsOn(LocalDate.of(2026, 11, 28)));
        assertEquals(600, tracker.totalSeconds());
        assertEquals(1, tracker.activeDays());
    }

    @Test
    void aPauseAddsNothingAndResumingDoesNotCountTheGap() {
        ActivityTracker tracker = tracker();
        play(tracker, 60, true);
        play(tracker, 300, false);
        play(tracker, 60, true);
        tracker.sample(true);
        // 60 s before the pause, 60 s after it; the first tick back only restarts the interval.
        long seconds = tracker.secondsOn(LocalDate.of(2026, 11, 28));
        assertTrue(seconds >= 119 && seconds <= 120, "seconds=" + seconds);
    }

    @Test
    void aSessionAcrossMidnightIsSplitBetweenTheDays() {
        now.set(at(2026, 11, 28, 23, 59, 0));
        ActivityTracker tracker = tracker();
        play(tracker, 180, true);
        tracker.sample(true);
        assertEquals(60, tracker.secondsOn(LocalDate.of(2026, 11, 28)));
        assertEquals(120, tracker.secondsOn(LocalDate.of(2026, 11, 29)));
        assertEquals(LocalDate.of(2026, 11, 29), tracker.today());
        assertEquals(2, tracker.currentStreak());
        assertEquals(2, tracker.activeDays());
    }

    @Test
    void aLongStallCountsOnlyTheCapNotTheSleep() {
        ActivityTracker tracker = tracker();
        tracker.sample(true);
        now.addAndGet(3 * 60 * 60 * 1000);
        tracker.sample(true);
        assertEquals(ActivityLedger.MAX_GAP_MILLIS / 1000, tracker.totalSeconds());
    }

    @Test
    void aClockThatGoesBackwardAddsNothing() {
        ActivityTracker tracker = tracker();
        tracker.sample(true);
        now.addAndGet(-10_000);
        tracker.sample(true);
        assertEquals(0, tracker.totalSeconds());
    }

    @Test
    void aCrashLosesLessThanAMinute() throws IOException {
        ActivityTracker tracker = tracker();
        play(tracker, 25 * 60, true);
        // The process dies here: nothing is flushed, the file is what the autosaves wrote.
        long played = tracker.totalSeconds();
        ActivityTracker restarted = tracker();
        long kept = restarted.totalSeconds();
        assertTrue(played - kept < 60, "played=" + played + " kept=" + kept);
        assertTrue(kept > 0);
        assertTrue(Files.readString(directory.resolve(ActivityTracker.FILE_NAME)).contains("2026-11-28"));
    }

    @Test
    void stoppingPlayWritesAtOnceAndFlushWritesTheRest() {
        ActivityTracker tracker = tracker();
        play(tracker, 5, true);
        tracker.sample(false);
        assertEquals(tracker.totalSeconds(), tracker().totalSeconds());
        play(tracker, 3, true);
        tracker.sample(true);
        tracker.flush();
        assertEquals(tracker.totalSeconds(), tracker().totalSeconds());
    }

    @Test
    void theFileKeepsWholeSecondsPerDayAndLeavesNoTemporaryFile() throws IOException {
        ActivityTracker tracker = tracker();
        play(tracker, 90, true);
        tracker.sample(true);
        tracker.flush();
        assertEquals("{\"version\":1,\"days\":{\"2026-11-28\":90}}\n",
            Files.readString(directory.resolve(ActivityTracker.FILE_NAME)));
        try (var files = Files.list(directory)) {
            assertEquals(1, files.count());
        }
    }

    @Test
    void aCorruptFileIsMovedAsideNotOverwritten() throws IOException {
        Path file = directory.resolve(ActivityTracker.FILE_NAME);
        Files.writeString(file, "{not json");
        ActivityTracker tracker = tracker();
        assertEquals(0, tracker.totalSeconds());
        assertTrue(Files.exists(directory.resolve(ActivityTracker.FILE_NAME + ".corrupt")));
        assertFalse(Files.exists(file));
        play(tracker, 2, true);
        tracker.sample(true);
        tracker.flush();
        assertEquals("{not json", Files.readString(directory.resolve(ActivityTracker.FILE_NAME + ".corrupt")));
    }

    @Test
    void badEntriesAreLeftOutAndGoodOnesKept() throws IOException {
        Files.writeString(directory.resolve(ActivityTracker.FILE_NAME),
            "{\"version\":1,\"days\":{\"2026-11-27\":100,\"nonsense\":5,\"2026-11-26\":-4,\"2026-11-25\":999999}}");
        ActivityTracker tracker = tracker();
        assertEquals(100, tracker.secondsOn(LocalDate.of(2026, 11, 27)));
        assertEquals(0, tracker.secondsOn(LocalDate.of(2026, 11, 26)));
        assertEquals(24 * 60 * 60, tracker.secondsOn(LocalDate.of(2026, 11, 25)));
    }

    @Test
    void theStreakEndsTodayOrYesterdayAndBreaksOnAGap() throws IOException {
        Files.writeString(directory.resolve(ActivityTracker.FILE_NAME),
            "{\"version\":1,\"days\":{\"2026-11-24\":10,\"2026-11-26\":10,\"2026-11-27\":10}}");
        ActivityTracker tracker = tracker();
        assertEquals(2, tracker.currentStreak());
        play(tracker, 2, true);
        tracker.sample(true);
        assertEquals(3, tracker.currentStreak());
    }

    @Test
    void fillReadsAStretchOfDays() throws IOException {
        Files.writeString(directory.resolve(ActivityTracker.FILE_NAME),
            "{\"version\":1,\"days\":{\"2026-11-27\":30,\"2026-11-28\":60}}");
        long[] seconds = new long[4];
        tracker().fill(LocalDate.of(2026, 11, 26), seconds);
        assertEquals(0, seconds[0]);
        assertEquals(30, seconds[1]);
        assertEquals(60, seconds[2]);
        assertEquals(0, seconds[3]);
    }

    @Test
    void midnightFollowsTheLocalZoneNotUtc() {
        ZoneId zone = ZoneId.of("Asia/Tokyo");
        now.set(at(2026, 11, 28, 14, 59, 30));
        ActivityTracker tracker = new ActivityTracker(directory, zone, now::get, Runnable::run);
        play(tracker, 60, true);
        tracker.sample(true);
        assertEquals(30, tracker.secondsOn(LocalDate.of(2026, 11, 28)));
        assertEquals(30, tracker.secondsOn(LocalDate.of(2026, 11, 29)));
    }
}
