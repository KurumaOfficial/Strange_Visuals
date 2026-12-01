package dev.kuruma.features.hud;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class RoleDirectoryTest {

    private static final UUID NOTCH = UUID.fromString("069a79f4-44e9-4726-a5be-fca90e38aaf5");
    private static final String FILE = """
        {"version": 1,
         "roles": [
           {"id": "developer", "name": "Developer", "color": "#FF5555"},
           {"id": "tester", "name": "Tester"}],
         "players": [
           {"uuid": "069a79f4-44e9-4726-a5be-fca90e38aaf5", "name": "Notch", "role": "developer"},
           {"name": "Alex_Offline", "role": "tester"}]}
        """;

    private static RoleDirectory parse(String text) {
        return RoleDirectory.parse(new StringReader(text));
    }

    @Test
    void findsAPlayerByIdAndByNameIgnoringCase() {
        RoleDirectory directory = parse(FILE);
        assertEquals("Developer", directory.roleOf(NOTCH, null).name());
        assertEquals(0xFFFF5555, directory.roleOf(NOTCH, "someone else").color());
        assertEquals("Tester", directory.roleOf(null, "alex_OFFLINE").name());
        assertEquals(0, directory.roleOf(null, "ALEX_offline").color());
        assertNull(directory.roleOf(UUID.randomUUID(), "Steve"));
        assertNull(directory.roleOf(null, null));
    }

    @Test
    void anIdWinsOverAName() {
        RoleDirectory directory = parse(FILE);
        assertEquals("Developer", directory.roleOf(NOTCH, "Alex_Offline").name());
    }

    @Test
    void theEmptyDirectoryGivesNoRoleToAnyone() {
        RoleDirectory directory = parse("{\"version\":1,\"roles\":[],\"players\":[]}");
        assertTrue(directory.isEmpty());
        assertNull(directory.roleOf(NOTCH, "Notch"));
    }

    @Test
    void badFilesAreRefusedWithTheirReason() {
        assertThrows(IllegalArgumentException.class, () -> parse("[]"));
        assertThrows(IllegalArgumentException.class, () -> parse("{\"version\":2,\"roles\":[],\"players\":[]}"));
        assertThrows(IllegalArgumentException.class, () -> parse("{\"version\":1,\"roles\":[]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[{\"id\":\"A b\",\"name\":\"x\"}],\"players\":[]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[{\"id\":\"a\",\"name\":\"x\",\"color\":\"red\"}],\"players\":[]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[{\"id\":\"a\",\"name\":\"x\"},{\"id\":\"a\",\"name\":\"y\"}],\"players\":[]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[],\"players\":[{\"name\":\"x\",\"role\":\"nope\"}]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[{\"id\":\"a\",\"name\":\"x\"}],\"players\":[{\"role\":\"a\"}]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[{\"id\":\"a\",\"name\":\"x\"}],\"players\":[{\"uuid\":\"zzz\",\"role\":\"a\"}]}"));
        assertThrows(IllegalArgumentException.class, () -> parse(
            "{\"version\":1,\"roles\":[{\"id\":\"a\",\"name\":\"x\"}],\"players\":[{\"name\":\"n\",\"role\":\"a\"},{\"name\":\"N\",\"role\":\"a\"}]}"));
        assertThrows(IllegalArgumentException.class, () -> parse("{\"version\":1,\"roles\":[3],\"players\":[]}"));
    }

    @Test
    void theRolesFileThisBuildWasMadeWithIsValidAndPacked() throws IOException {
        // The resource is what processResources copied from the roles file named in gradle.properties.
        try (InputStream stream = RoleDirectory.class.getResourceAsStream(RoleDirectory.RESOURCE)) {
            assertNotNull(stream, "the build did not pack the roles file");
            assertNotNull(RoleDirectory.parse(new InputStreamReader(stream, StandardCharsets.UTF_8)));
        }
    }
}
