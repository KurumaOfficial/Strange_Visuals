package dev.kuruma.core.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import dev.kuruma.api.Kuruma;
import dev.kuruma.api.client.MediaPlayback;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Writer;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Locale;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The computer's media controls through a small helper process (ADR-0461). On Windows the helper reads the Windows
 * media transport controls and prints one JSON line per change; it is unpacked from the core jar the first time
 * someone holds the service and started only while someone holds it. Elsewhere the service reports nothing.
 *
 * <p>The frame only reads a volatile {@link Track}; a new cover is decoded on the reader thread's bytes and uploaded
 * once, on the render thread, in {@link #cover()}.
 */
public final class PlatformMediaPlayback implements MediaPlayback {

    static final String HELPER_RESOURCE = "/dev/kuruma/core/media/media-helper.exe";
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/media");
    private static final Identifier COVER = Kuruma.id("dynamic/media_cover");
    private static final long RESTART_PAUSE_MILLIS = 5_000;
    private static final int RESTARTS = 5;

    private final Path binDirectory;
    private final boolean supported;
    private final Object lock = new Object();
    private int holders;
    private Process process;
    private Writer commands;
    private int restarts;
    private volatile Track track = Track.NONE;
    private volatile byte[] pendingCover;
    private volatile boolean coverChanged;
    private DynamicTexture coverTexture;
    private boolean hasCover;

    /** @param binDirectory where the helper is unpacked, under the mod's config directory */
    public PlatformMediaPlayback(Path binDirectory) {
        this(binDirectory, System.getProperty("os.name", "").toLowerCase(Locale.ROOT).startsWith("windows"));
    }

    PlatformMediaPlayback(Path binDirectory, boolean supported) {
        this.binDirectory = binDirectory;
        this.supported = supported && PlatformMediaPlayback.class.getResource(HELPER_RESOURCE) != null;
    }

    @Override
    public Track track() {
        return track;
    }

    @Override
    public boolean supported() {
        return supported;
    }

    @Override
    public void acquire() {
        synchronized (lock) {
            holders++;
            if (holders == 1 && supported) {
                restarts = 0;
                start();
            }
        }
    }

    @Override
    public void release() {
        synchronized (lock) {
            if (holders == 0) {
                return;
            }
            holders--;
            if (holders == 0) {
                stop();
                track = Track.NONE;
                pendingCover = null;
                coverChanged = true;
            }
        }
    }

    /** Stops the helper whoever holds it; for the end of the game. */
    public void shutdown() {
        synchronized (lock) {
            holders = 0;
            stop();
        }
    }

    @Override
    public void command(Command command) {
        String line = switch (command) {
            case TOGGLE -> "toggle\n";
            case NEXT -> "next\n";
            case PREVIOUS -> "prev\n";
        };
        synchronized (lock) {
            if (commands == null) {
                return;
            }
            try {
                commands.write(line);
                commands.flush();
            } catch (IOException e) {
                LOGGER.debug("The media helper did not take a command", e);
            }
        }
    }

    @Override
    public Identifier cover() {
        if (coverChanged) {
            coverChanged = false;
            byte[] bytes = pendingCover;
            hasCover = bytes != null && upload(bytes);
        }
        return hasCover ? COVER : null;
    }

    private boolean upload(byte[] png) {
        try {
            NativeImage image = NativeImage.read(new ByteArrayInputStream(png));
            if (coverTexture != null) {
                Minecraft.getInstance().getTextureManager().release(COVER);
            }
            coverTexture = new DynamicTexture(() -> "kuruma media cover", image);
            Minecraft.getInstance().getTextureManager().register(COVER, coverTexture);
            return true;
        } catch (IOException | RuntimeException e) {
            LOGGER.debug("Could not read the cover art", e);
            return false;
        }
    }

    private void start() {
        Path helper;
        try {
            helper = unpack();
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Could not unpack the media helper; media widgets show nothing", e);
            return;
        }
        try {
            Process started = new ProcessBuilder(helper.toString())
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .start();
            process = started;
            commands = new OutputStreamWriter(started.getOutputStream(), StandardCharsets.UTF_8);
            Thread reader = Thread.ofPlatform().name("kuruma-media").daemon().unstarted(() -> read(started));
            reader.start();
        } catch (IOException e) {
            LOGGER.warn("Could not start the media helper; media widgets show nothing", e);
            process = null;
            commands = null;
        }
    }

    private void stop() {
        Process running = process;
        process = null;
        if (commands != null) {
            try {
                commands.write("quit\n");
                commands.close();
            } catch (IOException e) {
                LOGGER.debug("The media helper was already gone", e);
            }
            commands = null;
        }
        if (running != null) {
            running.destroy();
        }
    }

    private void read(Process source) {
        try (BufferedReader lines = new BufferedReader(new InputStreamReader(source.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = lines.readLine()) != null) {
                accept(line);
            }
        } catch (IOException e) {
            LOGGER.debug("The media helper's output ended", e);
        }
        synchronized (lock) {
            if (process != source) {
                return;
            }
            // The helper died while someone still holds the service: try again after a pause, a few times.
            process = null;
            commands = null;
            track = Track.NONE;
            if (holders > 0 && restarts < RESTARTS) {
                restarts++;
                Thread.ofPlatform().name("kuruma-media-restart").daemon().start(() -> {
                    try {
                        Thread.sleep(RESTART_PAUSE_MILLIS);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    synchronized (lock) {
                        if (holders > 0 && process == null) {
                            start();
                        }
                    }
                });
            }
        }
    }

    /** Takes one line of the helper's output. */
    void accept(String line) {
        JsonObject json;
        try {
            if (!(JsonParser.parseString(line) instanceof JsonObject object)) {
                return;
            }
            json = object;
        } catch (JsonParseException e) {
            return;
        }
        switch (string(json, "t")) {
            case "state" -> track = new Track(true, string(json, "title"), string(json, "artist"), string(json, "album"),
                number(json, "pos"), number(json, "dur"), json.has("playing") && json.get("playing").getAsBoolean(),
                System.nanoTime());
            case "none" -> {
                track = Track.NONE;
                pendingCover = null;
                coverChanged = true;
            }
            case "cover" -> {
                try {
                    pendingCover = Base64.getDecoder().decode(string(json, "png"));
                } catch (IllegalArgumentException e) {
                    pendingCover = null;
                }
                coverChanged = true;
            }
            case "nocover" -> {
                pendingCover = null;
                coverChanged = true;
            }
            default -> {
            }
        }
    }

    private static String string(JsonObject json, String key) {
        JsonElement value = json.get(key);
        return value != null && value.isJsonPrimitive() ? value.getAsString() : "";
    }

    private static long number(JsonObject json, String key) {
        JsonElement value = json.get(key);
        try {
            return value != null && value.isJsonPrimitive() ? Math.max(0, value.getAsLong()) : 0;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** Copies the helper out of the jar under a name with its hash, so an update never runs an old copy. */
    private Path unpack() throws IOException {
        byte[] bytes;
        try (InputStream in = PlatformMediaPlayback.class.getResourceAsStream(HELPER_RESOURCE)) {
            if (in == null) {
                throw new IOException("Missing " + HELPER_RESOURCE);
            }
            bytes = in.readAllBytes();
        }
        String hash;
        try {
            hash = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)).substring(0, 12);
        } catch (NoSuchAlgorithmException e) {
            throw new IOException(e);
        }
        Path target = binDirectory.resolve("media-helper-" + hash + ".exe");
        if (Files.isRegularFile(target) && Files.size(target) == bytes.length) {
            return target;
        }
        Files.createDirectories(binDirectory);
        Path temporary = Files.createTempFile(binDirectory, "media-helper", ".tmp");
        Files.write(temporary, bytes);
        Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        return target;
    }
}
