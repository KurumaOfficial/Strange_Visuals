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
 * median, average and worst time per call, calls per frame, the frame rate with the median frame
 * time, and the bytes the render thread allocated per frame, in all and in each section (nested
 * sections count in their parents too). The median is the number to compare
 * before and after a change: one garbage collection or JIT pause moves the average and the worst
 * time a lot at low frame rates and the median hardly at all. Render thread only.
 */
public final class Timings {

    /** Whether measuring is on; fixed for the run. */
    public static final boolean ENABLED = Boolean.getBoolean("kuruma.profile");

    private static final long REPORT_SECONDS = 10;
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/profile");
    private static final Map<String, Section> SECTIONS = new HashMap<>();
    private static final Section FRAMES = new Section();
    private static long lastFrame;
    private static final com.sun.management.ThreadMXBean THREADS =
        (com.sun.management.ThreadMXBean) ManagementFactory.getThreadMXBean();
    private static long windowStart;
    private static long frames;
    private static long allocatedAtStart = -1;
    /** The thread's allocated bytes at each open section's start, innermost last. */
    private static final long[] OPEN = new long[64];
    private static int depth;

    private Timings() {
    }

    /** The start of a section; 0 when measuring is off. */
    public static long start() {
        if (!ENABLED) {
            return 0;
        }
        if (depth < OPEN.length) {
            OPEN[depth] = THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId());
        }
        depth++;
        return System.nanoTime();
    }

    /** Ends a section begun at {@code start}; {@code section} should be a constant or cached string. */
    public static void end(String section, long start) {
        if (!ENABLED) {
            return;
        }
        long elapsed = System.nanoTime() - start;
        long bytes = 0;
        if (depth > 0) {
            depth--;
            if (depth < OPEN.length) {
                bytes = THREADS.getThreadAllocatedBytes(Thread.currentThread().threadId()) - OPEN[depth];
            }
        }
        Section entry = SECTIONS.computeIfAbsent(section, key -> new Section());
        entry.add(elapsed);
        entry.bytes += bytes;
    }

    /** One section's samples in the current window. */
    private static final class Section {
        long total;
        long bytes;
        long max;
        long[] samples = new long[256];
        int count;

        void add(long elapsed) {
            total += elapsed;
            max = Math.max(max, elapsed);
            if (count == samples.length) {
                samples = java.util.Arrays.copyOf(samples, count * 2);
            }
            samples[count++] = elapsed;
        }

        long median() {
            long[] sorted = java.util.Arrays.copyOf(samples, count);
            java.util.Arrays.sort(sorted);
            return count == 0 ? 0 : sorted[count / 2];
        }

        void clear() {
            total = 0;
            bytes = 0;
            max = 0;
            count = 0;
        }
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
            lastFrame = now;
            allocatedAtStart = THREADS.getThreadAllocatedBytes(thread);
            return;
        }
        frames++;
        FRAMES.add(now - lastFrame);
        lastFrame = now;
        if (now - windowStart < REPORT_SECONDS * 1_000_000_000L) {
            return;
        }
        long allocated = THREADS.getThreadAllocatedBytes(thread) - allocatedAtStart;
        double seconds = (now - windowStart) / 1e9;
        StringBuilder report = new StringBuilder(String.format(Locale.ROOT,
            "%.1f FPS, %.2f ms/frame (median %.2f ms), render thread %.1f KB/frame",
            frames / seconds, seconds * 1000 / frames, FRAMES.median() / 1e6, allocated / 1024.0 / frames));
        List<Map.Entry<String, Section>> sorted = new ArrayList<>(SECTIONS.entrySet());
        sorted.removeIf(entry -> entry.getValue().count == 0);
        sorted.sort((a, b) -> Long.compare(b.getValue().total, a.getValue().total));
        for (Map.Entry<String, Section> entry : sorted) {
            Section t = entry.getValue();
            report.append(String.format(Locale.ROOT,
                "%n  %-32s %8.1f us/frame  median %7.1f us  avg %7.1f us  max %7.1f us  %5.1f calls/frame  %7.2f KB/frame",
                entry.getKey(), t.total / 1000.0 / frames, t.median() / 1000.0, t.total / 1000.0 / t.count,
                t.max / 1000.0, (double) t.count / frames, t.bytes / 1024.0 / frames));
        }
        LOGGER.info(report.toString());
        for (Section section : SECTIONS.values()) {
            section.clear();
        }
        FRAMES.clear();
        frames = 0;
        // A section left open by an exception must not skew the next window.
        depth = 0;
        windowStart = now;
        allocatedAtStart = THREADS.getThreadAllocatedBytes(thread);
    }
}
