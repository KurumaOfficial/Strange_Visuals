package dev.kuruma.features.client.presence;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import org.junit.jupiter.api.Test;

class IpcChannelTest {

    /** Hands out the prepared bytes a few at a time, as a pipe does. */
    private static final class Trickle implements IpcTransport {
        private final byte[] bytes;
        private final int step;
        private int position;
        private boolean endAfter;

        Trickle(byte[] bytes, int step, boolean endAfter) {
            this.bytes = bytes;
            this.step = step;
            this.endAfter = endAfter;
        }

        @Override
        public int read(byte[] buffer, int offset, int length) {
            if (position >= bytes.length) {
                return endAfter ? -1 : 0;
            }
            int count = Math.min(Math.min(step, length), bytes.length - position);
            System.arraycopy(bytes, position, buffer, offset, count);
            position += count;
            return count;
        }

        @Override
        public void write(byte[] buffer, int offset, int length) {
        }

        @Override
        public void close() {
        }
    }

    @Test
    void aFrameArrivingInSmallPiecesIsReassembled() throws IOException {
        byte[] bytes = FakeChatApp.frame(IpcFrame.FRAME, "{\"evt\":\"READY\"}");
        for (int step : new int[] {1, 3, 7, 100}) {
            IpcChannel channel = new IpcChannel(new Trickle(bytes, step, false));
            IpcFrame frame = channel.await(1000);
            assertEquals(IpcFrame.FRAME, frame.opcode());
            assertEquals("{\"evt\":\"READY\"}", frame.json());
        }
    }

    @Test
    void pollReturnsNullAtOnceWhenNothingHasArrived() throws IOException {
        IpcChannel channel = new IpcChannel(new Trickle(new byte[0], 1, false));
        assertNull(channel.poll(1000));
    }

    @Test
    void awaitTimesOutWhenTheApplicationStaysSilent() {
        IpcChannel channel = new IpcChannel(new Trickle(new byte[0], 1, false));
        assertThrows(SocketTimeoutException.class, () -> channel.await(30));
    }

    @Test
    void aClosedStreamIsAnError() {
        IpcChannel channel = new IpcChannel(new Trickle(new byte[0], 1, true));
        assertThrows(EOFException.class, () -> channel.poll(100));
        byte[] half = FakeChatApp.frame(IpcFrame.FRAME, "{\"a\":1}");
        byte[] cut = java.util.Arrays.copyOf(half, half.length - 2);
        IpcChannel truncated = new IpcChannel(new Trickle(cut, 4, true));
        assertThrows(EOFException.class, () -> truncated.await(100));
    }

    @Test
    void aLengthThatIsNotAMessageIsRefused() {
        ByteBuffer bytes = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putInt(1).putInt(10_000_000);
        IpcChannel channel = new IpcChannel(new Trickle(bytes.array(), 8, false));
        assertThrows(IOException.class, () -> channel.await(100));
        ByteBuffer negative = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putInt(1).putInt(-1);
        IpcChannel other = new IpcChannel(new Trickle(negative.array(), 8, false));
        assertThrows(IOException.class, () -> other.await(100));
    }

    @Test
    void twoFramesInARowAreReadOneByOne() throws IOException {
        byte[] first = FakeChatApp.frame(IpcFrame.PING, "{\"n\":1}");
        byte[] second = FakeChatApp.frame(IpcFrame.CLOSE, "{\"code\":4000}");
        byte[] both = new byte[first.length + second.length];
        System.arraycopy(first, 0, both, 0, first.length);
        System.arraycopy(second, 0, both, first.length, second.length);
        IpcChannel channel = new IpcChannel(new Trickle(both, 5, false));
        assertEquals(IpcFrame.PING, channel.await(1000).opcode());
        IpcFrame closing = channel.await(1000);
        assertEquals(IpcFrame.CLOSE, closing.opcode());
        assertEquals("{\"code\":4000}", closing.json());
    }
}
