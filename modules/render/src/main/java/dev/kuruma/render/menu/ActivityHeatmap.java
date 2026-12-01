package dev.kuruma.render.menu;

import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.render.Argb;
import dev.kuruma.render.Draw;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;

/**
 * The play-time calendar every menu style shows (ADR-0237): one column per week, Monday at the
 * top, the last column holding today. A cell's colour is one of five levels by the day's play time.
 *
 * <p>The component owns the numbers and the cells; a style draws the title, the month and weekday
 * labels and the summary in its own font, and gives the cells its own colours and size. The days
 * are read into arrays once a second (and when the menu opens), so a frame allocates nothing.
 */
public final class ActivityHeatmap {

    /** Seconds from which a day reaches level 1, 2, 3 and 4; below the first it is empty. */
    private static final long[] LEVEL_FROM = {60, 30 * 60, 90 * 60, 3 * 60 * 60};
    /** Levels, empty included. */
    public static final int LEVELS = LEVEL_FROM.length + 1;
    private static final long REFRESH_MILLIS = 1000;
    private static final int DAYS_PER_WEEK = 7;

    private final ActivityLog log;
    private final int weeks;
    private final long[] seconds;
    private LocalDate today;
    private LocalDate first;
    /** When the days were last read; negative before the first read, so no subtraction can overflow. */
    private long refreshedAt = -1;
    private long weekSeconds;
    private long bestSeconds;
    private int bestCell = -1;

    /** @param weeks columns shown, at least one */
    public ActivityHeatmap(ActivityLog log, int weeks) {
        this.log = Objects.requireNonNull(log, "log");
        if (weeks < 1) {
            throw new IllegalArgumentException("weeks must be at least 1: " + weeks);
        }
        this.weeks = weeks;
        this.seconds = new long[weeks * DAYS_PER_WEEK];
        refresh(true);
    }

    /** The level of a day with {@code seconds} of play: 0 for none up to {@code LEVELS - 1}. */
    public static int level(long seconds) {
        int level = 0;
        while (level < LEVEL_FROM.length && seconds >= LEVEL_FROM[level]) {
            level++;
        }
        return level;
    }

    /** The Monday of the first column when the last column holds {@code today}. */
    public static LocalDate firstDay(LocalDate today, int weeks) {
        return today.with(DayOfWeek.MONDAY).minusWeeks(weeks - 1L);
    }

    /**
     * The colours of the levels, from an empty cell to the strongest: the empty colour first, then
     * the accent at growing strength over it. Fills {@code into}, which must have {@link #LEVELS} slots.
     */
    public static void ramp(int empty, int accent, int[] into) {
        into[0] = empty;
        for (int level = 1; level < LEVELS; level++) {
            into[level] = Argb.mix(empty, accent, 0.28f + 0.72f * (level - 1) / (LEVELS - 2));
        }
    }

    /** Re-reads the log when a second has passed since the last reading (or {@code force}). */
    public void refresh(boolean force) {
        refresh(System.currentTimeMillis(), force);
    }

    /** Whether a read made at {@code last} (negative: never) is older than {@code every} milliseconds at {@code now}. */
    static boolean due(long last, long now, long every) {
        return last < 0 || now - last >= every;
    }

    void refresh(long nowMillis, boolean force) {
        if (!force && !due(refreshedAt, nowMillis, REFRESH_MILLIS)) {
            return;
        }
        refreshedAt = nowMillis;
        today = log.today();
        first = firstDay(today, weeks);
        log.fill(first, seconds);
        weekSeconds = 0;
        bestSeconds = 0;
        bestCell = -1;
        for (int cell = 0; cell < seconds.length; cell++) {
            if (isFuture(cell)) {
                continue;
            }
            if (seconds[cell] > bestSeconds) {
                bestSeconds = seconds[cell];
                bestCell = cell;
            }
            if (cell >= todayCell() - 6) {
                weekSeconds += seconds[cell];
            }
        }
    }

    public int weeks() {
        return weeks;
    }

    public int cells() {
        return seconds.length;
    }

    /** The cell of today; column {@code weeks - 1}, row by the weekday. */
    public int todayCell() {
        return (int) ChronoUnit.DAYS.between(first, today);
    }

    /** Whether the cell is after today: the last column's lower rows, not drawn. */
    public boolean isFuture(int cell) {
        return cell > todayCell();
    }

    public long secondsAt(int cell) {
        return seconds[cell];
    }

    public int levelAt(int cell) {
        return level(seconds[cell]);
    }

    /** The date of a cell; makes an object, so only for the cell under the pointer. */
    public LocalDate dayAt(int cell) {
        return first.plusDays(cell);
    }

    public static int weekOf(int cell) {
        return cell / DAYS_PER_WEEK;
    }

    public static int rowOf(int cell) {
        return cell % DAYS_PER_WEEK;
    }

    /**
     * The month (1 to 12) whose first day falls in column {@code week}, or 0 when none does: where a
     * style puts a month label.
     */
    public int monthStartingAt(int week) {
        LocalDate sunday = first.plusWeeks(week).plusDays(DAYS_PER_WEEK - 1L);
        return sunday.getDayOfMonth() <= DAYS_PER_WEEK ? sunday.getMonthValue() : 0;
    }

    /** Seconds played over the last seven days, today included. */
    public long weekSeconds() {
        return weekSeconds;
    }

    public long todaySeconds() {
        return seconds[todayCell()];
    }

    /** The most played day within the window, or {@code -1} when none was played. */
    public int bestCell() {
        return bestCell;
    }

    public long bestSeconds() {
        return bestSeconds;
    }

    public long totalSeconds() {
        return log.totalSeconds();
    }

    public int activeDays() {
        return log.activeDays();
    }

    public int streak() {
        return log.currentStreak();
    }

    /** The width of the grid for a cell size and gap. */
    public float width(float cell, float gap) {
        return weeks * cell + (weeks - 1) * gap;
    }

    public float height(float cell, float gap) {
        return DAYS_PER_WEEK * cell + (DAYS_PER_WEEK - 1) * gap;
    }

    /** The cell under a point, or {@code -1} (a gap, outside the grid, or a day after today). */
    public int cellAt(double mouseX, double mouseY, float x, float y, float cell, float gap) {
        double column = (mouseX - x) / (cell + gap);
        double row = (mouseY - y) / (cell + gap);
        if (mouseX < x || mouseY < y || column >= weeks || row >= DAYS_PER_WEEK) {
            return -1;
        }
        int week = (int) column;
        int day = (int) row;
        boolean inGapX = mouseX - x - week * (cell + gap) > cell;
        boolean inGapY = mouseY - y - day * (cell + gap) > cell;
        int index = week * DAYS_PER_WEEK + day;
        return inGapX || inGapY || isFuture(index) ? -1 : index;
    }

    /**
     * Draws the cells; {@code colors} are the {@link #LEVELS} level colours, and {@code selected} is
     * the cell to outline in {@code outline} (or {@code -1}).
     */
    public void draw(GuiGraphics graphics, float x, float y, float cell, float gap, float radius,
                     int[] colors, int selected, int outline) {
        for (int index = 0; index < seconds.length; index++) {
            if (isFuture(index)) {
                break;
            }
            float cellX = x + weekOf(index) * (cell + gap);
            float cellY = y + rowOf(index) * (cell + gap);
            Draw.roundRect(graphics, cellX, cellY, cell, cell, radius, colors[levelAt(index)]);
            if (index == selected) {
                Draw.outline(graphics, cellX - 0.5f, cellY - 0.5f, cell + 1, cell + 1, radius + 0.5f, 1, outline);
            }
        }
    }
}
