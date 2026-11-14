package dev.kuruma.api.activity;

import java.time.LocalDate;
import java.util.List;

/**
 * Client play-time ledger backed by {@code config/kuruma/activity.json}.
 *
 * <p>The core ticks this service once per client tick while the game is running. Time is accumulated
 * in memory and flushed off-thread at most every 15 seconds and on shutdown. Implementations are
 * client-thread confined for reads and {@link #tick()}; persistence happens on a dedicated IO
 * thread.</p>
 */
public interface ActivityService {
    /**
     * Accumulates the time elapsed since the previous tick.
     */
    void tick();

    /**
     * Schedules a flush of dirty activity data, or returns immediately when clean.
     */
    void flush();

    /**
     * Returns total accumulated play time in milliseconds.
     *
     * @return total play time
     */
    long totalMillis();

    /**
     * Returns the activity for one date, or a zero record when the date has no entry.
     *
     * @param date calendar date
     * @return activity record
     */
    ActivityDay day(LocalDate date);

    /**
     * Returns all recorded days sorted by date.
     *
     * @return immutable day snapshot
     */
    List<ActivityDay> days();
}
