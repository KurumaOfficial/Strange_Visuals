package kotakbaz.rain.integration.media;

import com.sun.jna.Library;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** MPRIS on the desktop session bus using the OS libdbus and Minecraft's existing JNA. */
final class LinuxMediaSource implements MediaSource {
    private static final String PLAYER_PATH = "/org/mpris/MediaPlayer2";
    private static final String PLAYER_INTERFACE = "org.mpris.MediaPlayer2.Player";
    private static final String PLAYER_PREFIX = "org.mpris.MediaPlayer2.";
    private final Map<String, BufferedImage> artwork = new LinkedHashMap<>();
    private final DBus dbus;
    private Pointer connection;

    LinuxMediaSource() throws IOException {
        dbus = Native.load("dbus-1", DBus.class, Map.of(Library.OPTION_STRING_ENCODING, "UTF-8"));
        if (dbus.dbus_threads_init_default() == 0) throw new IOException("Cannot initialize D-Bus");
        connection = dbus.dbus_bus_get_private(0, null);
        if (connection == null) throw new IOException("Desktop session bus is unavailable");
        dbus.dbus_connection_set_exit_on_disconnect(connection, 0);
    }

    @Override
    public List<MediaSession> read() throws IOException {
        List<MediaSession> result = new ArrayList<>();
        Object names =
                call(
                        "org.freedesktop.DBus",
                        "/org/freedesktop/DBus",
                        "org.freedesktop.DBus",
                        "ListNames");
        if (!(names instanceof List<?> players)) return result;
        for (Object item : players) {
            if (!(item instanceof String owner) || !owner.startsWith(PLAYER_PREFIX)) continue;
            try {
                Object values =
                        call(
                                owner,
                                PLAYER_PATH,
                                "org.freedesktop.DBus.Properties",
                                "GetAll",
                                PLAYER_INTERFACE);
                if (!(values instanceof Map<?, ?> properties)) continue;
                if ("Stopped".equals(properties.get("PlaybackStatus"))) continue;
                if (!(properties.get("Metadata") instanceof Map<?, ?> metadata)) continue;
                String title = text(metadata.get("xesam:title"));
                Object artists = metadata.get("xesam:artist");
                String artist =
                        artists instanceof List<?> list
                                ? list.stream()
                                        .map(LinuxMediaSource::text)
                                        .collect(Collectors.joining(", "))
                                : text(artists);
                String artUrl = text(metadata.get("mpris:artUrl"));
                String key = owner + '\u0000' + title + '\u0000' + artist + '\u0000' + artUrl;
                if (!artwork.containsKey(key)) {
                    BufferedImage image = null;
                    if (!artUrl.isEmpty()) {
                        try {
                            image = MediaArtwork.load(artUrl);
                        } catch (IOException | RuntimeException ignored) {
                        }
                    }
                    if (artwork.size() >= 16) artwork.remove(artwork.keySet().iterator().next());
                    artwork.put(key, image);
                }
                MediaTrack track =
                        new MediaTrack(
                                title,
                                artist,
                                artwork.get(key),
                                number(properties.get("Position")) / 1_000_000,
                                number(metadata.get("mpris:length")) / 1_000_000,
                                "Playing".equals(properties.get("PlaybackStatus")));
                result.add(
                        new MediaSession(
                                owner,
                                track,
                                action -> {
                                    String method =
                                            switch (action) {
                                                case NEXT -> "Next";
                                                case PREVIOUS -> "Previous";
                                                case PLAY_PAUSE -> "PlayPause";
                                            };
                                    call(owner, PLAYER_PATH, PLAYER_INTERFACE, method);
                                }));
            } catch (IOException ignored) {
                // A player can disconnect while its metadata is being fetched.
            }
        }
        return result;
    }

    private Object call(
            String destination, String path, String iface, String method, String... arguments)
            throws IOException {
        if (connection == null || dbus.dbus_connection_get_is_connected(connection) == 0)
            throw new IOException("D-Bus disconnected");
        Pointer message = dbus.dbus_message_new_method_call(destination, path, iface, method);
        if (message == null) throw new IOException("Cannot allocate D-Bus message");
        try {
            if (arguments.length > 0) {
                try (Memory iterator = iterator()) {
                    dbus.dbus_message_iter_init_append(message, iterator);
                    for (String value : arguments) {
                        byte[] encoded = value.getBytes(StandardCharsets.UTF_8);
                        try (Memory string = new Memory(encoded.length + 1L)) {
                            string.write(0, encoded, 0, encoded.length);
                            string.setByte(encoded.length, (byte) 0);
                            PointerByReference reference = new PointerByReference(string);
                            if (dbus.dbus_message_iter_append_basic(
                                            iterator, 's', reference.getPointer())
                                    == 0) {
                                throw new IOException("Cannot append D-Bus argument");
                            }
                        }
                    }
                }
            }
            Pointer reply =
                    dbus.dbus_connection_send_with_reply_and_block(connection, message, 1500, null);
            if (reply == null) throw new IOException("No D-Bus response for " + method);
            try (Memory iterator = iterator()) {
                if (dbus.dbus_message_get_type(reply) == 3)
                    throw new IOException("D-Bus rejected " + method);
                if (dbus.dbus_message_iter_init(reply, iterator) == 0) return null;
                return value(iterator, 0);
            } finally {
                dbus.dbus_message_unref(reply);
            }
        } finally {
            dbus.dbus_message_unref(message);
        }
    }

