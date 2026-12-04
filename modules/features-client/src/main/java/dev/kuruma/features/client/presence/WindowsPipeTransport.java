package dev.kuruma.features.client.presence;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * The IPC channel on Windows: the named pipe {@code \\?\pipe\discord-ipc-N}, opened as a file. Reading
 * asks the stream how many bytes are waiting first, so it never blocks and a closed pipe shows as an error.
 */
final class WindowsPipeTransport implements IpcTransport {

    private final RandomAccessFile pipe;
    private final FileInputStream input;

    private WindowsPipeTransport(RandomAccessFile pipe) throws IOException {
        this.pipe = pipe;
        this.input = new FileInputStream(pipe.getFD());
    }

    static WindowsPipeTransport open(String name) throws IOException {
        RandomAccessFile file = new RandomAccessFile(name, "rw");
        try {
            return new WindowsPipeTransport(file);
        } catch (IOException | RuntimeException failure) {
            file.close();
            throw failure;
        }
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int waiting = input.available();
        if (waiting <= 0) {
            return 0;
        }
        return input.read(buffer, offset, Math.min(length, waiting));
    }

    @Override
    public void write(byte[] buffer, int offset, int length) throws IOException {
        pipe.write(buffer, offset, length);
    }

    @Override
    public void close() throws IOException {
        pipe.close();
    }
}
