package dev.kuruma.core.social;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MutableFriendServiceTest {
    @TempDir
    Path directory;

    @Test
    void persistsAndResolvesFriends() {
        Path file = directory.resolve("friends.json");
        UUID alexId = UUID.randomUUID();
        Function<UUID, String> resolver = id -> id.equals(alexId) ? "Alex" : null;
        MutableFriendService service = new MutableFriendService(file, resolver);

        assertTrue(service.friendNames().isEmpty());
        assertTrue(service.addFriend("Alex"));
        assertFalse(service.addFriend(" alex "));
        assertTrue(service.isFriend(alexId));
        assertFalse(service.isFriend(UUID.randomUUID()));
        assertEquals(List.of("Alex"), service.friendNames());

        MutableFriendService reloaded = new MutableFriendService(file, resolver);
        assertEquals(List.of("Alex"), reloaded.friendNames());
        assertTrue(reloaded.isFriend(alexId));

        assertTrue(service.removeFriend("ALEX"));
        assertFalse(service.removeFriend("Alex"));
        assertTrue(service.friendNames().isEmpty());
        assertTrue(new MutableFriendService(file, resolver).friendNames().isEmpty());
    }

    @Test
    void rejectsInvalidAndDuplicateNames() {
        MutableFriendService service = new MutableFriendService(
            directory.resolve("friends.json"),
            id -> null
        );

        assertFalse(service.addFriend(null));
        assertFalse(service.addFriend("   "));
        assertFalse(service.addFriend("x".repeat(33)));
        assertFalse(service.removeFriend("missing"));
        assertTrue(service.friendNames().isEmpty());
    }

    @Test
    void clearRemovesEveryFriend() {
        Path file = directory.resolve("friends.json");
        MutableFriendService service = new MutableFriendService(file, id -> null);
        service.addFriend("Alex");
        service.addFriend("Steve");

        service.clearFriends();

        assertTrue(service.friendNames().isEmpty());
        assertTrue(new MutableFriendService(file, id -> null).friendNames().isEmpty());
    }

    @Test
    void malformedFileLeavesAnEmptyList() throws IOException {
        Path file = directory.resolve("friends.json");
        Files.writeString(file, "{not-json");

        MutableFriendService service = new MutableFriendService(file, id -> null);

        assertTrue(service.friendNames().isEmpty());
        assertTrue(service.addFriend("Alex"));
        assertEquals(List.of("Alex"), service.friendNames());
    }

    @Test
    void rejectsNullPlayerId() {
        MutableFriendService service = new MutableFriendService(
            directory.resolve("friends.json"),
            id -> null
        );

        assertThrows(NullPointerException.class, () -> service.isFriend(null));
    }
}
