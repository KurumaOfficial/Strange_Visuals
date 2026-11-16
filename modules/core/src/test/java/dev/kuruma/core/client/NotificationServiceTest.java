package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.network.chat.Component;
import org.junit.jupiter.api.Test;

class NotificationServiceTest {

    private final AtomicLong clock = new AtomicLong(1000);
    private final NotificationService notifications = new NotificationService(clock::get);

    @Test
    void theNewestExpiringLastComesFirst() {
        notifications.push(Component.literal("first"), 2000);
        clock.addAndGet(10);
        notifications.push(Component.literal("second"), 2000);
        assertEquals("second", notifications.visible(clock.get()).getFirst().text().getString());
    }

    @Test
    void atMostTwelveAreKeptAndTheOldestGoes() {
        for (int i = 0; i < 14; i++) {
            notifications.push(Component.literal("m" + i), 2000);
            clock.addAndGet(1);
        }
        assertEquals(NotificationService.CAPACITY, notifications.visible(clock.get()).size());
        assertEquals("m2", notifications.visible(clock.get()).getLast().text().getString());
    }

    @Test
    void anExpiredMessageStaysForItsFadeThenGoes() {
        notifications.push(Component.literal("short"), 100);
        assertEquals(1, notifications.visible(clock.get() + 100 + NotificationService.FADE_MILLIS).size());
        assertEquals(0, notifications.visible(clock.get() + 101 + NotificationService.FADE_MILLIS).size());
    }
}
