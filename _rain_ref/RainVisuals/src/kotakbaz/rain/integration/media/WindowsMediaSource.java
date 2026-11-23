package kotakbaz.rain.integration.media;

import com.sun.jna.Function;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.WString;
import com.sun.jna.platform.win32.Guid.GUID;
import com.sun.jna.ptr.ByteByReference;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import com.sun.jna.win32.StdCallLibrary;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.LockSupport;

/** Windows 10 1809+ GSMTC through Windows' combase API; no bundled MediaPlayerInfo DLL. */
final class WindowsMediaSource implements MediaSource {
    private static final String MANAGER_CLASS =
            "Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager";
    private static final String MANAGER_STATICS = "2050C4EE-11A0-57DE-AED7-C97C70338245";
    private static final String ASYNC_INFO = "00000036-0000-0000-C000-000000000046";
    private static final String RANDOM_ACCESS_STREAM = "905A0FE1-BC53-11DF-8C49-001E4FC686DA";
    private static final String BUFFER_FACTORY = "71AF914D-C10F-484B-BC50-14BC623B3A27";
    private static final String BUFFER_BYTE_ACCESS = "905A0FEF-BC53-11DF-8C49-001E4FC686DA";
    private static final String CLOSABLE = "30D5A829-7FA4-4026-83BB-D75BAE4EA99E";
    private final Map<String, BufferedImage> artwork = new LinkedHashMap<>();
    private Com manager;
    private boolean initialized;

    WindowsMediaSource() throws IOException {
        check(OsApi.API.RoInitialize(1));
        initialized = true;
        try (Com factory = activationFactory(MANAGER_CLASS, MANAGER_STATICS)) {
            manager = awaitObject(factory.object(6), 8);
            if (manager.isNull())
                throw new IOException("Windows returned no media session manager");
        } catch (IOException | RuntimeException | LinkageError exception) {
            close();
            throw exception;
        }
    }

    @Override
    public List<MediaSession> read() throws IOException {
        List<MediaSession> result = new ArrayList<>();
        try (Com sessions = manager.object(7)) {
            int size = Math.min(sessions.integer(7), 64);
            for (int index = 0; index < size; index++) {
                try (Com session = sessions.object(6, index)) {
                    String owner = session.string(6);
                    try (Com properties = awaitObject(session.object(7), 8);
                            Com playback = session.object(9);
                            Com timeline = session.object(8)) {
                        String title = properties.string(6);
                        String artist = properties.string(9);
                        long start = timeline.number(6);
                        long duration = Math.max(0, timeline.number(7) - start) / 10_000_000;
                        long position = Math.max(0, timeline.number(10) - start) / 10_000_000;
                        boolean playing = playback.integer(7) == 4;
                        String key = owner + '\u0000' + title + '\u0000' + artist;
                        if (!artwork.containsKey(key)) {
                            BufferedImage image = null;
                            try {
                                image = thumbnail(properties);
                            } catch (IOException | RuntimeException ignored) {
                            }
                            if (artwork.size() >= 16)
                                artwork.remove(artwork.keySet().iterator().next());
                            artwork.put(key, image);
                        }
                        MediaTrack track =
                                new MediaTrack(
                                        title,
                                        artist,
                                        artwork.get(key),
                                        position,
                                        duration,
                                        playing);
                        result.add(
                                new MediaSession(owner, track, action -> control(owner, action)));
                    }
                } catch (IOException ignored) {
                    // A media application may close its session between GetSessions and GetAt.
                }
            }
        }
        return result;
    }

    private void control(String owner, MediaSession.Action action) throws IOException {
        int slot =
                switch (action) {
                    case NEXT -> 16;
                    case PREVIOUS -> 17;
                    case PLAY_PAUSE -> 20;
                };
        try (Com sessions = manager.object(7)) {
            int size = Math.min(sessions.integer(7), 64);
            for (int index = 0; index < size; index++) {
                try (Com session = sessions.object(6, index)) {
                    if (!owner.equals(session.string(6))) continue;
                    try (Com operation = session.object(slot);
                            Com info = operation.query(ASYNC_INFO)) {
                        waitFor(operation, info);
                        ByteByReference accepted = new ByteByReference();
                        operation.call(8, accepted);
                        finishAsync(info);
                        if (accepted.getValue() == 0)
                            throw new IOException("Media application rejected " + action);
                    }
                    return;
                }
            }
        }
    }

    private static BufferedImage thumbnail(Com properties) throws IOException {
        try (Com reference = properties.object(15)) {
            if (reference.isNull()) return null;
            try (Com stream = awaitObject(reference.object(6), 8)) {
                try (Com random = stream.query(RANDOM_ACCESS_STREAM)) {
                    long size = random.number(6);
                    if (size <= 0 || size > MediaArtwork.MAX_BYTES) return null;
                    try (Com input = random.object(8, 0L);
                            Com factory =
                                    activationFactory(
                                            "Windows.Storage.Streams.Buffer", BUFFER_FACTORY);
                            Com buffer = factory.object(6, (int) size)) {
                        try (Com loaded =
                                        awaitObject(
                                                input.object(6, buffer.pointer, (int) size, 0),
                                                10);
                                Com access = loaded.query(BUFFER_BYTE_ACCESS)) {
                            int length = loaded.integer(7);
                            if (length <= 0 || length > MediaArtwork.MAX_BYTES) return null;
                            PointerByReference bytes = new PointerByReference();
                            access.call(3, bytes);
                            return MediaArtwork.decode(bytes.getValue().getByteArray(0, length));
                        }
                    }
                } finally {
                    closeStream(stream);
                }
            }
        }
    }

