package dev.kuruma.core.perf;

import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Measures how long each part of the client takes, for proving optimisations with numbers
 * (Docs/STYLE_PORTS.md, "Производительность").
 *
 * <p>Off unless the game is started with {@code -Dkuruma.profile=true}; when off every call is one
 * read of a constant and nothing else. When on, each section's time is summed with
 * {@link System#nanoTime()} and, every {@value #REPORT_SECONDS} seconds, the log gets each section's
 * average and worst time per call, calls per frame, the frame rate, and the bytes the render thread
 * allocated per frame. Render thread only.
 */
public final class Timings {

    /** Whether measuring is on; fixed for the run. */
    public static final boolean ENABLED = Boolean.getBoolean("kuruma.profile");

    private static final long REPORT_SECONDS = 10;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/profile");
    private static final Map<String, long[]> SECTIONS = new HashMap<>();
    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
    private static long windowStart;
    private static long frames;
    private static long allocatedAtStart = -1;

    private Timings() {
    }

    /** The start of a section; 0 when measuring is off. */
    public static long start() {
        return ENABLED ? System.nanoTime() : 0;
    }

    /** Ends a section begun at {@code start}; {@code section} should be a constant or cached string. */
    public static void end(String section, long start) {
        if (!ENABLED) {
            return;
        }
        long elapsed = System.nanoTime() - start;
        long[] totals = SECTIONS.computeIfAbsent(section, key -> new long[3]);
        totals[0] += elapsed;
        totals[1]++;
        totals[2] = Math.max(totals[2], elapsed);
    }

    /** Counts a rendered frame and reports when the window is over. */
    public static void frame() {
        if (!ENABLED) {
            return;
        }
        long now = System.nanoTime();
        long thread = Thread.currentThread().threadId();
        if (allocatedAtStart < 0) {
            windowStart = now;
            allocatedAtStart = THREADS.getThreadAllocatedBytes(thread);
            return;
        }
        frames++;
        if (now - windowStart < REPORT_SECONDS * 1_000_000_000L) {
            return;
        }
        long allocated = THREADS.getThreadAllocatedBytes(thread) - allocatedAtStart;
        double seconds = (now - windowStart) / 1e9;
        StringBuilder report = new StringBuilder(String.format(Locale.ROOT,
            "%.1f FPS, %.2f ms/frame, render thread %.1f KB/frame",
            frames / seconds, seconds * 1000 / frames, allocated / 1024.0 / frames));
        List<Map.Entry<String, long[]>> sorted = new ArrayList<>(SECTIONS.entrySet());
        sorted.sort((a, b) -> Long.compare(b.getValue()[0], a.getValue()[0]));
        for (Map.Entry<String, long[]> section : sorted) {
            long[] t = section.getValue();
            report.append(String.format(Locale.ROOT, "%n  %-32s %8.1f us/frame  avg %7.1f us  max %7.1f us  %5.1f calls/frame",
                section.getKey(), t[0] / 1000.0 / frames, t[0] / 1000.0 / t[1], t[2] / 1000.0, (double) t[1] / frames));
        }
        LOGGER.info(report.toString());
        SECTIONS.clear();
        frames = 0;
        windowStart = now;
        allocatedAtStart = THREADS.getThreadAllocatedBytes(thread);
    }
}
