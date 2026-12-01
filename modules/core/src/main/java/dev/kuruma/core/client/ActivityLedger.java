package dev.kuruma.core.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Map;
import java.util.TreeMap;

/**
 * The per-day play time and the rule that accrues it (ADR-0237).
 *
 * <p>An interval between two samples counts only when the player was playing at both ends, so a
 * pause, a closed world or the time before the first tick adds nothing. An interval is cut at
 * local midnight, so a session across midnight is split between the two days. A gap longer than
 * {@link #MAX_GAP_MILLIS} is a stall or a sleeping computer, not play: it adds only the cap.
 */
final class ActivityLedger {

    /** The longest interval one sample adds: a hitch inside a game, not a suspended machine. */
    static final long MAX_GAP_MILLIS = 5_000;
    /** The file's schema, written so a later layout can be told apart. */
    static final int VERSION = 1;
    /** A day cannot hold more than this: a bad file value is cut to it. */
    private static final long DAY_SECONDS = 24L * 60 * 60;

    private final ZoneId zone;
    private final Map<LocalDate, Long> millis = new TreeMap<>();
    private long lastSample = -1;
    private boolean lastPlaying;
    private boolean dirty;
    private long totalMillis;
    private int version;
    private int streakVersion = -1;
    private LocalDate streakDay;
    private int streak;

    ActivityLedger(ZoneId zone) {
        this.zone = zone;
    }

    /**
     * Records a tick at {@code now} (epoch milliseconds).
     *
     * @return whether the player has just stopped playing: the moment worth saving
     */
    boolean sample(long now, boolean playing) {
        boolean stopped = lastPlaying && !playing;
        if (lastSample >= 0 && playing && lastPlaying && now > lastSample) {
            add(lastSample, Math.min(now, lastSample + MAX_GAP_MILLIS));
        }
        lastSample = now;
        lastPlaying = playing;
        return stopped;
    }

    private void add(long from, long to) {
        long start = from;
        while (start < to) {
            LocalDate day = dayOf(start);
            long midnight = day.plusDays(1).atStartOfDay(zone).toInstant().toEpochMilli();
            long end = Math.min(to, midnight);
            millis.merge(day, end - start, Long::sum);
            totalMillis += end - start;
            start = end;
        }
        dirty = true;
        version++;
    }

    LocalDate dayOf(long epochMillis) {
        return LocalDate.ofInstant(Instant.ofEpochMilli(epochMillis), zone);
    }

    boolean dirty() {
        return dirty;
    }

    void saved() {
        dirty = false;
    }

    long seconds(LocalDate day) {
        return millis.getOrDefault(day, 0L) / 1000;
    }

    void fill(LocalDate first, long[] seconds) {
        for (int index = 0; index < seconds.length; index++) {
            seconds[index] = seconds(first.plusDays(index));
        }
    }

    long totalSeconds() {
        return totalMillis / 1000;
    }

    int activeDays() {
        int count = 0;
        for (long value : millis.values()) {
            if (value >= 1000) {
                count++;
            }
        }
        return count;
    }

    /** The run of days with play ending at {@code today}, or at yesterday while today is still empty. */
    int streak(LocalDate today) {
        if (streakVersion == version && today.equals(streakDay)) {
            return streak;
        }
        LocalDate day = seconds(today) > 0 ? today : today.minusDays(1);
        int run = 0;
        while (seconds(day) > 0) {
            run++;
            day = day.minusDays(1);
        }
        streakVersion = version;
        streakDay = today;
        streak = run;
        return run;
    }

    /** The file's content: {@code {"version":1,"days":{"2026-11-28":3600}}} with whole seconds. */
    String toJson() {
        JsonObject days = new JsonObject();
        for (Map.Entry<LocalDate, Long> entry : millis.entrySet()) {
            long seconds = entry.getValue() / 1000;
            if (seconds > 0) {
                days.add(entry.getKey().toString(), new JsonPrimitive(seconds));
            }
        }
        JsonObject root = new JsonObject();
        root.add("version", new JsonPrimitive(VERSION));
        root.add("days", days);
        return root.toString() + "\n";
    }

    /**
     * Replaces the days with those in {@code root}.
     *
     * @return how many entries were not usable and were left out
     */
    int load(JsonObject root) {
        millis.clear();
        totalMillis = 0;
        int rejected = 0;
        if (!(root.get("days") instanceof JsonObject days)) {
            return 1;
        }
        for (Map.Entry<String, JsonElement> entry : days.entrySet()) {
            try {
                LocalDate day = LocalDate.parse(entry.getKey());
                long seconds = entry.getValue().getAsLong();
                if (seconds <= 0) {
                    rejected++;
                    continue;
                }
                long kept = Math.min(seconds, DAY_SECONDS) * 1000;
                millis.put(day, kept);
                totalMillis += kept;
            } catch (RuntimeException bad) {
                // A date or a number the file should not have: the entry is dropped and counted.
                rejected++;
            }
        }
        version++;
        return rejected;
    }
}
