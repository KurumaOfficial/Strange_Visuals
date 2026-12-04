package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IpcEndpointsTest {

    @Test
    void socketsAreTriedRuntimeFolderFirstThenTheTemporaryOnes() {
        Map<String, String> environment = Map.of("XDG_RUNTIME_DIR", "/run/user/1000", "TMPDIR", "/var/tmp/x");
        List<Path> sockets = IpcEndpoints.unixSockets(environment::get);
        assertEquals(Path.of("/run/user/1000/discord-ipc-0"), sockets.get(0));
        assertEquals(Path.of("/run/user/1000/discord-ipc-9"), sockets.get(9));
        assertTrue(sockets.contains(Path.of("/run/user/1000/app/com.discordapp.Discord/discord-ipc-0")));
        assertTrue(sockets.contains(Path.of("/run/user/1000/snap.discord/discord-ipc-3")));
        assertTrue(sockets.indexOf(Path.of("/var/tmp/x/discord-ipc-0")) > sockets.indexOf(Path.of("/run/user/1000/discord-ipc-9")));
        assertEquals(Path.of("/tmp/discord-ipc-9"), sockets.get(sockets.size() - 1));
    }

    @Test
    void withoutEnvironmentOnlyTheTemporaryFolderIsLeft() {
        List<Path> sockets = IpcEndpoints.unixSockets(name -> null);
        assertEquals(10, sockets.size());
        assertEquals(Path.of("/tmp/discord-ipc-0"), sockets.get(0));
    }

    @Test
    void aFolderGivenTwiceIsTriedOnce() {
        List<Path> sockets = IpcEndpoints.unixSockets(name -> name.equals("TMPDIR") ? "/tmp" : null);
        assertEquals(10, sockets.size());
    }

    @Test
    void pipesAreNumberedZeroToNine() {
        List<String> names = IpcEndpoints.pipeNames();
        assertEquals(10, names.size());
        assertEquals("\\\\?\\pipe\\discord-ipc-0", names.get(0));
        assertEquals("\\\\?\\pipe\\discord-ipc-9", names.get(9));
    }
}
