package dev.kuruma.features.client.presence;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;

/** One message of the local IPC channel: a little-endian opcode, a little-endian length, then JSON text. */
public record IpcFrame(int opcode, String json) {

    public static final int HANDSHAKE = 0;
    public static final int FRAME = 1;
    public static final int CLOSE = 2;
    public static final int PING = 3;
    public static final int PONG = 4;

    static final int HEADER = 8;
    /** The application never sends more than this; a larger length means the stream is not what it should be. */
    static final int MAX_PAYLOAD = 64 * 1024;

    /** The bytes to put on the wire. */
    public byte[] encode() {
        byte[] payload = json.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buffer = ByteBuffer.allocate(HEADER + payload.length).order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(opcode).putInt(payload.length).put(payload);
        return buffer.array();
    }
}
