package dev.kuruma.core.social;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EmptyFriendServiceTest {
    private final EmptyFriendService service = new EmptyFriendService();

    @Test
    void reportsEveryPlayerAsNonFriend() {
        assertFalse(service.isFriend(UUID.randomUUID()));
    }

    @Test
    void rejectsNullPlayerId() {
        assertThrows(NullPointerException.class, () -> service.isFriend(null));
    }
}
