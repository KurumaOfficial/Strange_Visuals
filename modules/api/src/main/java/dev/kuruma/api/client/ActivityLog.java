package dev.kuruma.api.client;

import java.time.LocalDate;

/**
 * Time played on this computer, counted per calendar day (ADR-0237).
 *
 * <p>The log lives in one file in the config directory and never leaves the machine. A feature feeds
 * it once per client tick through {@link #sample}; menus read the days. Client thread only.
 */
public interface ActivityLog {

    /** The day the heat map and the counters treat as the last one. */
    LocalDate today();

    /**
     * Reports that a client tick has happened.
     *
     * @param playing whether the player is in a world and the game is running (not paused)
     */
    void sample(boolean playing);

    /** Whole seconds played on {@code day}; zero for a day without play. */
    long secondsOn(LocalDate day);

    /**
     * Fills {@code seconds[i]} with the whole seconds played on {@code first} plus {@code i} days, for
     * every index of the array. Reads a stretch of days without making an object per day.
     */
    void fill(LocalDate first, long[] seconds);

    /** Whole seconds played over all days. */
    long totalSeconds();

    /** How many days have any play. */
    int activeDays();

    /** The longest run of consecutive days with play that ends today, or yesterday if today has none yet. */
    int currentStreak();

    /** Starts writing the log now instead of at the next autosave; the write is ordered after earlier ones. */
    void flush();
}
