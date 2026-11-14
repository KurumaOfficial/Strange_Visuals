package dev.kuruma.core.activity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.activity.ActivityDay;
import dev.kuruma.api.activity.ActivityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Clock;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * In-memory play-time ledger with an off-thread atomic writer.
 *
 * <p>Time is accumulated per client tick and flushed at most every 15 seconds. A single-thread
 * executor performs the file write; the client thread only copies the dirty day map. Large clock
 * jumps (system sleep, debugger pause) are capped at one second per tick so the calendar cannot
 * gain hours from a single stalled frame.</p>
 */
public final class ActivityServiceImpl implements ActivityService, AutoCloseable {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/activity");
    private static final Gson GSON = new GsonBuilder()
        .setPrettyPrinting()
        .disableHtmlEscaping()
        .create();
    private static final long FLUSH_INTERVAL_MILLIS = 15_000L;
    private static final long MAX_TICK_GAP_MILLIS = 1_000L;

    private final Path file;
    private final Clock clock;
    private final Map<LocalDate, DayState> days = new HashMap<>();
    private final ScheduledExecutorService executor;
    private final AtomicBoolean flushQueued = new AtomicBoolean();
    private long lastTickMillis;
    private long lastFlushMillis;
    private LocalDate lastDay;
    private boolean dirty;
    private volatile boolean closed;

    /**
     * Creates the activity ledger with the system clock.
     *
     * @param file JSON path
     */
    public ActivityServiceImpl(Path file) {
        this(file, Clock.systemDefaultZone());
    }

