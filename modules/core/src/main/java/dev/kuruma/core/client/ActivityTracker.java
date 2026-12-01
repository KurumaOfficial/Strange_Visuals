package dev.kuruma.core.client;

import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.ActivityLog;
import dev.kuruma.core.config.AtomicFiles;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.LongSupplier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Play time per day on this computer, kept in one file in the config directory (ADR-0237).
 *
 * <p>Nothing is sent anywhere. The file is replaced atomically on the IO thread, at most
 * {@value #AUTOSAVE_MILLIS} ms after the last change and at once when play stops, so a crash loses
 * well under a minute. A file that cannot be read is moved aside (never overwritten), and counting
 * starts empty.
 */
public final class ActivityTracker implements ActivityLog {

    /** The longest time a change waits before it is written; under the minute the owner allows to lose. */
    static final long AUTOSAVE_MILLIS = 30_000;
    static final String FILE_NAME = "activity.json";
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/activity");

    private final Path file;
    private final LongSupplier clock;
    private final Executor io;
    private final ActivityLedger ledger;
    private long lastSaveRequest;
    private volatile boolean writeFailed;

    /**
     * @param directory the config directory that holds {@value #FILE_NAME}
     * @param zone the time zone whose midnight ends a day
     * @param clock epoch milliseconds
     * @param io runs the file writes in order
     */
    public ActivityTracker(Path directory, ZoneId zone, LongSupplier clock, Executor io) {
        this.file = Objects.requireNonNull(directory, "directory").resolve(FILE_NAME);
        this.clock = Objects.requireNonNull(clock, "clock");
        this.io = Objects.requireNonNull(io, "io");
        this.ledger = new ActivityLedger(Objects.requireNonNull(zone, "zone"));
        this.lastSaveRequest = clock.getAsLong();
        read();
    }

    private void read() {
        if (Files.notExists(file)) {
            return;
        }
        try {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            int rejected = ledger.load(JsonParser.parseString(text).getAsJsonObject());
            if (rejected > 0) {
                LOGGER.warn("Left out {} unusable entries of {}", rejected, file);
            }
        } catch (IOException | JsonParseException | IllegalStateException failure) {
            Path aside = file.resolveSibling(FILE_NAME + ".corrupt");
            LOGGER.warn("Could not read {}; moving it to {} and counting from zero", file, aside, failure);
            try {
                Files.move(file, aside, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException moveFailure) {
                LOGGER.warn("Could not move {} aside", file, moveFailure);
            }
        }
    }

    @Override
    public LocalDate today() {
        return ledger.dayOf(clock.getAsLong());
    }

    @Override
    public void sample(boolean playing) {
        long now = clock.getAsLong();
        boolean stopped = ledger.sample(now, playing);
        if ((ledger.dirty() || writeFailed) && (stopped || now - lastSaveRequest >= AUTOSAVE_MILLIS)) {
            save(now);
        }
    }

    @Override
    public long secondsOn(LocalDate day) {
        return ledger.seconds(day);
    }

    @Override
    public void fill(LocalDate first, long[] seconds) {
        ledger.fill(first, seconds);
    }

    @Override
    public long totalSeconds() {
        return ledger.totalSeconds();
    }

    @Override
    public int activeDays() {
        return ledger.activeDays();
    }

    @Override
    public int currentStreak() {
        return ledger.streak(today());
    }

    @Override
    public void flush() {
        if (ledger.dirty()) {
            save(clock.getAsLong());
        }
    }

    private void save(long now) {
        lastSaveRequest = now;
        String content = ledger.toJson();
        ledger.saved();
        io.execute(() -> write(content));
    }

    private void write(String content) {
        try {
            AtomicFiles.write(file, content);
            writeFailed = false;
        } catch (IOException failure) {
            if (!writeFailed) {
                LOGGER.warn("Could not write the play time to {}; it is tried again at the next autosave", file, failure);
            }
            writeFailed = true;
        }
    }
}
