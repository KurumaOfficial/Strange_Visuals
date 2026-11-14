package dev.kuruma.core.activity;

import dev.kuruma.api.activity.ActivityDay;
import dev.kuruma.core.activity.ActivityServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ActivityServiceImplTest {
    @Test
    void accumulatesAndPersistsDailyTime(@TempDir Path tempDir) throws IOException {
        MutableClock clock = new MutableClock(Instant.parse("2026-11-14T10:00:00Z"));
        Path file = tempDir.resolve("activity.json");
        ActivityServiceImpl service = new ActivityServiceImpl(file, clock);
        service.tick();
        for (int index = 0; index < 65; index++) {
            clock.advanceMillis(1_000L);
            service.tick();
        }
        assertEquals(65_000L, service.totalMillis());
        ActivityDay today = service.day(LocalDate.of(2026, 11, 14));
        assertEquals(65_000L, today.millis());
        assertEquals(1, today.sessions());
        service.close();

        ActivityServiceImpl reloaded = new ActivityServiceImpl(file, clock);
        assertEquals(65_000L, reloaded.totalMillis());
        assertEquals(1, reloaded.days().size());
        reloaded.close();
    }

    @Test
    void largeClockJumpIsCapped(@TempDir Path tempDir) {
        MutableClock clock = new MutableClock(Instant.parse("2026-11-14T10:00:00Z"));
        ActivityServiceImpl service = new ActivityServiceImpl(
            tempDir.resolve("activity.json"),
            clock
        );
        service.tick();
        clock.advanceMillis(3_600_000L);
        service.tick();
        assertEquals(1_000L, service.totalMillis());
        service.close();
    }

    @Test
    void rollsOverToTheNextDay(@TempDir Path tempDir) {
        MutableClock clock = new MutableClock(Instant.parse("2026-11-14T23:59:30Z"));
        ActivityServiceImpl service = new ActivityServiceImpl(
            tempDir.resolve("activity.json"),
            clock
        );
        service.tick();
        clock.advanceMillis(60_000L);
        service.tick();
        clock.advanceMillis(60_000L);
        service.tick();
        assertEquals(2, service.days().size());
        assertTrue(service.day(LocalDate.of(2026, 11, 15)).sessions() >= 1);
        service.close();
    }

    @Test
    void corruptLedgerStartsEmpty(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("activity.json");
        Files.writeString(file, "{broken");
        ActivityServiceImpl service = new ActivityServiceImpl(file, Clock.systemUTC());
        assertEquals(0L, service.totalMillis());
        assertTrue(service.days().isEmpty());
        service.close();
    }

    private static final class MutableClock extends Clock {
        private Instant instant;
        private final ZoneId zone = ZoneOffset.UTC;

        private MutableClock(Instant instant) {
            this.instant = instant;
        }

        private void advanceMillis(long millis) {
            instant = instant.plusMillis(millis);
        }

        @Override
        public ZoneId getZone() {
            return zone;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return instant;
        }
    }
}
