package dev.kuruma.core.gui;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

/** Panel positions of a draggable click menu are kept in the menu block, read back, and reset together. */
class MenuMemoryPanelsTest {

    @Test
    void positionsRoundTripAndReportOnlyRealChanges() {
        MenuMemoryImpl memory = new MenuMemoryImpl();
        AtomicInteger changes = new AtomicInteger();
        memory.listen(changes::incrementAndGet);
        assertNull(memory.panelAt("combat"));
        memory.setPanelAt("combat", 12.5f, 40f);
        memory.setPanelAt("combat", 12.5f, 40f);
        memory.setPanelAt("combat", Float.NaN, 1f);
        assertEquals(1, changes.get());
        JsonObject block = new JsonObject();
        memory.write(block);
        MenuMemoryImpl read = new MenuMemoryImpl();
        read.read(block);
        assertArrayEquals(new float[] {12.5f, 40f}, read.panelAt("combat"));
        read.forgetPanels();
        assertNull(read.panelAt("combat"));
    }

    @Test
    void malformedEntriesAreDropped() {
        JsonObject block = new JsonObject();
        JsonObject placed = new JsonObject();
        JsonArray short1 = new JsonArray();
        short1.add(3);
        placed.add("a", short1);
        placed.addProperty("b", "x");
        block.add(MenuMemoryImpl.PANELS, placed);
        MenuMemoryImpl memory = new MenuMemoryImpl();
        memory.read(block);
        assertNull(memory.panelAt("a"));
        assertNull(memory.panelAt("b"));
    }
}
