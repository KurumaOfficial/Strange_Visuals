package dev.kuruma.core.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

/** The key manager's recent keys (newest first, four at most) and its welcome note round-trip. */
class MenuMemoryKeysTest {

    @Test
    void recentKeysKeepTheNewestFour() {
        MenuMemoryImpl memory = new MenuMemoryImpl();
        AtomicInteger changes = new AtomicInteger();
        memory.listen(changes::incrementAndGet);
        for (int code : new int[] {65, 66, 67, 68, 69}) {
            memory.noteKey(code);
        }
        memory.noteKey(69);
        assertEquals(List.of(69, 68, 67, 66), memory.recentKeys());
        assertEquals(5, changes.get());
        memory.noteKey(67);
        assertEquals(List.of(67, 69, 68, 66), memory.recentKeys());
        memory.forgetKey(69);
        memory.forgetKey(1);
        assertEquals(List.of(67, 68, 66), memory.recentKeys());
        assertEquals(7, changes.get());
    }

    @Test
    void recentKeysAndWelcomeRoundTrip() {
        MenuMemoryImpl memory = new MenuMemoryImpl();
        memory.noteKey(82);
        memory.noteKey(0);
        assertFalse(memory.keysWelcomeClosed());
        memory.closeKeysWelcome();
        JsonObject block = new JsonObject();
        memory.write(block);
        MenuMemoryImpl read = new MenuMemoryImpl();
        read.read(block);
        assertEquals(List.of(0, 82), read.recentKeys());
        assertTrue(read.keysWelcomeClosed());
        JsonArray broken = new JsonArray();
        broken.add("x");
        broken.add(5);
        broken.add(5);
        block.add(MenuMemoryImpl.RECENT_KEYS, broken);
        block.addProperty(MenuMemoryImpl.KEYS_WELCOME, "yes");
        read.read(block);
        assertEquals(List.of(5), read.recentKeys());
        assertFalse(read.keysWelcomeClosed());
        read.forgetKeys();
        assertTrue(read.recentKeys().isEmpty());
    }
}