    private static Com activationFactory(String name, String iid) throws IOException {
        PointerByReference hstring = new PointerByReference();
        check(OsApi.API.WindowsCreateString(new WString(name), name.length(), hstring));
        try {
            PointerByReference result = new PointerByReference();
            check(OsApi.API.RoGetActivationFactory(hstring.getValue(), new GUID(iid), result));
            return new Com(result.getValue());
        } finally {
            OsApi.API.WindowsDeleteString(hstring.getValue());
        }
    }

    private static Com awaitObject(Com operation, int resultSlot) throws IOException {
        try (operation;
                Com info = operation.query(ASYNC_INFO)) {
            waitFor(operation, info);
            Com result = operation.object(resultSlot);
            finishAsync(info);
            return result;
        }
    }

    private static void waitFor(Com operation, Com info) throws IOException {
        long deadline = System.nanoTime() + 2_000_000_000L;
        while (true) {
            int status = info.integer(7);
            if (status == 1) return;
            if (status == 2 || status == 3) {
                int error = info.integer(8);
                finishAsync(info);
                throw new IOException(
                        "Windows media operation failed: 0x" + Integer.toHexString(error));
            }
            if (Thread.currentThread().isInterrupted() || System.nanoTime() >= deadline) {
                info.call(9);
                throw new IOException("Windows media operation timed out");
            }
            LockSupport.parkNanos(10_000_000L);
        }
    }

    private static void finishAsync(Com info) {
        try {
            info.call(10);
        } catch (IOException ignored) {
        }
    }

    private static void closeStream(Com stream) {
        try (Com closable = stream.query(CLOSABLE)) {
            closable.call(6);
        } catch (IOException ignored) {
        }
    }

    @Override
    public void close() {
        if (manager != null) {
            manager.close();
            manager = null;
        }
        artwork.clear();
        if (initialized) {
            OsApi.API.RoUninitialize();
            initialized = false;
        }
    }

    private static void check(int hresult) throws IOException {
        if (hresult < 0)
            throw new IOException("Windows media HRESULT 0x" + Integer.toHexString(hresult));
    }

    private static final class Com implements AutoCloseable {
        private Pointer pointer;

        Com(Pointer pointer) {
            this.pointer = pointer;
        }

        boolean isNull() {
            return pointer == null;
        }

        void call(int slot, Object... values) throws IOException {
            if (pointer == null) throw new IOException("Windows media interface is unavailable");
            Object[] arguments = new Object[values.length + 1];
            arguments[0] = pointer;
            System.arraycopy(values, 0, arguments, 1, values.length);
            Pointer address = pointer.getPointer(0).getPointer((long) slot * Native.POINTER_SIZE);
            check(Function.getFunction(address, Function.ALT_CONVENTION).invokeInt(arguments));
        }

        Com object(int slot, Object... values) throws IOException {
            PointerByReference result = new PointerByReference();
            Object[] arguments = new Object[values.length + 1];
            System.arraycopy(values, 0, arguments, 0, values.length);
            arguments[values.length] = result;
            call(slot, arguments);
            return new Com(result.getValue());
        }

        Com query(String iid) throws IOException {
            return object(0, new GUID(iid));
        }

        int integer(int slot) throws IOException {
            IntByReference value = new IntByReference();
            call(slot, value);
            return value.getValue();
        }

        long number(int slot) throws IOException {
            LongByReference value = new LongByReference();
            call(slot, value);
            return value.getValue();
        }

        String string(int slot) throws IOException {
            PointerByReference value = new PointerByReference();
            call(slot, value);
            if (value.getValue() == null) return "";
            try {
                IntByReference length = new IntByReference();
                Pointer text = OsApi.API.WindowsGetStringRawBuffer(value.getValue(), length);
                if (text == null || length.getValue() == 0) return "";
                if (length.getValue() < 0 || length.getValue() > 65536)
                    throw new IOException("Invalid media text size");
                return new String(
                        text.getByteArray(0, length.getValue() * 2), StandardCharsets.UTF_16LE);
            } finally {
                OsApi.API.WindowsDeleteString(value.getValue());
            }
        }

        public void close() {
            if (pointer == null) return;
            Pointer address = pointer.getPointer(0).getPointer(2L * Native.POINTER_SIZE);
            Function.getFunction(address, Function.ALT_CONVENTION)
                    .invokeInt(new Object[] {pointer});
            pointer = null;
        }
    }

    private interface Combase extends StdCallLibrary {
        int RoInitialize(int initType);

        void RoUninitialize();

        int RoGetActivationFactory(Pointer className, GUID iid, PointerByReference factory);

        int WindowsCreateString(WString source, int length, PointerByReference result);

        int WindowsDeleteString(Pointer value);

        Pointer WindowsGetStringRawBuffer(Pointer value, IntByReference length);
    }

    private static final class OsApi {
        private static final Combase API = Native.load("combase", Combase.class);
    }
}