    /**
     * Creates the activity ledger with an explicit clock.
     *
     * @param file  JSON path
     * @param clock clock used for dates and elapsed time
     */
    public ActivityServiceImpl(Path file, Clock clock) {
        this.file = Objects.requireNonNull(file, "file").toAbsolutePath();
        this.clock = Objects.requireNonNull(clock, "clock");
        this.executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "kuruma-activity-io");
            thread.setDaemon(true);
            return thread;
        });
        load();
    }

    @Override
    public void tick() {
        if (closed) {
            return;
        }
        long now = clock.millis();
        if (lastTickMillis == 0L) {
            lastTickMillis = now;
            lastFlushMillis = now;
            lastDay = LocalDate.now(clock);
            DayState today = days.computeIfAbsent(lastDay, ignored -> new DayState());
            if (today.sessions == 0) {
                today.sessions = 1;
                dirty = true;
            }
            return;
        }
        long delta = now - lastTickMillis;
        lastTickMillis = now;
        if (delta <= 0L) {
            return;
        }
        if (delta > MAX_TICK_GAP_MILLIS) {
            delta = MAX_TICK_GAP_MILLIS;
        }
        LocalDate today = LocalDate.now(clock);
        DayState state = days.computeIfAbsent(today, ignored -> new DayState());
        if (!today.equals(lastDay)) {
            lastDay = today;
            state.sessions++;
        } else if (state.sessions == 0) {
            state.sessions = 1;
        }
        state.millis += delta;
        dirty = true;
        if (now - lastFlushMillis >= FLUSH_INTERVAL_MILLIS) {
            flush();
        }
    }

    @Override
    public void flush() {
        if (!dirty || closed) {
            return;
        }
        if (!flushQueued.compareAndSet(false, true)) {
            return;
        }
        FlushSnapshot snapshot = snapshot();
        if (snapshot == null) {
            flushQueued.set(false);
            return;
        }
        dirty = false;
        lastFlushMillis = clock.millis();
        executor.execute(() -> {
            try {
                write(snapshot);
            } finally {
                flushQueued.set(false);
            }
        });
    }

    @Override
    public long totalMillis() {
        long total = 0L;
        for (DayState state : days.values()) {
            total += state.millis;
        }
        return total;
    }

    @Override
    public ActivityDay day(LocalDate date) {
        Objects.requireNonNull(date, "date");
        DayState state = days.get(date);
        return state == null
            ? new ActivityDay(date, 0L, 0)
            : new ActivityDay(date, state.millis, state.sessions);
    }

    @Override
    public List<ActivityDay> days() {
        List<ActivityDay> result = new ArrayList<>(days.size());
        for (Map.Entry<LocalDate, DayState> entry : days.entrySet()) {
            DayState state = entry.getValue();
            result.add(new ActivityDay(entry.getKey(), state.millis, state.sessions));
        }
        result.sort((first, second) -> first.date().compareTo(second.date()));
        return List.copyOf(result);
    }

    @Override
    public void close() {
        if (closed) {
            return;
        }
        if (dirty) {
            FlushSnapshot snapshot = snapshot();
            if (snapshot != null) {
                dirty = false;
                executor.execute(() -> write(snapshot));
            }
        }
        closed = true;
        executor.shutdown();
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            executor.shutdownNow();
        }
    }

    private FlushSnapshot snapshot() {
        if (days.isEmpty()) {
            return null;
        }
        Map<String, PersistedDay> copy = new HashMap<>(days.size());
        for (Map.Entry<LocalDate, DayState> entry : days.entrySet()) {
            DayState state = entry.getValue();
            copy.put(entry.getKey().toString(), new PersistedDay(state.millis, state.sessions));
        }
        return new FlushSnapshot(Map.copyOf(copy));
    }

    private void write(FlushSnapshot snapshot) {
        JsonObject root = new JsonObject();
        root.addProperty("schemaVersion", 1);
        JsonObject daysObject = new JsonObject();
        for (Map.Entry<String, PersistedDay> entry : snapshot.days().entrySet()) {
            JsonObject day = new JsonObject();
            day.addProperty("millis", entry.getValue().millis());
            day.addProperty("sessions", entry.getValue().sessions());
            daysObject.add(entry.getKey(), day);
        }
        root.add("days", daysObject);
        try {
            Path parent = file.getParent();
            if (parent == null) {
                parent = Path.of(".");
            }
            Files.createDirectories(parent);
            Path temporary = Files.createTempFile(parent, ".kuruma-activity-", ".tmp");
            try {
                Files.writeString(temporary, GSON.toJson(root), StandardCharsets.UTF_8);
                moveAtomically(temporary, file);
            } finally {
                Files.deleteIfExists(temporary);
            }
        } catch (IOException exception) {
            LOGGER.error("Cannot write activity ledger {}", file, exception);
        }
    }

    private void load() {
        if (!Files.isRegularFile(file)) {
            return;
        }
        try {
            JsonElement parsed = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8));
            if (!parsed.isJsonObject()) {
                LOGGER.error("Activity ledger {} is not a JSON object", file);
                return;
            }
            JsonElement daysElement = parsed.getAsJsonObject().get("days");
            if (daysElement == null || !daysElement.isJsonObject()) {
                LOGGER.error("Activity ledger {} has no 'days' object", file);
                return;
            }
            for (Map.Entry<String, JsonElement> entry : daysElement.getAsJsonObject().entrySet()) {
                LocalDate date;
                try {
                    date = LocalDate.parse(entry.getKey());
                } catch (RuntimeException exception) {
                    LOGGER.warn("Ignoring invalid activity date '{}'", entry.getKey());
                    continue;
                }
                if (!entry.getValue().isJsonObject()) {
                    continue;
                }
                JsonObject dayObject = entry.getValue().getAsJsonObject();
                long millis = readLong(dayObject, "millis");
                int sessions = (int) Math.min(Integer.MAX_VALUE, readLong(dayObject, "sessions"));
                if (millis > 0L) {
                    days.put(date, new DayState(millis, Math.max(0, sessions)));
                }
            }
        } catch (IOException | JsonParseException | IllegalStateException exception) {
            LOGGER.error("Cannot read activity ledger {}", file, exception);
        }
    }

    private static long readLong(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element != null && element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
            return Math.max(0L, element.getAsLong());
        }
        return 0L;
    }

    private static void moveAtomically(Path source, Path target) throws IOException {
        try {
            Files.move(
                source,
                target,
                StandardCopyOption.ATOMIC_MOVE,
                StandardCopyOption.REPLACE_EXISTING
            );
        } catch (AtomicMoveNotSupportedException exception) {
            Files.move(source, target, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private static final class DayState {
        private long millis;
        private int sessions;

        private DayState() {
        }

        private DayState(long millis, int sessions) {
            this.millis = millis;
            this.sessions = sessions;
        }
    }

    private record PersistedDay(long millis, int sessions) {
    }

    private record FlushSnapshot(Map<String, PersistedDay> days) {
    }
}
