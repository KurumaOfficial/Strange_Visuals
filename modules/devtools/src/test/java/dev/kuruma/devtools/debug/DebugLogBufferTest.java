package dev.kuruma.devtools.debug;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DebugLogBufferTest {
    @Test
    void keepsOnlyTheMostRecentEntries() {
        DebugLogBuffer buffer = new DebugLogBuffer();
        for (int i = 0; i < 9000; i++) {
            buffer.add("test", "line-" + i);
        }

        List<String> lines = buffer.snapshot(5);

        assertEquals(5, lines.size());
        assertTrue(lines.get(4).endsWith("line-8999"));
        assertEquals(9000L, buffer.sequence());
    }

    @Test
    void snapshotLimitIsClampedToAvailableEntries() {
        DebugLogBuffer buffer = new DebugLogBuffer();
        buffer.add("test", "first");
        buffer.add("test", "second");

        assertEquals(2, buffer.snapshot(100).size());
        assertEquals(0, buffer.snapshot(0).size());
    }
}
