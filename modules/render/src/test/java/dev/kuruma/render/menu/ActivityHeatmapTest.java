package dev.kuruma.render.menu;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.client.ActivityLog;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ActivityHeatmapTest {

    /** Saturday. */
    private static final LocalDate TODAY = LocalDate.of(2026, 11, 28);

    private static class FakeLog implements ActivityLog {
        final Map<LocalDate, Long> days = new HashMap<>();
        int reads;

        @Override
        public LocalDate today() {
            return TODAY;
        }

        @Override
        public void sample(boolean playing) {
        }

        @Override
        public long secondsOn(LocalDate day) {
            return days.getOrDefault(day, 0L);
        }

        @Override
        public void fill(LocalDate first, long[] seconds) {
            reads++;
            for (int index = 0; index < seconds.length; index++) {
                seconds[index] = secondsOn(first.plusDays(index));
            }
        }

        @Override
        public long totalSeconds() {
            return days.values().stream().mapToLong(Long::longValue).sum();
        }

        @Override
        public int activeDays() {
            return days.size();
        }

        @Override
        public int currentStreak() {
            return 0;
        }

        @Override
        public void flush() {
        }
    }

    @Test
    void levelsFollowTheThresholds() {
        assertEquals(0, ActivityHeatmap.level(0));
        assertEquals(0, ActivityHeatmap.level(59));
        assertEquals(1, ActivityHeatmap.level(60));
        assertEquals(1, ActivityHeatmap.level(30 * 60 - 1));
        assertEquals(2, ActivityHeatmap.level(30 * 60));
        assertEquals(3, ActivityHeatmap.level(90 * 60));
        assertEquals(4, ActivityHeatmap.level(3 * 3600));
        assertEquals(4, ActivityHeatmap.level(24 * 3600));
    }

    @Test
    void theLastColumnHoldsTodayOnItsWeekdayRow() {
        ActivityHeatmap map = new ActivityHeatmap(new FakeLog(), 18);
        int today = map.todayCell();
        assertEquals(17, ActivityHeatmap.weekOf(today));
        assertEquals(5, ActivityHeatmap.rowOf(today));
        assertEquals(TODAY, map.dayAt(today));
        assertEquals(DayOfWeek.MONDAY, map.dayAt(0).getDayOfWeek());
        assertTrue(map.isFuture(today + 1));
        assertEquals(18 * 7, map.cells());
    }

    @Test
    void aSundayTodayFillsItsWholeColumn() {
        FakeLog log = new FakeLog() {
            @Override
            public LocalDate today() {
                return TODAY.plusDays(1);
            }
        };
        ActivityHeatmap map = new ActivityHeatmap(log, 4);
        assertEquals(4 * 7 - 1, map.todayCell());
        assertEquals(6, ActivityHeatmap.rowOf(map.todayCell()));
    }

    @Test
    void daysLandOnTheirCellsAndFeedTheSummary() {
        FakeLog log = new FakeLog();
        log.days.put(TODAY, 3600L);
        log.days.put(TODAY.minusDays(2), 5 * 3600L);
        log.days.put(TODAY.minusDays(30), 100 * 3600L);
        ActivityHeatmap map = new ActivityHeatmap(log, 18);
        assertEquals(3600, map.secondsAt(map.todayCell()));
        assertEquals(2, map.levelAt(map.todayCell()));
        assertEquals(4, map.levelAt(map.todayCell() - 2));
        assertEquals(3600 + 5 * 3600, map.weekSeconds());
        assertEquals(3600, map.todaySeconds());
        assertEquals(map.todayCell() - 30, map.bestCell());
        assertEquals(100 * 3600, map.bestSeconds());
    }

    @Test
    void theLogIsReadOncePerSecondUnlessForced() {
        FakeLog log = new FakeLog();
        ActivityHeatmap map = new ActivityHeatmap(log, 4);
        int initial = log.reads;
        map.refresh(1_000_000L, true);
        map.refresh(1_000_500L, false);
        assertEquals(initial + 1, log.reads);
        map.refresh(1_001_100L, false);
        assertEquals(initial + 2, log.reads);
        map.refresh(1_001_200L, true);
        assertEquals(initial + 3, log.reads);
    }

    @Test
    void aReadThatNeverHappenedIsAlwaysDue() {
        // A "never" marker of Long.MIN_VALUE overflowed the subtraction and made the first read wait for ever.
        assertTrue(ActivityHeatmap.due(-1, 1_000_000L, 1000));
        assertTrue(ActivityHeatmap.due(-1, 0, 1000));
        assertTrue(ActivityHeatmap.due(1_000_000L, 1_001_000L, 1000));
        assertTrue(!ActivityHeatmap.due(1_000_000L, 1_000_999L, 1000));
    }

    @Test
    void monthLabelsSitOverTheWeeksHoldingTheFirst() {
        ActivityHeatmap map = new ActivityHeatmap(new FakeLog(), 18);
        int labels = 0;
        for (int week = 0; week < 18; week++) {
            int month = map.monthStartingAt(week);
            if (month != 0) {
                labels++;
                LocalDate monday = map.dayAt(week * 7);
                assertTrue(monday.plusDays(6).getDayOfMonth() <= 7);
                assertEquals(monday.plusDays(6).getMonthValue(), month);
            }
        }
        // 18 weeks from late July to the end of November hold the first of four or five months.
        assertTrue(labels >= 4 && labels <= 5, "labels=" + labels);
    }

    @Test
    void theCellUnderThePointerIgnoresGapsAndTheFuture() {
        ActivityHeatmap map = new ActivityHeatmap(new FakeLog(), 18);
        float cell = 5;
        float gap = 1.5f;
        assertEquals(0, map.cellAt(10.5, 20.5, 10, 20, cell, gap));
        assertEquals(-1, map.cellAt(10 + 5.5, 20.5, 10, 20, cell, gap));
        assertEquals(1, map.cellAt(10.5, 20 + 6.6, 10, 20, cell, gap));
        assertEquals(-1, map.cellAt(9, 20.5, 10, 20, cell, gap));
        assertEquals(-1, map.cellAt(10.5, 20 + 7 * 6.5 + 1, 10, 20, cell, gap));
        int futureX = 17;
        double x = 10 + futureX * (cell + gap) + 1;
        assertEquals(17 * 7 + 5, map.cellAt(x, 20 + 5 * (cell + gap) + 1, 10, 20, cell, gap));
        assertEquals(-1, map.cellAt(x, 20 + 6 * (cell + gap) + 1, 10, 20, cell, gap));
        assertEquals(18 * cell + 17 * gap, map.width(cell, gap), 1e-6);
    }

    @Test
    void theRampStartsAtTheEmptyColourAndEndsOnTheAccent() {
        int[] colors = new int[ActivityHeatmap.LEVELS];
        ActivityHeatmap.ramp(0xFF202020, 0xFF40C060, colors);
        assertEquals(0xFF202020, colors[0]);
        assertEquals(0xFF40C060, colors[ActivityHeatmap.LEVELS - 1]);
        for (int level = 2; level < ActivityHeatmap.LEVELS; level++) {
            assertTrue((colors[level] >> 8 & 0xFF) > (colors[level - 1] >> 8 & 0xFF));
        }
    }

    @Test
    void zeroWeeksIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new ActivityHeatmap(new FakeLog(), 0));
    }
}
