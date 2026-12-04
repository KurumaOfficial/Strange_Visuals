package dev.kuruma.features.client.presence;

import java.io.Closeable;
import java.io.IOException;

/** A byte pipe to the chat application that never blocks on reading. */
public interface IpcTransport extends Closeable {

    /**
     * Reads what has arrived, at most {@code length} bytes.
     *
     * @return the count read, 0 when nothing has arrived yet, or -1 when the other side has closed
     * @throws IOException if the pipe is broken
     */
    int read(byte[] buffer, int offset, int length) throws IOException;

    /**
     * Writes all of {@code length} bytes.
     *
     * @throws IOException if the pipe is broken or does not take the bytes in time
     */
    void write(byte[] buffer, int offset, int length) throws IOException;

    @Override
    void close() throws IOException;
}
