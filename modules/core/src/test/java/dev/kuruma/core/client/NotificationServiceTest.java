package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NotificationServiceTest {

    private final NotificationService notifications = new NotificationService();

    @Test
    void messagesAreShownOldestFirst() {
        notifications.push("first");
        notifications.push("second");

        assertEquals(List.of("first", "second"), List.copyOf(notifications.visible()));
    }

    @Test
    void theQueueIsBoundedAndDropsTheOldest() {
        for (int index = 0; index < NotificationService.CAPACITY + 2; index++) {
            notifications.push("m" + index);
        }

        assertEquals(NotificationService.CAPACITY, notifications.visible().size());
        assertEquals("m2", notifications.visible().get(0));
    }

    @Test
    void aMessageDisappearsAfterItsLifetime() {
        notifications.push("short");

        for (int tick = 0; tick < NotificationService.LIFETIME_TICKS - 1; tick++) {
            notifications.tick();
        }
        assertEquals(1, notifications.visible().size());

        notifications.tick();
        assertTrue(notifications.visible().isEmpty());
    }

    @Test
    void theVisibleListIsRebuiltOnlyAfterAChange() {
        notifications.push("one");
        List<String> first = notifications.visible();
        List<String> second = notifications.visible();

        assertTrue(first == second, "the same prepared list is handed out until something changes");
    }
}
