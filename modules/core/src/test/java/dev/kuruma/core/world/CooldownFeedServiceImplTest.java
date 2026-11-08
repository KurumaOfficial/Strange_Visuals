package dev.kuruma.core.world;

import dev.kuruma.api.world.CooldownEvent;
import net.minecraft.resources.Identifier;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CooldownFeedServiceImplTest {
    private static final Identifier GROUP = Identifier.fromNamespaceAndPath("minecraft", "ender_pearl");

    @Test
    void drainsInReceiveOrder() {
        CooldownFeedServiceImpl feed = new CooldownFeedServiceImpl();
        feed.push(GROUP, 20);
        feed.push(Identifier.fromNamespaceAndPath("minecraft", "chorus_fruit"), 40);

        List<CooldownEvent> events = new ArrayList<>();
        feed.drain(events::add);

        assertEquals(2, events.size());
        assertEquals(GROUP, events.get(0).group());
        assertEquals(20, events.get(0).ticks());
        assertEquals("chorus_fruit", events.get(1).group().getPath());
        assertEquals(40, events.get(1).ticks());
        assertTrue(events.get(0).receivedAtMs() > 0L);
    }

    @Test
    void drainEmptiesQueue() {
        CooldownFeedServiceImpl feed = new CooldownFeedServiceImpl();
        feed.push(GROUP, 20);

        List<CooldownEvent> first = new ArrayList<>();
        feed.drain(first::add);
        List<CooldownEvent> second = new ArrayList<>();
        feed.drain(second::add);

        assertEquals(1, first.size());
        assertTrue(second.isEmpty());
    }

    @Test
    void clearDiscardsPending() {
        CooldownFeedServiceImpl feed = new CooldownFeedServiceImpl();
        feed.push(GROUP, 20);
        feed.clear();

        List<CooldownEvent> events = new ArrayList<>();
        feed.drain(events::add);

        assertTrue(events.isEmpty());
    }

    @Test
    void queueIsBounded() {
        CooldownFeedServiceImpl feed = new CooldownFeedServiceImpl();
        for (int i = 0; i < 100; i++) {
            feed.push(GROUP, i + 1);
        }

        List<CooldownEvent> events = new ArrayList<>();
        feed.drain(events::add);

        assertEquals(64, events.size());
        assertEquals(37, events.get(0).ticks());
        assertEquals(100, events.get(63).ticks());
    }
}
