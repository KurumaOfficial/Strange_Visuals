package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;
import java.util.Locale;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** The real socket on Linux and macOS, against a chat application that runs in this test. */
class UnixSocketTransportTest {

    @TempDir
    Path folder;

    @Test
    void theWorkerTalksToASocketServerThroughTheRealTransport() throws Exception {
        assumeFalse(System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows"));
        Path socket = folder.resolve("discord-ipc-0");
        FakeChatApp app = new FakeChatApp();
        try (ServerSocketChannel server = ServerSocketChannel.open(StandardProtocolFamily.UNIX)) {
            server.bind(UnixDomainSocketAddress.of(socket));
            Thread pump = new Thread(() -> serve(server, app), "test-chat-app");
            pump.setDaemon(true);
            pump.start();
            PresenceWorker worker = new PresenceWorker(() -> UnixSocketTransport.connect(socket), "123456789012345678", 5,
                new ReconnectBackoff(5, 20), 0);
            worker.submit(new Presence("In the main menu", "Snow is falling", "winter_1", "The game: winter",
                "state_menu", "In the main menu", 1_800_000_000L));
            worker.start();
            long deadline = System.currentTimeMillis() + 5_000;
            while (app.commandsSoFar().isEmpty() && System.currentTimeMillis() < deadline) {
                Thread.sleep(5);
            }
            JsonObject command = app.commandsSoFar().get(0);
            assertEquals("123456789012345678", app.handshakesSoFar().get(0).get("client_id").getAsString());
            assertEquals("winter_1", command.getAsJsonObject("args").getAsJsonObject("activity")
                .getAsJsonObject("assets").get("large_image").getAsString());
            worker.stop();
            worker.join(5_000);
        }
    }

    @Test
    void connectingToNothingFails() {
        assumeFalse(System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows"));
        assertThrows(IOException.class, () -> UnixSocketTransport.connect(folder.resolve("discord-ipc-3")));
    }

    private static void serve(ServerSocketChannel server, FakeChatApp app) {
        try (SocketChannel client = server.accept()) {
            client.configureBlocking(false);
            ByteBuffer in = ByteBuffer.allocate(4096);
            byte[] out = new byte[4096];
            while (client.isOpen()) {
                in.clear();
                int read = client.read(in);
                if (read < 0) {
                    return;
                }
                if (read > 0) {
                    app.write(in.array(), 0, read);
                }
                int reply = app.read(out, 0, out.length);
                if (reply > 0) {
                    ByteBuffer bytes = ByteBuffer.wrap(out, 0, reply);
                    while (bytes.hasRemaining()) {
                        client.write(bytes);
                    }
                }
                Thread.sleep(2);
            }
        } catch (IOException closed) {
            // the test is over: the client closed the socket or the folder was removed
            return;
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        }
    }
}
