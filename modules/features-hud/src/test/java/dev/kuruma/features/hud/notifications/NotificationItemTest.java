package dev.kuruma.features.hud.notifications;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NotificationItemTest {
    @Test
    void fadesInAndOutOverThreeHundredMilliseconds() {
        NotificationItem item = new NotificationItem(
            "Module ",
            "TotemPop",
            " - enabled!",
            0xFF55FF55,
            1000L,
            false
        );
        long created = item.createdAt();

        assertEquals(1.0f, item.alpha(created + 300L), 1.0e-6);
        item.beginRemove(created + 300L);
        assertEquals(0.5f, item.alpha(created + 450L), 1.0e-6);
        assertFalse(item.finished(created + 599L));
        assertTrue(item.finished(created + 600L));
        assertEquals(created + 1000L, item.removeTime());
    }

    @Test
    void sampleNeverExpiresByTime() {
        NotificationItem sample = new NotificationItem(
            "Example Notification",
            "",
            "",
            0xFF55FF55,
            Long.MAX_VALUE,
            true
        );

        assertTrue(sample.sample());
        assertEquals(Long.MAX_VALUE, sample.removeTime());
        assertEquals(1.0f, sample.alpha(sample.createdAt() + 300L), 1.0e-6);
        assertFalse(sample.finished(Long.MAX_VALUE - 1L));
    }
}
