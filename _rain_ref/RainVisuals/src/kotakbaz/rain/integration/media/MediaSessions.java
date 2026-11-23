package kotakbaz.rain.integration.media;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

/** Called only on Rain-MediaUtil; native OS handles stay on their owning worker thread. */
public final class MediaSessions {
    private static final Logger LOGGER = LoggerFactory.getLogger(MediaSessions.class);
    private static MediaSource source;
    private static long retryAt;
    private static boolean failureReported;

    private MediaSessions() {}

    public static List<MediaSession> getMediaSessions() {
        if (retryAt != 0 && System.nanoTime() - retryAt < 0) return List.of();
        try {
            if (source == null) {
                String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
                if (os.startsWith("windows")) source = new WindowsMediaSource();
                else if (os.contains("linux")) source = new LinuxMediaSource();
                else return List.of();
            }
            List<MediaSession> result = source.read();
            failureReported = false;
            return result;
        } catch (IOException | RuntimeException | LinkageError exception) {
            if (!failureReported)
                LOGGER.warn("System media integration unavailable: {}", exception.toString());
            failureReported = true;
            close();
            retryAt = System.nanoTime() + 10_000_000_000L;
            return List.of();
        }
    }

    public static void close() {
        if (source != null) {
            source.close();
            source = null;
        }
    }
}
