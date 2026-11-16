package dev.kuruma.features.client;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Whether the operating system uses a dark appearance: the Windows app setting or the macOS
 * interface style. Other systems are read as light. The check starts a process, so it runs off the
 * game thread and its answer is picked up on a later tick.
 */
final class SystemDarkMode {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/theme");
    private static final long INTERVAL_MS = 5000;

    private volatile boolean dark;
    private long lastCheck = Long.MIN_VALUE;
    private CompletableFuture<Boolean> pending;
    private boolean failureReported;

    boolean dark() {
        return dark;
    }

    /** Starts a check if the last one is older than five seconds; never blocks. */
    void refresh(long nowMillis) {
        if (pending != null) {
            if (!pending.isDone()) {
                return;
            }
            dark = pending.getNow(dark);
            pending = null;
        }
        if (lastCheck != Long.MIN_VALUE && nowMillis - lastCheck < INTERVAL_MS) {
            return;
        }
        lastCheck = nowMillis;
        pending = CompletableFuture.supplyAsync(this::query);
    }

    private boolean query() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        try {
            if (os.contains("win")) {
                String line = firstLineContaining(new ProcessBuilder("reg", "query",
                    "HKEY_CURRENT_USER\\Software\\Microsoft\\Windows\\CurrentVersion\\Themes\\Personalize",
                    "/v", "AppsUseLightTheme"), "AppsUseLightTheme");
                return line != null && line.contains("0x0");
            }
            if (os.contains("mac")) {
                String line = firstLineContaining(new ProcessBuilder("defaults", "read", "-g", "AppleInterfaceStyle"), "");
                return line != null && line.trim().equalsIgnoreCase("Dark");
            }
        } catch (IOException | InterruptedException e) {
            if (!failureReported) {
                failureReported = true;
                LOGGER.warn("Could not read the system appearance; the System theme follows Light", e);
            }
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
        }
        return false;
    }

    private static String firstLineContaining(ProcessBuilder builder, String marker)
        throws IOException, InterruptedException {
        Process process = builder.redirectErrorStream(true).start();
        try (BufferedReader reader = new BufferedReader(
            new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
            String found = null;
            for (String line; (line = reader.readLine()) != null; ) {
                if (found == null && line.contains(marker)) {
                    found = line;
                }
            }
            process.waitFor(5, TimeUnit.SECONDS);
            return found;
        } finally {
            process.destroy();
        }
    }
}