    private Object value(Pointer iterator, int depth) throws IOException {
        if (depth > 12) throw new IOException("Excessive D-Bus metadata nesting");
        int type = dbus.dbus_message_iter_get_arg_type(iterator);
        if (type == 'a' || type == 'v' || type == 'e') {
            try (Memory child = iterator()) {
                dbus.dbus_message_iter_recurse(iterator, child);
                if (type == 'v') return value(child, depth + 1);
                if (type == 'a' && dbus.dbus_message_iter_get_arg_type(child) == 'e') {
                    Map<String, Object> result = new LinkedHashMap<>();
                    do {
                        if (result.size() >= 2048)
                            throw new IOException("Excessive D-Bus metadata size");
                        try (Memory entry = iterator()) {
                            dbus.dbus_message_iter_recurse(child, entry);
                            String key = text(value(entry, depth + 1));
                            dbus.dbus_message_iter_next(entry);
                            result.put(key, value(entry, depth + 1));
                        }
                    } while (dbus.dbus_message_iter_next(child) != 0);
                    return result;
                }
                List<Object> result = new ArrayList<>();
                while (dbus.dbus_message_iter_get_arg_type(child) != 0) {
                    if (result.size() >= 2048) throw new IOException("Excessive D-Bus array size");
                    result.add(value(child, depth + 1));
                    if (dbus.dbus_message_iter_next(child) == 0) break;
                }
                return result;
            }
        }
        try (Memory basic = new Memory(8)) {
            switch (type) {
                case 's', 'o', 'g':
                    dbus.dbus_message_iter_get_basic(iterator, basic);
                    Pointer string = basic.getPointer(0);
                    return string == null ? "" : string.getString(0, "UTF-8");
                case 'x', 't':
                    dbus.dbus_message_iter_get_basic(iterator, basic);
                    return basic.getLong(0);
                case 'i', 'u':
                    dbus.dbus_message_iter_get_basic(iterator, basic);
                    return basic.getInt(0);
                case 'b':
                    dbus.dbus_message_iter_get_basic(iterator, basic);
                    return basic.getInt(0) != 0;
                case 'd':
                    dbus.dbus_message_iter_get_basic(iterator, basic);
                    return basic.getDouble(0);
                default:
                    return null;
            }
        }
    }

    private static Memory iterator() {
        // DBusMessageIter is 72 bytes on 64-bit and 56 bytes on 32-bit libdbus ABIs.
        Memory memory = new Memory(128);
        memory.clear();
        return memory;
    }

    private static String text(Object value) {
        return value == null ? "" : value.toString();
    }

    private static long number(Object value) {
        return value instanceof Number number ? Math.max(0, number.longValue()) : 0;
    }

    @Override
    public void close() {
        if (connection != null) {
            dbus.dbus_connection_close(connection);
            dbus.dbus_connection_unref(connection);
            connection = null;
        }
        artwork.clear();
    }

    private interface DBus extends Library {
        int dbus_threads_init_default();

        Pointer dbus_bus_get_private(int busType, Pointer error);

        void dbus_connection_set_exit_on_disconnect(Pointer connection, int exit);

        int dbus_connection_get_is_connected(Pointer connection);

        void dbus_connection_close(Pointer connection);

        void dbus_connection_unref(Pointer connection);

        Pointer dbus_message_new_method_call(
                String destination, String path, String iface, String method);

        void dbus_message_unref(Pointer message);

        int dbus_message_get_type(Pointer message);

        Pointer dbus_connection_send_with_reply_and_block(
                Pointer connection, Pointer message, int timeout, Pointer error);

        int dbus_message_iter_init(Pointer message, Pointer iterator);

        void dbus_message_iter_init_append(Pointer message, Pointer iterator);

        int dbus_message_iter_append_basic(Pointer iterator, int type, Pointer value);

        int dbus_message_iter_get_arg_type(Pointer iterator);

        void dbus_message_iter_recurse(Pointer iterator, Pointer child);

        int dbus_message_iter_next(Pointer iterator);

        void dbus_message_iter_get_basic(Pointer iterator, Pointer value);
    }
}
