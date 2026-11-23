package dev.kuruma.core.gui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.gson.JsonObject;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;

/** The dock layout's dock side is kept in the menu block and read back; unknown sides fall back to the bottom. */
class MenuMemoryDockTest {

    @Test
    void dockSideRoundTripsAndReportsChanges() {
        MenuMemoryImpl memory = new MenuMemoryImpl();
        AtomicInteger changes = new AtomicInteger();
        memory.listen(changes::incrementAndGet);
        assertEquals("bottom", memory.dockSide());
        memory.setDockSide("left");
        memory.setDockSide("left");
        memory.setDockSide("diagonal");
        assertEquals("left", memory.dockSide());
        assertEquals(1, changes.get());
        JsonObject block = new JsonObject();
        memory.write(block);
        MenuMemoryImpl read = new MenuMemoryImpl();
        read.read(block);
        assertEquals("left", read.dockSide());
        block.addProperty(MenuMemoryImpl.DOCK, "up");
        read.read(block);
        assertEquals("bottom", read.dockSide());
    }
}
