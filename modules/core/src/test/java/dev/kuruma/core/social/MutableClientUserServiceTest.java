package dev.kuruma.core.social;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MutableClientUserServiceTest {
    @TempDir
    Path directory;

    @Test
    void persistsAndMatchesNamesCaseInsensitively() {
        Path file = directory.resolve("client-users.json");
        MutableClientUserService service = new MutableClientUserService(file);

        assertTrue(service.clientUsers().isEmpty());
        assertTrue(service.addClientUser("Alex"));
        assertFalse(service.addClientUser(" alex "));
        assertTrue(service.isClientUser("ALEX"));
        assertFalse(service.isClientUser("Steve"));
        assertEquals(List.of("Alex"), service.clientUsers());

        assertEquals(
            List.of("Alex"),
            new MutableClientUserService(file).clientUsers()
        );
        assertTrue(service.removeClientUser("alex"));
        assertFalse(service.removeClientUser("Alex"));
        assertTrue(service.clientUsers().isEmpty());
    }

    @Test
    void rejectsInvalidNames() {
        MutableClientUserService service = new MutableClientUserService(
            directory.resolve("client-users.json")
        );

        assertFalse(service.addClientUser(null));
        assertFalse(service.addClientUser("   "));
        assertFalse(service.addClientUser("x".repeat(33)));
        assertFalse(service.removeClientUser("missing"));
    }

    @Test
    void clearRemovesEveryUser() {
        Path file = directory.resolve("client-users.json");
        MutableClientUserService service = new MutableClientUserService(file);
        service.addClientUser("Alex");
        service.addClientUser("Steve");

        service.clearClientUsers();

        assertTrue(service.clientUsers().isEmpty());
        assertTrue(new MutableClientUserService(file).clientUsers().isEmpty());
    }

    @Test
    void malformedFileLeavesAnEmptyList() throws IOException {
        Path file = directory.resolve("client-users.json");
        Files.writeString(file, "{not-json");

        MutableClientUserService service = new MutableClientUserService(file);

        assertTrue(service.clientUsers().isEmpty());
        assertTrue(service.addClientUser("Alex"));
        assertEquals(List.of("Alex"), service.clientUsers());
    }
}
