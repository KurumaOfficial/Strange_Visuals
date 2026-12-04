package dev.kuruma.features.client.presence;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The thread that keeps the connection to the chat application and sends it the latest presence.
 *
 * <p>The game hands over a {@link Presence} with {@link #submit}; the thread sends the newest one, at most
 * once in {@code minGapMillis} (the application drops updates that come faster). When the application is
 * not running, or goes away, the thread waits as {@link ReconnectBackoff} says and tries again, and sends
 * the newest presence again on the new connection. Nothing here ever reaches the game thread: a failure is
 * logged and waited out. The thread is a daemon and is never interrupted; every wait on it is short.
 */
public final class PresenceWorker implements Runnable {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/discordrpc");
    static final long READY_TIMEOUT_MILLIS = 10_000;
    static final long REPLY_TIMEOUT_MILLIS = 5_000;
    private static final long IDLE_WAIT_MILLIS = 500;

    private final IpcConnector connector;
    private final String clientId;
    private final long pid;
    private final ReconnectBackoff backoff;
    private final long minGapMillis;
    private final Object lock = new Object();

    private Presence latest;
    private long generation;
    private boolean stopping;
    private volatile boolean connected;
    private Thread thread;
    private long nonce;

    public PresenceWorker(IpcConnector connector, String clientId, long pid, ReconnectBackoff backoff,
                          long minGapMillis) {
        this.connector = connector;
        this.clientId = clientId;
        this.pid = pid;
        this.backoff = backoff;
        this.minGapMillis = minGapMillis;
    }

    /** Starts the thread. */
    public synchronized void start() {
        if (thread != null) {
            throw new IllegalStateException("already started");
        }
        thread = new Thread(this, "kuruma-discord-rpc");
        thread.setDaemon(true);
        thread.start();
    }

    /** Hands over the presence to show; the previous one not yet sent is dropped. Safe from any thread. */
    public void submit(Presence presence) {
        synchronized (lock) {
            latest = presence;
            generation++;
            lock.notifyAll();
        }
    }

    /** Asks the thread to clear the presence, close the connection and end. Does not wait for it. */
    public void stop() {
        synchronized (lock) {
            stopping = true;
            lock.notifyAll();
        }
    }

    /** Whether a connection with the application is up. */
    public boolean connected() {
        return connected;
    }

    /** Waits for the thread to end, for tests and for shutdown. */
    public void join(long millis) throws InterruptedException {
        Thread running;
        synchronized (this) {
            running = thread;
        }
        if (running != null) {
            running.join(millis);
        }
    }

    @Override
    public void run() {
        int failures = 0;
        boolean reported = false;
        while (!isStopping()) {
            IpcChannel channel = null;
            try {
                channel = connect();
                connected = true;
                failures = 0;
                reported = false;
                LOGGER.info("connected to the chat application");
                serve(channel);
            } catch (IOException failure) {
                failures++;
                if (!reported) {
                    LOGGER.info("no connection to the chat application ({}); trying again later", failure.getMessage());
                    reported = true;
                } else {
                    LOGGER.debug("still no connection to the chat application", failure);
                }
            } finally {
                connected = false;
                close(channel);
            }
            if (!isStopping()) {
                pause(backoff.delayMillis(Math.max(failures, 1)));
            }
        }
    }

    private IpcChannel connect() throws IOException {
        IpcChannel channel = new IpcChannel(connector.open());
        try {
            channel.send(new IpcFrame(IpcFrame.HANDSHAKE, PresencePacket.handshake(clientId)));
            long deadline = System.currentTimeMillis() + READY_TIMEOUT_MILLIS;
            while (true) {
                IpcFrame frame = channel.await(Math.max(1, deadline - System.currentTimeMillis()));
                Reply reply = Reply.of(frame);
                if (frame.opcode() == IpcFrame.CLOSE) {
                    throw new IOException("the chat application refused the connection: " + frame.json());
                }
                if (reply.error()) {
                    throw new IOException("the chat application answered with an error: " + reply.message());
                }
                if (frame.opcode() == IpcFrame.FRAME && "READY".equals(reply.event())) {
                    return channel;
                }
                answerPing(channel, frame);
            }
        } catch (IOException | RuntimeException failure) {
            close(channel);
            throw failure;
        }
    }

    private void serve(IpcChannel channel) throws IOException {
        long sent = 0;
        long lastSend = 0;
        while (true) {
            Presence toSend = null;
            long toSendGeneration = 0;
            synchronized (lock) {
                if (stopping) {
                    break;
                }
                long now = System.currentTimeMillis();
                long wait = IDLE_WAIT_MILLIS;
                if (generation != sent) {
                    long ready = lastSend + minGapMillis - now;
                    if (ready <= 0) {
                        toSend = latest;
                        toSendGeneration = generation;
                    } else {
                        wait = Math.min(wait, ready);
                    }
                }
                if (toSend == null) {
                    waitOnLock(wait);
                }
            }
            drain(channel);
            if (toSend != null) {
                send(channel, PresencePacket.setActivity(pid, toSend, nextNonce()));
                sent = toSendGeneration;
                lastSend = System.currentTimeMillis();
            }
        }
        clear(channel);
    }

    private void drain(IpcChannel channel) throws IOException {
        IpcFrame frame;
        while ((frame = channel.poll(REPLY_TIMEOUT_MILLIS)) != null) {
            handleIncoming(channel, frame);
        }
    }

    /** Sends a command and waits for its answer, so a refusal is seen and logged. */
    private void send(IpcChannel channel, String json) throws IOException {
        channel.send(new IpcFrame(IpcFrame.FRAME, json));
        long deadline = System.currentTimeMillis() + REPLY_TIMEOUT_MILLIS;
        while (true) {
            IpcFrame frame = channel.await(Math.max(1, deadline - System.currentTimeMillis()));
            handleIncoming(channel, frame);
            if (frame.opcode() == IpcFrame.FRAME && "SET_ACTIVITY".equals(Reply.of(frame).command())) {
                return;
            }
        }
    }

    private void handleIncoming(IpcChannel channel, IpcFrame frame) throws IOException {
        if (frame.opcode() == IpcFrame.CLOSE) {
            throw new IOException("the chat application closed the connection: " + frame.json());
        }
        Reply reply = Reply.of(frame);
        if (reply.error()) {
            LOGGER.warn("the chat application rejected the presence: {}", reply.message());
        }
        answerPing(channel, frame);
    }

    private static void answerPing(IpcChannel channel, IpcFrame frame) throws IOException {
        if (frame.opcode() == IpcFrame.PING) {
            channel.send(new IpcFrame(IpcFrame.PONG, frame.json()));
        }
    }

    private void clear(IpcChannel channel) {
        try {
            send(channel, PresencePacket.clearActivity(pid, nextNonce()));
        } catch (IOException failure) {
            LOGGER.debug("could not clear the presence on exit", failure);
        }
    }

    private String nextNonce() {
        return Long.toString(++nonce);
    }

    private boolean isStopping() {
        synchronized (lock) {
            return stopping;
        }
    }

    private void waitOnLock(long millis) {
        try {
            lock.wait(Math.max(1, millis));
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            stopping = true;
        }
    }

    private void pause(long millis) {
        long end = System.currentTimeMillis() + millis;
        synchronized (lock) {
            while (!stopping) {
                long left = end - System.currentTimeMillis();
                if (left <= 0) {
                    return;
                }
                waitOnLock(left);
            }
        }
    }

    private static void close(IpcChannel channel) {
        if (channel == null) {
            return;
        }
        try {
            channel.close();
        } catch (IOException failure) {
            LOGGER.debug("could not close the connection", failure);
        }
    }

    /** The parts of an incoming message that matter here. */
    private record Reply(String command, String event, boolean error, String message) {

        private static final Reply NONE = new Reply("", "", false, "");

        static Reply of(IpcFrame frame) {
            if (frame.opcode() != IpcFrame.FRAME) {
                return NONE;
            }
            try {
                JsonElement parsed = JsonParser.parseString(frame.json());
                if (!parsed.isJsonObject()) {
                    return NONE;
                }
                JsonObject object = parsed.getAsJsonObject();
                String event = text(object, "evt");
                String message = "";
                if (object.get("data") instanceof JsonObject data) {
                    message = text(data, "message");
                }
                return new Reply(text(object, "cmd"), event, "ERROR".equals(event), message);
            } catch (JsonParseException malformed) {
                LOGGER.debug("a message of the chat application is not JSON", malformed);
                return NONE;
            }
        }

        private static String text(JsonObject object, String name) {
            JsonElement value = object.get(name);
            return value != null && value.isJsonPrimitive() ? value.getAsString() : "";
        }
    }
}
