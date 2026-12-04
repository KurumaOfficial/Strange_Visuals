package dev.kuruma.features.client.presence;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/** A chat application in memory: answers the handshake and the activity commands, and can drop the link. */
final class FakeChatApp implements IpcTransport {

    final List<JsonObject> handshakes = new ArrayList<>();
    final List<JsonObject> commands = new ArrayList<>();
    private final ByteArrayOutputStream received = new ByteArrayOutputStream();
    private final Deque<Byte> toGame = new ArrayDeque<>();
    private int pongs;
    private boolean dropped;
    private boolean closed;

    static byte[] frame(int opcode, String json) {
        return new IpcFrame(opcode, json).encode();
    }

    synchronized void sendToGame(byte[] bytes) {
        for (byte value : bytes) {
            toGame.add(value);
        }
    }

    /** The next read reports the end of the stream. */
    synchronized void drop() {
        dropped = true;
    }

    synchronized int pongs() {
        return pongs;
    }

    synchronized boolean isClosed() {
        return closed;
    }

    synchronized List<JsonObject> commandsSoFar() {
        return new ArrayList<>(commands);
    }

    synchronized List<JsonObject> handshakesSoFar() {
        return new ArrayList<>(handshakes);
    }

    @Override
    public synchronized int read(byte[] buffer, int offset, int length) throws IOException {
        if (dropped && toGame.isEmpty()) {
            return -1;
        }
        int count = 0;
        while (count < length && !toGame.isEmpty()) {
            buffer[offset + count++] = toGame.poll();
        }
        return count;
    }

    @Override
    public synchronized void write(byte[] buffer, int offset, int length) throws IOException {
        if (dropped) {
            throw new IOException("broken pipe");
        }
        received.write(buffer, offset, length);
        byte[] all = received.toByteArray();
        int position = 0;
        while (all.length - position >= IpcFrame.HEADER) {
            ByteBuffer head = ByteBuffer.wrap(all, position, IpcFrame.HEADER).order(ByteOrder.LITTLE_ENDIAN);
            int opcode = head.getInt();
            int size = head.getInt();
            if (all.length - position - IpcFrame.HEADER < size) {
                break;
            }
            String json = new String(all, position + IpcFrame.HEADER, size, StandardCharsets.UTF_8);
            position += IpcFrame.HEADER + size;
            react(opcode, json);
        }
        received.reset();
        received.write(all, position, all.length - position);
    }

    private void react(int opcode, String json) {
        JsonObject object = JsonParser.parseString(json).getAsJsonObject();
        if (opcode == IpcFrame.PONG) {
            pongs++;
            return;
        }
        if (opcode == IpcFrame.HANDSHAKE) {
            handshakes.add(object);
            sendToGame(frame(IpcFrame.FRAME, "{\"cmd\":\"DISPATCH\",\"data\":{\"v\":1},\"evt\":\"READY\",\"nonce\":null}"));
        } else if (opcode == IpcFrame.FRAME) {
            commands.add(object);
            sendToGame(frame(IpcFrame.FRAME, "{\"cmd\":\"SET_ACTIVITY\",\"data\":{},\"evt\":null,\"nonce\":\""
                + object.get("nonce").getAsString() + "\"}"));
        }
    }

    @Override
    public synchronized void close() {
        closed = true;
    }
}
