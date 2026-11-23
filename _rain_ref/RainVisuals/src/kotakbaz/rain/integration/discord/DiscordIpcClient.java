package kotakbaz.rain.integration.discord;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/** Discord's local IPC protocol using JDK named-pipe and Unix-domain-socket APIs. */
public final class DiscordIpcClient implements Closeable {
    private static final Logger LOGGER = LoggerFactory.getLogger(DiscordIpcClient.class);
    private static final int MAX_FRAME_BYTES = 1024 * 1024;
    private final String applicationId;
    private final Object writeLock = new Object();
    private final ScheduledExecutorService writer =
            Executors.newSingleThreadScheduledExecutor(
                    task ->
                            Thread.ofPlatform()
                                    .daemon()
                                    .name("Rain-DiscordWriter")
                                    .unstarted(task));
    private volatile Transport transport;
    private volatile boolean closed;
    private volatile boolean ready;
    private volatile String activity;
    private String lastSent;

    public DiscordIpcClient(String applicationId) {
        this.applicationId = applicationId;
        writer.scheduleWithFixedDelay(this::publishActivity, 0, 1, TimeUnit.SECONDS);
        Thread.ofPlatform().daemon().name("Rain-DiscordReader").start(this::readConnections);
    }

    public void updateActivity(JsonObject value) {
        activity = value.toString();
    }

    private void readConnections() {
        while (!closed) {
            try (Transport connection = connect()) {
                synchronized (writeLock) {
                    if (closed) return;
                    transport = connection;
                    lastSent = null;
                    JsonObject handshake = new JsonObject();
                    handshake.addProperty("v", 1);
                    handshake.addProperty("client_id", applicationId);
                    writeFrame(
                            connection, 0, handshake.toString().getBytes(StandardCharsets.UTF_8));
                }
                while (!closed && transport == connection) {
                    ByteBuffer header =
                            ByteBuffer.wrap(connection.readExactly(8))
                                    .order(ByteOrder.LITTLE_ENDIAN);
                    int opcode = header.getInt();
                    int length = header.getInt();
                    if (length < 0 || length > MAX_FRAME_BYTES)
                        throw new IOException("Invalid Discord frame size");
                    byte[] payload = connection.readExactly(length);
                    if (opcode == 2) break;
                    if (opcode == 3) {
                        synchronized (writeLock) {
                            writeFrame(connection, 4, payload);
                        }
                    } else if (opcode == 1) {
                        JsonObject message =
                                JsonParser.parseString(new String(payload, StandardCharsets.UTF_8))
                                        .getAsJsonObject();
                        if (message.has("evt") && !message.get("evt").isJsonNull()) {
                            String event = message.get("evt").getAsString();
                            if ("READY".equals(event)) ready = true;
                            else if ("ERROR".equals(event))
                                LOGGER.debug("Discord rejected an IPC request");
                        }
                    }
                }
            } catch (IOException | RuntimeException exception) {
                if (!closed) LOGGER.debug("Discord IPC unavailable: {}", exception.getMessage());
            } finally {
                ready = false;
                transport = null;
            }
            if (!closed) {
                try {
                    Thread.sleep(5000);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    private void publishActivity() {
        Transport connection = transport;
        String current = activity;
        if (closed || !ready || connection == null || current == null) return;
        try {
            synchronized (writeLock) {
                if (connection != transport || current.equals(lastSent)) return;
                JsonObject arguments = new JsonObject();
                arguments.addProperty("pid", ProcessHandle.current().pid());
                arguments.add("activity", JsonParser.parseString(current));
                JsonObject request = new JsonObject();
                request.addProperty("cmd", "SET_ACTIVITY");
                request.add("args", arguments);
                request.addProperty("nonce", UUID.randomUUID().toString());
                writeFrame(connection, 1, request.toString().getBytes(StandardCharsets.UTF_8));
                lastSent = current;
            }
        } catch (IOException | RuntimeException exception) {
            closeQuietly(connection);
        }
    }

    private static void writeFrame(Transport connection, int opcode, byte[] payload)
            throws IOException {
        byte[] frame =
                ByteBuffer.allocate(8 + payload.length)
                        .order(ByteOrder.LITTLE_ENDIAN)
                        .putInt(opcode)
                        .putInt(payload.length)
                        .put(payload)
                        .array();
        connection.write(frame);
    }

    private static Transport connect() throws IOException {
        boolean windows =
                System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows");
        IOException failure = null;
        if (windows) {
            for (int index = 0; index < 10; index++) {
                try {
                    return new PipeTransport(
                            new RandomAccessFile("\\\\.\\pipe\\discord-ipc-" + index, "rw"));
                } catch (IOException exception) {
                    failure = exception;
                }
            }
        } else {
            Set<Path> roots = new LinkedHashSet<>();
            for (String variable : new String[] {"XDG_RUNTIME_DIR", "TMPDIR", "TMP", "TEMP"}) {
                String value = System.getenv(variable);
                if (value != null && !value.isBlank()) roots.add(Path.of(value));
            }
            roots.add(Path.of("/tmp"));
            for (Path root : roots) {
                for (String prefix :
                        new String[] {"", "app/com.discordapp.Discord", "snap.discord"}) {
                    for (int index = 0; index < 10; index++) {
                        SocketChannel channel = SocketChannel.open(StandardProtocolFamily.UNIX);
                        try {
                            channel.connect(
                                    UnixDomainSocketAddress.of(
                                            root.resolve(prefix).resolve("discord-ipc-" + index)));
                            return new SocketTransport(channel);
                        } catch (IOException exception) {
                            channel.close();
                            failure = exception;
                        }
                    }
                }
            }
        }
        throw new IOException("Discord desktop IPC was not found", failure);
    }

    @Override
    public void close() {
        closed = true;
        ready = false;
        writer.shutdownNow();
        closeQuietly(transport);
    }

    private static void closeQuietly(Closeable connection) {
        if (connection == null) return;
        try {
            connection.close();
        } catch (IOException ignored) {
        }
    }

    private interface Transport extends Closeable {
        byte[] readExactly(int length) throws IOException;

        void write(byte[] bytes) throws IOException;
    }

    private record PipeTransport(RandomAccessFile pipe) implements Transport {
        public byte[] readExactly(int length) throws IOException {
            byte[] bytes = new byte[length];
            pipe.readFully(bytes);
            return bytes;
        }

        public void write(byte[] bytes) throws IOException {
            pipe.write(bytes);
        }

        public void close() throws IOException {
            pipe.close();
        }
    }

    private record SocketTransport(SocketChannel channel) implements Transport {
        public byte[] readExactly(int length) throws IOException {
            ByteBuffer bytes = ByteBuffer.allocate(length);
            while (bytes.hasRemaining()) if (channel.read(bytes) < 0) throw new EOFException();
            return bytes.array();
        }

        public void write(byte[] bytes) throws IOException {
            ByteBuffer buffer = ByteBuffer.wrap(bytes);
            while (buffer.hasRemaining()) channel.write(buffer);
        }

        public void close() throws IOException {
            channel.close();
        }
    }
}
