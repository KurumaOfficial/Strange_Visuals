/**
 * Low-level Discord IPC client.
 *
 * <p>Implements the binary framing protocol used by Discord's local IPC socket:
 * {@code [opcode: int32 LE][length: int32 LE][payload: UTF-8 JSON]}</p>
 *
 * <p>Connects to {@code \\.\pipe\discord-ipc-N} (Windows) or
 * {@code $XDG_RUNTIME_DIR/discord-ipc-N} / {@code /tmp/discord-ipc-N} (Unix).
 * No native library required.</p>
 *
 * <p>This class is package-private. External code uses {@link DiscordServiceImpl}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.discord;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import org.jetbrains.annotations.Nullable;
import Holo.Project.api.util.HoloLogger;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.UUID;

final class DiscordIPCClient implements Closeable {

    // ─── Opcodes ─────────────────────────────────────────────────────────────────
    static final int OPCODE_HANDSHAKE = 0;
    static final int OPCODE_FRAME     = 1;
    static final int OPCODE_CLOSE     = 2;
    static final int OPCODE_PING      = 3;
    static final int OPCODE_PONG      = 4;

    // ─── Constants ───────────────────────────────────────────────────────────────
    private static final int MAX_FRAME_BYTES = 4 * 1024 * 1024; // 4 MB safety cap

    // 1:1 оригинал: DiscordManager.init() использует "1363751101794619463"
    static final String CLIENT_ID = "1367107770406670447";

    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    // ─── State ────────────────────────────────────────────────────────────────────
    private Closeable pipeHandle;
    private InputStream  in;
    private OutputStream out;
    private volatile boolean connected = false;

    // ─── Connection ───────────────────────────────────────────────────────────────

    /**
     * Connects to Discord's IPC endpoint (tries indices 0–9).
     *
     * @return {@code true} if a connection was established
     */
    boolean connect() {
        String os = System.getProperty("os.name", "").toLowerCase(java.util.Locale.ROOT);
        return os.contains("win") ? connectWindows() : connectUnix();
    }

    private boolean connectWindows() {
        for (int i = 0; i < 10; i++) {
            try {
                @SuppressWarnings("resource") // closed via pipeHandle in close()
                RandomAccessFile raf = new RandomAccessFile("\\\\.\\pipe\\discord-ipc-" + i, "rw");
                in         = new FileInputStream(raf.getFD());
                out        = new FileOutputStream(raf.getFD());
                pipeHandle = raf;
                connected  = true;
                return true;
            } catch (IOException e) {
                HoloLogger.debug("Discord IPC: pipe index {} unavailable: {}", i, e.getMessage());
            }
        }
        return false;
    }

    private boolean connectUnix() {
        String[] searchDirs = {
            System.getenv("XDG_RUNTIME_DIR"),
            System.getenv("TMPDIR"),
            System.getProperty("java.io.tmpdir"),
            "/tmp",
        };
        for (String dir : searchDirs) {
            if (dir == null || dir.isEmpty()) continue;
            for (int i = 0; i < 10; i++) {
                try {
                    UnixDomainSocketAddress addr = UnixDomainSocketAddress.of(dir + "/discord-ipc-" + i);
                    SocketChannel ch = SocketChannel.open(addr);
                    in         = ch.socket().getInputStream();
                    out        = ch.socket().getOutputStream();
                    pipeHandle = ch;
                    connected  = true;
                    return true;
                } catch (Exception e) {
                    HoloLogger.debug("Discord IPC: socket {}/discord-ipc-{} unavailable: {}", dir, i, e.getMessage());
                }
            }
        }
        return false;
    }

    // ─── Handshake ────────────────────────────────────────────────────────────────

    /**
     * Sends the HANDSHAKE frame and waits for Discord's READY event.
     *
     * @return {@code data} object from the READY payload, or {@code null} if READY was not received
     * @throws IOException on I/O error
     */
    @Nullable
    JsonObject handshake() throws IOException {
        JsonObject hs = new JsonObject();
        hs.addProperty("v", 1);
        hs.addProperty("client_id", CLIENT_ID);
        writeFrame(OPCODE_HANDSHAKE, GSON.toJson(hs));

        // Read back the READY response (blocking)
        JsonObject frame = readFrame();
        if (frame == null) return null;

        if ("READY".equals(getStr(frame, "evt"))) {
            return frame.getAsJsonObject("data");
        }
        return null;
    }

    // ─── Rich Presence ────────────────────────────────────────────────────────────

    /**
     * Sends a {@code SET_ACTIVITY} command and reads the ACK response.
     *
     * <p>1:1 оригинал ({@code DiscordManager.updatePresence()}):
     * start timestamp, large seasonal image, two buttons (Download + Discord Server).</p>
     *
     * @param startTimestamp Unix timestamp (seconds) when the game session started
     * @throws IOException on I/O error or if Discord has closed the connection
     */
    void sendActivity(long startTimestamp) throws IOException {
        // timestamps
        JsonObject timestamps = new JsonObject();
        timestamps.addProperty("start", startTimestamp);

        // assets (seasonal image — 1:1 original)
        JsonObject assets = new JsonObject();
        assets.addProperty("large_image", seasonalImageUrl());
        assets.addProperty("large_text", "Holo Visuals");

        // buttons (1:1 original)
        JsonArray buttons = new JsonArray();
        JsonObject b1 = new JsonObject();
        b1.addProperty("label", "Download");
        b1.addProperty("url", "https://www.youtube.com/watch?v=OvoJATIyCj4");
        buttons.add(b1);
        JsonObject b2 = new JsonObject();
        b2.addProperty("label", "Discord Server");
        b2.addProperty("url", "https://discord.gg/nw7VQFdzgd");
        buttons.add(b2);

        // activity root
        JsonObject activity = new JsonObject();
        activity.add("timestamps", timestamps);
        activity.add("assets", assets);
        activity.add("buttons", buttons);

        // SET_ACTIVITY args
        JsonObject args = new JsonObject();
        args.addProperty("pid", (int) ProcessHandle.current().pid());
        args.add("activity", activity);

        // SET_ACTIVITY payload
        JsonObject payload = new JsonObject();
        payload.addProperty("cmd", "SET_ACTIVITY");
        payload.addProperty("nonce", UUID.randomUUID().toString());
        payload.add("args", args);

        writeFrame(OPCODE_FRAME, GSON.toJson(payload));

        // Read Discord's ACK to keep the pipe clean
        readFrame();
    }

    // ─── Frame I/O ────────────────────────────────────────────────────────────────

    private void writeFrame(int opcode, String json) throws IOException {
        byte[] data = json.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buf = ByteBuffer.allocate(8 + data.length).order(ByteOrder.LITTLE_ENDIAN);
        buf.putInt(opcode);
        buf.putInt(data.length);
        buf.put(data);
        synchronized (this) {
            out.write(buf.array());
            out.flush();
        }
    }

    /**
     * Reads one frame from the IPC stream (blocking).
     * Automatically responds to PING frames.
     *
     * @return parsed JSON object, or {@code null} for non-FRAME opcodes (PING/PONG)
     * @throws IOException if the connection is closed or a protocol error occurs
     */
    @Nullable
    private JsonObject readFrame() throws IOException {
        byte[] header = readExact(8);
        ByteBuffer buf = ByteBuffer.wrap(header).order(ByteOrder.LITTLE_ENDIAN);
        int opcode = buf.getInt();
        int length = buf.getInt();

        if (length < 0 || length > MAX_FRAME_BYTES) {
            throw new IOException("Discord IPC: invalid frame length " + length);
        }

        byte[] body = readExact(length);
        String bodyStr = new String(body, StandardCharsets.UTF_8);

        switch (opcode) {
            case OPCODE_CLOSE -> {
                connected = false;
                throw new IOException("Discord IPC: connection closed by Discord");
            }
            case OPCODE_PING -> {
                writeFrame(OPCODE_PONG, bodyStr);
                return null;
            }
            case OPCODE_PONG, OPCODE_HANDSHAKE -> {
                return null;
            }
            default -> { /* OPCODE_FRAME — fall through to parse */ }
        }

        try {
            return GSON.fromJson(bodyStr, JsonObject.class);
        } catch (JsonSyntaxException e) {
            return null;
        }
    }

    private byte[] readExact(int len) throws IOException {
        byte[] buf = new byte[len];
        int total = 0;
        while (total < len) {
            int r = in.read(buf, total, len - total);
            if (r < 0) throw new EOFException("Discord IPC: stream closed unexpectedly");
            total += r;
        }
        return buf;
    }

    // ─── Utilities ────────────────────────────────────────────────────────────────

    @Nullable
    static String getStr(JsonObject obj, String key) {
        JsonElement el = obj.get(key);
        return (el != null && !el.isJsonNull() && el.isJsonPrimitive()) ? el.getAsString() : null;
    }

    // ─── Rich Presence Image URLs ──────────────────────────────────────────────────
    //
    // Replace any URL below with the actual seasonal/holiday GIF you want.
    // Discord RPC accepts external image URLs (Giphy, Imgur CDN, etc.).
    // All slots currently share the default Holo Visuals image; swap them individually.
    //
    // Priority order (highest wins):
    //   1. Exact-date specials  (birthday, Halloween, Christmas, etc.)
    //   2. Seasonal fallback    (winter / spring / summer / autumn)

    /** Default Holo Visuals image — used as base for all unset slots. */
    private static final String IMAGE_DEFAULT =
        "https://media4.giphy.com/media/v1.Y2lkPTc5MGI3NjExMjNpYWt5M2Q5azBqYTkyOWo5MGxvMmhnZ2R2OWRkNmx1NnZhemxqaSZlcD12MV9pbnRlcm5hbF9naWZfYnlfaWQmY3Q9Zw/KbdF8DCgaoIVC8BHTK/giphy.gif";

    // ── Seasons ───────────────────────────────────────────────────────────────────

    /** December, January, February. 1:1 original: winter branch. */
    private static final String IMAGE_WINTER = IMAGE_DEFAULT;
    // TODO: replace with a winter/snow-themed GIF

    /** March, April, May. */
    private static final String IMAGE_SPRING = IMAGE_DEFAULT;
    // TODO: replace with a spring/blossom-themed GIF

    /** June, July, August. */
    private static final String IMAGE_SUMMER = IMAGE_DEFAULT;
    // TODO: replace with a summer-themed GIF

    /** September, October, November (non-holiday days). */
    private static final String IMAGE_AUTUMN = IMAGE_DEFAULT;
    // TODO: replace with an autumn/fall-themed GIF

    // ── Exact-date specials ───────────────────────────────────────────────────────

    /**
     * 28 September — developer's birthday.
     * Happy birthday, Kuruma! 🎂 (born 28.09.2010)
     */
    private static final String IMAGE_BIRTHDAY = IMAGE_DEFAULT;
    // TODO: replace with a birthday/cake-themed GIF

    /** 31 October — Halloween. 🎃 */
    private static final String IMAGE_HALLOWEEN = IMAGE_DEFAULT;
    // TODO: replace with a spooky/halloween GIF

    /** 25 December — Christmas Day. 🎄 */
    private static final String IMAGE_CHRISTMAS = IMAGE_DEFAULT;
    // TODO: replace with a christmas-themed GIF

    /** 31 December — New Year's Eve. 🎇 */
    private static final String IMAGE_NEW_YEAR_EVE = IMAGE_DEFAULT;
    // TODO: replace with a NYE fireworks GIF

    /** 1 January — New Year's Day. 🎊 */
    private static final String IMAGE_NEW_YEAR = IMAGE_DEFAULT;
    // TODO: replace with a new-year celebration GIF

    /** 14 February — Valentine's Day. 💝 */
    private static final String IMAGE_VALENTINES = IMAGE_DEFAULT;
    // TODO: replace with a hearts/romance GIF

    /** 8 March — International Women's Day. 🌸 */
    private static final String IMAGE_WOMENS_DAY = IMAGE_DEFAULT;
    // TODO: replace with a flowers GIF

    /** 1 April — April Fools' Day. 🤡 */
    private static final String IMAGE_APRIL_FOOLS = IMAGE_DEFAULT;
    // TODO: replace with a joke/funny GIF

    /**
     * Returns the Rich Presence large image URL for the current date.
     *
     * <p>Evaluation order:
     * <ol>
     *   <li>Exact-date specials (birthday, Halloween, Christmas, etc.) — highest priority.</li>
     *   <li>Seasonal fallback  (winter / spring / summer / autumn).</li>
     * </ol>
     * 1:1 оригинал base: {@code DiscordManager.updatePresence()} — winter vs default.</p>
     */
    private static String seasonalImageUrl() {
        LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        int day   = today.getDayOfMonth();

        // ── Priority 1: Exact-date specials ─────────────────────────────────────
        if (month == 9  && day == 28) return IMAGE_BIRTHDAY;      // 28 Sep — developer's birthday
        if (month == 10 && day == 31) return IMAGE_HALLOWEEN;     // 31 Oct — Halloween
        if (month == 12 && day == 25) return IMAGE_CHRISTMAS;     // 25 Dec — Christmas Day
        if (month == 12 && day == 31) return IMAGE_NEW_YEAR_EVE;  // 31 Dec — New Year's Eve
        if (month == 1  && day == 1)  return IMAGE_NEW_YEAR;      //  1 Jan — New Year's Day
        if (month == 2  && day == 14) return IMAGE_VALENTINES;    // 14 Feb — Valentine's Day
        if (month == 3  && day == 8)  return IMAGE_WOMENS_DAY;    //  8 Mar — International Women's Day
        if (month == 4  && day == 1)  return IMAGE_APRIL_FOOLS;   //  1 Apr — April Fools' Day

        // ── Priority 2: Seasonal fallback (1:1 original — winter vs default) ────
        if (month == 12 || month == 1 || month == 2) return IMAGE_WINTER;  // Dec–Feb
        if (month >= 3  && month <= 5)               return IMAGE_SPRING;  // Mar–May
        if (month >= 6  && month <= 8)               return IMAGE_SUMMER;  // Jun–Aug
        return IMAGE_AUTUMN;                                                // Sep–Nov
    }

    boolean isConnected() {
        return connected;
    }

    @Override
    public void close() {
        connected = false;
        try {
            if (pipeHandle != null) pipeHandle.close();
        } catch (IOException e) {
            HoloLogger.debug("Discord IPC: error during close: {}", e.getMessage());
        }
    }
}
