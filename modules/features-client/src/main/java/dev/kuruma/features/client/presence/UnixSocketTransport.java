package dev.kuruma.features.client.presence;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.StandardProtocolFamily;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.file.Path;

/** The IPC channel on Linux and macOS: a Unix-domain socket in the runtime or temporary folder. */
final class UnixSocketTransport implements IpcTransport {

    private static final long WRITE_LIMIT_MILLIS = 2000;

    private final SocketChannel channel;

    private UnixSocketTransport(SocketChannel channel) {
        this.channel = channel;
    }

    static UnixSocketTransport connect(Path socket) throws IOException {
        SocketChannel channel = SocketChannel.open(StandardProtocolFamily.UNIX);
        try {
            channel.connect(UnixDomainSocketAddress.of(socket));
            channel.configureBlocking(false);
        } catch (IOException | RuntimeException failure) {
            channel.close();
            throw failure;
        }
        return new UnixSocketTransport(channel);
    }

    @Override
    public int read(byte[] buffer, int offset, int length) throws IOException {
        return channel.read(ByteBuffer.wrap(buffer, offset, length));
    }

    @Override
    public void write(byte[] buffer, int offset, int length) throws IOException {
        ByteBuffer bytes = ByteBuffer.wrap(buffer, offset, length);
        long deadline = System.currentTimeMillis() + WRITE_LIMIT_MILLIS;
        while (bytes.hasRemaining()) {
            if (channel.write(bytes) == 0) {
                if (System.currentTimeMillis() > deadline) {
                    throw new SocketTimeoutException("the chat application does not take the bytes");
                }
                try {
                    Thread.sleep(IpcChannel.POLL_MILLIS);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    throw new java.io.InterruptedIOException("interrupted while writing");
                }
            }
        }
    }

    @Override
    public void close() throws IOException {
        channel.close();
    }
}
