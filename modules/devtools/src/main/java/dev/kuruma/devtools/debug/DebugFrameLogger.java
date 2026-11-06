package dev.kuruma.devtools.debug;

import dev.kuruma.api.feature.FeatureCatalog;
import dev.kuruma.api.theme.ThemeService;
import dev.kuruma.core.KurumaCore;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

/**
 * Per-frame debug logger for the debug bundle.
 *
 * <p>Every rendered frame produces one line in the in-memory ring and in
 * {@code config/kuruma/debug/frames.log}. Console output is throttled to once per second so the
 * debug log stays usable. This class is only present in {@code kuruma-devtools}.</p>
 */
public final class DebugFrameLogger {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/debug");
    private static final long CONSOLE_INTERVAL_NANOS = 1_000_000_000L;
    private static final int FLUSH_INTERVAL_FRAMES = 60;

    private final DebugLogBuffer logs;
    private final boolean fileEnabled;
    private final Path logFile;

    private BufferedWriter writer;
    private long frame;
    private long lastFrameNanos;
    private long lastConsoleNanos;
    private float frameMs;
    private float fps;
    private volatile DebugSnapshot snapshot = DebugSnapshot.empty();

    public DebugFrameLogger(DebugLogBuffer logs) {
        this.logs = logs;
        this.fileEnabled = Boolean.parseBoolean(System.getProperty("kuruma.debug.frames", "true"));
        this.logFile = FabricLoader.getInstance()
            .getConfigDir()
            .resolve("kuruma")
            .resolve("debug")
            .resolve("frames.log");
    }

    public void start() {
        if (fileEnabled) {
            try {
                Files.createDirectories(logFile.getParent());
                writer = Files.newBufferedWriter(
                    logFile,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING,
                    StandardOpenOption.WRITE
                );
                LOGGER.info("Kuruma frame log: {}", logFile.toAbsolutePath());
            } catch (IOException exception) {
                throw new IllegalStateException("Cannot open Kuruma frame log: " + logFile, exception);
            }
        }
    }

    public void onFrame() {
        long now = System.nanoTime();
        frameMs = lastFrameNanos == 0L ? 0.0f : (now - lastFrameNanos) / 1_000_000.0f;
        lastFrameNanos = now;
        if (frameMs > 0.0f) {
            fps = 1000.0f / frameMs;
        }
        frame++;

        Minecraft minecraft = Minecraft.getInstance();
        Screen screen = minecraft.screen;
        String screenName = screen == null ? "none" : screen.getClass().getName();
        String line = "frame=" + frame
            + " fps=" + String.format(java.util.Locale.ROOT, "%.1f", fps)
            + " dt_ms=" + String.format(java.util.Locale.ROOT, "%.3f", frameMs)
            + " screen=" + screenName
            + " gui_scale=" + minecraft.getWindow().getGuiScale()
            + " gui=" + minecraft.getWindow().getGuiScaledWidth() + "x" + minecraft.getWindow().getGuiScaledHeight();

        logs.add("frame", line);
        if (writer != null) {
            try {
                writer.write(line);
                writer.newLine();
                if (frame % FLUSH_INTERVAL_FRAMES == 0) {
                    writer.flush();
                }
            } catch (IOException exception) {
                LOGGER.error("Kuruma frame log write failed; closing file logger", exception);
                closeWriter();
            }
        }

        if (now - lastConsoleNanos >= CONSOLE_INTERVAL_NANOS) {
            lastConsoleNanos = now;
            LOGGER.info("Kuruma frame {} fps={} dt={}ms screen={}", frame, fps, frameMs, screenName);
        }

        String theme = "unknown";
        int featureCount = 0;
        try {
            ThemeService themeService = KurumaCore.service(ThemeService.class);
            theme = themeService.palette().name();
            FeatureCatalog catalog = KurumaCore.service(FeatureCatalog.class);
            featureCount = catalog.features().size();
        } catch (RuntimeException exception) {
            LOGGER.debug("Kuruma debug state is not ready yet", exception);
        }
        snapshot = new DebugSnapshot(
            frame,
            fps,
            frameMs,
            screenName,
            minecraft.getWindow().getGuiScale(),
            minecraft.getWindow().getGuiScaledWidth(),
            minecraft.getWindow().getGuiScaledHeight(),
            theme,
            featureCount
        );
    }

    private void closeWriter() {
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException exception) {
                LOGGER.error("Kuruma frame log close failed", exception);
            }
            writer = null;
        }
    }

    DebugSnapshot snapshot() {
        return snapshot;
    }

    Path logFile() {
        return logFile;
    }

    /**
     * Immutable per-frame snapshot exposed through the debug API.
     */
    record DebugSnapshot(
        long frame,
        float fps,
        float frameMs,
        String screen,
        int guiScale,
        int guiWidth,
        int guiHeight,
        String theme,
        int featureCount
    ) {
        static DebugSnapshot empty() {
            return new DebugSnapshot(0, 0.0f, 0.0f, "none", 0, 0, 0, "unknown", 0);
        }
    }
}
