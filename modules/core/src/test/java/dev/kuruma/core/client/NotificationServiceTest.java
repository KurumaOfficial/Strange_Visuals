package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import dev.kuruma.api.client.Notifications;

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
    void structuredPresentationUsesTheSameFeedAndRetainsTheOriginalText() {
        var style = new Notifications.Presentation(Notifications.Kind.WARNING, "armor.helmet",
            Component.literal("Armor"), Component.literal("Helmet is almost broken"));
        notifications.push(Component.literal("Helmet"), 300, style);
        clock.incrementAndGet();
        notifications.push(Component.literal("Unstructured"), 300);

        var visible = notifications.visible(clock.get());
        assertEquals("Unstructured", visible.getFirst().text().getString());
        assertNull(visible.getFirst().presentation());
        assertEquals("Helmet", visible.getLast().text().getString());
        assertEquals(style, visible.getLast().presentation());
    }

    @Test
    void anExpiredMessageStaysForItsFadeThenGoes() {
        notifications.push(Component.literal("short"), 100);
        assertEquals(1, notifications.visible(clock.get() + 100 + NotificationService.FADE_MILLIS).size());
        assertEquals(0, notifications.visible(clock.get() + 101 + NotificationService.FADE_MILLIS).size());
    }
}
