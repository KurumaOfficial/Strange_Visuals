package validation;

import net.minecraft.client.network.ServerInfo;
import ru.method.linkenvisuals.screen.multiplayer.CustomMultiplayerScreen;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/** Exercises the real vanilla protocol and the custom screen lifecycle over loopback only. */
final class PingSmoke {
    final CustomMultiplayerScreen screen = new CustomMultiplayerScreen(null);
    final AtomicBoolean stalledClosed = new AtomicBoolean();
    final ServerInfo success;
    final ServerInfo stalled;

    PingSmoke() throws Exception {
        success = server(true);
        stalled = server(false);
    }

    void begin() throws Exception {
        var ping = CustomMultiplayerScreen.class.getDeclaredMethod("ping", ServerInfo.class);
        ping.setAccessible(true);
        ping.invoke(screen, success);
        ping.invoke(screen, stalled);
    }

    void timeout() throws Exception {
        if (success.getStatus() != ServerInfo.Status.SUCCESSFUL || success.ping < 0
                || !success.label.getString().contains("Loopback validation"))
            throw new AssertionError("Status/pong failed: " + success.getStatus());
        var field = CustomMultiplayerScreen.class.getDeclaredField("pingStartMs");
        field.setAccessible(true);
        @SuppressWarnings("unchecked") Map<ServerInfo, Long> starts = (Map<ServerInfo, Long>) field.get(screen);
        starts.put(stalled, System.currentTimeMillis() - 8000);
        var check = CustomMultiplayerScreen.class.getDeclaredMethod("checkPingTimeouts");
        check.setAccessible(true);
        check.invoke(screen);
        if (stalled.getStatus() != ServerInfo.Status.UNREACHABLE) throw new AssertionError("Timeout did not finish ping");
    }

    private ServerInfo server(boolean respond) throws Exception {
        var server = new ServerSocket(0, 1, InetAddress.getLoopbackAddress());
        Thread.ofVirtual().start(() -> {
            try (server; var socket = server.accept()) {
                socket.setSoTimeout(15000);
                var in = socket.getInputStream();
                packet(in); // handshake
                packet(in); // status request
                if (respond) {
                    byte[] json = "{\"version\":{\"name\":\"1.21.4\",\"protocol\":769},\"players\":{\"max\":20,\"online\":1},\"description\":{\"text\":\"Loopback validation\"}}".getBytes(StandardCharsets.UTF_8);
                    var payload = new ByteArrayOutputStream();
                    payload.write(0); varInt(payload, json.length); payload.write(json);
                    send(socket.getOutputStream(), payload.toByteArray());
                    byte[] ping = packet(in);
                    send(socket.getOutputStream(), ping); // ping/pong share packet id 1 and timestamp
                } else {
                    while (in.read() != -1) { }
                    stalledClosed.set(true);
                }
            } catch (Exception error) { throw new RuntimeException(error); }
        });
        return new ServerInfo("Loopback", "127.0.0.1:" + server.getLocalPort(), ServerInfo.ServerType.OTHER);
    }

    static byte[] packet(InputStream input) throws IOException {
        int size = 0, shift = 0, b;
        do {
            b = input.read();
            if (b < 0 || shift > 28) throw new EOFException();
            size |= (b & 127) << shift; shift += 7;
        } while ((b & 128) != 0);
        return input.readNBytes(size);
    }
    static void varInt(OutputStream out, int value) throws IOException {
        while ((value & ~127) != 0) { out.write((value & 127) | 128); value >>>= 7; }
        out.write(value);
    }
    static void send(OutputStream out, byte[] payload) throws IOException {
        varInt(out, payload.length); out.write(payload); out.flush();
    }
}
