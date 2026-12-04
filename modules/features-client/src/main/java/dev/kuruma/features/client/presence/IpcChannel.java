package dev.kuruma.features.client.presence;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.function.LongSupplier;

/**
 * Frames over a {@link IpcTransport}: sending a frame, and reading one with a time limit by polling the
 * non-blocking transport. The pause between polls is {@link #POLL_MILLIS}.
 */
public final class IpcChannel {

    static final long POLL_MILLIS = 10;

    private final IpcTransport transport;
    private final LongSupplier clock;
    private final byte[] header = new byte[IpcFrame.HEADER];

    public IpcChannel(IpcTransport transport) {
        this(transport, System::currentTimeMillis);
    }

    IpcChannel(IpcTransport transport, LongSupplier clock) {
        this.transport = transport;
        this.clock = clock;
    }

    public void send(IpcFrame frame) throws IOException {
        byte[] bytes = frame.encode();
        transport.write(bytes, 0, bytes.length);
    }

    /**
     * The next frame if one has begun to arrive, otherwise {@code null} at once. Once the first bytes are
     * there the rest is waited for up to {@code timeoutMillis}.
     */
    public IpcFrame poll(long timeoutMillis) throws IOException {
        int first = transport.read(header, 0, IpcFrame.HEADER);
        if (first < 0) {
            throw new EOFException("the chat application closed the connection");
        }
        if (first == 0) {
            return null;
        }
        long deadline = clock.getAsLong() + timeoutMillis;
        fill(header, first, IpcFrame.HEADER, deadline);
        ByteBuffer head = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN);
        int opcode = head.getInt();
        int length = head.getInt();
        if (length < 0 || length > IpcFrame.MAX_PAYLOAD) {
            throw new IOException("a frame of " + length + " bytes is not a message of the chat application");
        }
        byte[] payload = new byte[length];
        fill(payload, 0, length, deadline);
        return new IpcFrame(opcode, new String(payload, StandardCharsets.UTF_8));
    }

    /** The next frame, waiting for it up to {@code timeoutMillis}. */
    public IpcFrame await(long timeoutMillis) throws IOException {
        long deadline = clock.getAsLong() + timeoutMillis;
        while (true) {
            IpcFrame frame = poll(Math.max(1, deadline - clock.getAsLong()));
            if (frame != null) {
                return frame;
            }
            pause(deadline);
        }
    }

    private void fill(byte[] target, int have, int need, long deadline) throws IOException {
        int count = have;
        while (count < need) {
            int read = transport.read(target, count, need - count);
            if (read < 0) {
                throw new EOFException("the chat application closed the connection");
            }
            if (read > 0) {
                count += read;
            } else {
                pause(deadline);
            }
        }
    }

    private void pause(long deadline) throws IOException {
        if (clock.getAsLong() >= deadline) {
            throw new SocketTimeoutException("the chat application did not answer in time");
        }
        try {
            Thread.sleep(POLL_MILLIS);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new java.io.InterruptedIOException("interrupted while waiting for the chat application");
        }
    }

    public void close() throws IOException {
        transport.close();
    }
}
