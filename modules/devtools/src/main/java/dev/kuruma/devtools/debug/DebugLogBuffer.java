package dev.kuruma.devtools.debug;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Bounded in-memory log ring for the debug HTTP API.
 *
 * <p>Only the debug bundle loads this class. The release bundle does not contain
 * {@code kuruma-devtools}, so it has no runtime cost.</p>
 */
public final class DebugLogBuffer {
    private static final int MAX_ENTRIES = 8192;
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    private final Deque<String> entries = new ArrayDeque<>(MAX_ENTRIES);
    private long sequence;

    public DebugLogBuffer() {
    }

    public synchronized void add(String category, String message) {
        String line = TIME.format(LocalTime.now()) + " [" + category + "] " + message;
        if (entries.size() >= MAX_ENTRIES) {
            entries.removeFirst();
        }
        entries.addLast(line);
        sequence++;
    }

    synchronized List<String> snapshot(int limit) {
        int count = Math.max(0, Math.min(limit, entries.size()));
        List<String> result = new ArrayList<>(count);
        int skip = entries.size() - count;
        int index = 0;
        for (String entry : entries) {
            if (index++ >= skip) {
                result.add(entry);
            }
        }
        return result;
    }

    synchronized long sequence() {
        return sequence;
    }
}
