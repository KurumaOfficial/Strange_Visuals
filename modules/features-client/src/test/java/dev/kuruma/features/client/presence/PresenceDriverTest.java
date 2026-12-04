package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.Test;

class PresenceDriverTest {

    private static final long START = 1_800_000_000_000L;

    private final AtomicLong clock = new AtomicLong(START);
    private final AtomicReference<LocalDate> date = new AtomicReference<>(LocalDate.of(2026, 12, 4));
    private final List<Presence> sent = new ArrayList<>();
    private SeasonChoice season = SeasonChoice.AUTO;
    private boolean animated = true;
    private int interval = 20;
    private boolean showAddress;
    private boolean showTime = true;

    private final PresenceDriver.Options options = new PresenceDriver.Options() {
        @Override
        public SeasonChoice season() {
            return season;
        }

        @Override
        public boolean animated() {
            return animated;
        }

        @Override
        public int intervalSeconds() {
            return interval;
        }

        @Override
        public boolean showAddress() {
            return showAddress;
        }

        @Override
        public boolean showTime() {
            return showTime;
        }
    };

    private final PresenceDriver driver = new PresenceDriver(options,
        key -> key.equals("discordrpc.details.server.address") ? "on %s" : key, sent::add, clock::get, date::get);

    @Test
    void nothingChangingSendsNothingMore() {
        driver.tick(PresenceState.MENU, null);
        assertEquals(1, sent.size());
        for (int tick = 0; tick < 100; tick++) {
            clock.addAndGet(50);
            driver.tick(PresenceState.MENU, null);
        }
        assertEquals(1, sent.size());
    }

    @Test
    void anUnchangedTickAllocatesNothing() {
        animated = false;
        driver.tick(PresenceState.SERVER, "play.example.org");
        for (int warm = 0; warm < 20_000; warm++) {
            driver.tick(PresenceState.SERVER, "play.example.org");
        }
        com.sun.management.ThreadMXBean threads =
            (com.sun.management.ThreadMXBean) java.lang.management.ManagementFactory.getThreadMXBean();
        long thread = Thread.currentThread().threadId();
        long before = threads.getThreadAllocatedBytes(thread);
        for (int tick = 0; tick < 200_000; tick++) {
            driver.tick(PresenceState.SERVER, "play.example.org");
        }
        long allocated = threads.getThreadAllocatedBytes(thread) - before;
        assertEquals(1, sent.size());
        assertTrue(allocated < 2_048, "allocated " + allocated + " bytes in 200000 unchanged ticks");
    }

    @Test
    void theFirstPresenceIsWinterInDecemberWithTheMenuState() {
        driver.tick(PresenceState.MENU, null);
        Presence first = sent.get(0);
        assertEquals("winter_1", first.largeImage());
        assertEquals("state_menu", first.smallImage());
        assertEquals("discordrpc.details.menu", first.details());
        assertEquals("discordrpc.frame.winter.1", first.state());
        assertEquals(START / 1000, first.startSeconds());
    }

    @Test
    void theFrameAdvancesEveryIntervalThroughAllFramesAndBack() {
        driver.tick(PresenceState.MENU, null);
        List<String> images = new ArrayList<>();
        images.add(sent.get(0).largeImage());
        for (int step = 1; step <= 5; step++) {
            clock.addAndGet(20_000);
            driver.tick(PresenceState.MENU, null);
            images.add(sent.get(sent.size() - 1).largeImage());
        }
        assertEquals(List.of("winter_1", "winter_2", "winter_3", "winter_4", "winter_1", "winter_2"), images);
        assertEquals(6, sent.size());
    }

    @Test
    void withoutAnimationTheFirstFrameStays() {
        animated = false;
        driver.tick(PresenceState.MENU, null);
        clock.addAndGet(500_000);
        driver.tick(PresenceState.MENU, null);
        assertEquals(1, sent.size());
        assertEquals("winter_1", sent.get(0).largeImage());
    }

    @Test
    void theSeasonFollowsTheDateAndCanBeFixed() {
        date.set(LocalDate.of(2027, 7, 1));
        driver.tick(PresenceState.MENU, null);
        assertEquals("summer_1", sent.get(0).largeImage());
        season = SeasonChoice.AUTUMN;
        driver.markDirty();
        driver.tick(PresenceState.MENU, null);
        assertEquals("autumn_1", sent.get(1).largeImage());
        assertEquals("discordrpc.large.autumn", sent.get(1).largeText());
        season = SeasonChoice.AUTO;
        driver.markDirty();
        driver.tick(PresenceState.MENU, null);
        assertEquals("summer_1", sent.get(2).largeImage());
    }

    @Test
    void aNewSeasonIsNoticedWhileTheGameRuns() {
        date.set(LocalDate.of(2027, 2, 28));
        animated = false;
        driver.tick(PresenceState.SINGLEPLAYER, null);
        assertEquals("winter_1", sent.get(0).largeImage());
        date.set(LocalDate.of(2027, 3, 1));
        clock.addAndGet(PresenceDriver.SEASON_CHECK_MILLIS - 1);
        driver.tick(PresenceState.SINGLEPLAYER, null);
        assertEquals(1, sent.size());
        clock.addAndGet(1);
        driver.tick(PresenceState.SINGLEPLAYER, null);
        assertEquals(2, sent.size());
        assertEquals("spring_1", sent.get(1).largeImage());
    }

    @Test
    void aNewStateRestartsTheElapsedTimeAndSwapsTheSmallPicture() {
        driver.tick(PresenceState.MENU, null);
        clock.addAndGet(5_000);
        driver.tick(PresenceState.SINGLEPLAYER, null);
        assertEquals(2, sent.size());
        assertEquals("state_single", sent.get(1).smallImage());
        assertEquals((START + 5_000) / 1000, sent.get(1).startSeconds());
        clock.addAndGet(5_000);
        driver.tick(PresenceState.SERVER, "play.example.org");
        assertEquals("state_server", sent.get(2).smallImage());
        assertEquals((START + 10_000) / 1000, sent.get(2).startSeconds());
    }

    @Test
    void theElapsedTimeCanBeSwitchedOff() {
        showTime = false;
        driver.tick(PresenceState.MENU, null);
        assertEquals(0, sent.get(0).startSeconds());
    }

    @Test
    void theAddressIsHiddenByDefaultAndShownOnRequest() {
        driver.tick(PresenceState.SERVER, "play.example.org");
        assertEquals("discordrpc.details.server", sent.get(0).details());
        showAddress = true;
        driver.markDirty();
        driver.tick(PresenceState.SERVER, "play.example.org");
        assertEquals(2, sent.size());
        assertEquals("on play.example.org", sent.get(1).details());
    }

    @Test
    void movingToAnotherServerSendsAgain() {
        showAddress = true;
        driver.tick(PresenceState.SERVER, "a.example.org");
        driver.tick(PresenceState.SERVER, "a.example.org");
        assertEquals(1, sent.size());
        driver.tick(PresenceState.SERVER, "b.example.org");
        assertEquals(2, sent.size());
    }
}
