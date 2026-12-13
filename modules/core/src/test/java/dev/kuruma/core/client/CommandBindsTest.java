package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import dev.kuruma.api.client.CommandBinds;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class CommandBindsTest {
    @Test
    void commandsRoundTripAndOnlyOpenOnceOnTheirOwnKey() {
        List<String> opened = new ArrayList<>();
        var binds = new CommandBindsImpl(opened::add);
        binds.set(47, "/msg player_2 привет!");
        binds.set(3, "/home");
        JsonObject block = new JsonObject();
        binds.write(block);
        binds.clear();
        block.addProperty("bad", "/ignored");
        block.addProperty("-1", "/ignored");
        block.addProperty("52", "/first\n/second");
        binds.read(block);
        assertEquals(2, binds.entries().size());
        assertTrue(opened.isEmpty());
        assertFalse(binds.pressed(52));
        assertTrue(binds.pressed(47));
        assertEquals(List.of("/msg player_2 привет!"), opened);
        binds.set(47, null);
        assertFalse(binds.pressed(47));
        binds.clear();
        binds.write(block);
        assertTrue(block.isEmpty());
    }

    @Test
    void validatesTheWholeDraft() {
        assertFalse(CommandBinds.valid("/"));
        assertFalse(CommandBinds.valid("/ test"));
        assertFalse(CommandBinds.valid("home"));
        assertFalse(CommandBinds.valid("/foo\u00A7bar"));
        assertFalse(CommandBinds.valid("/" + "z".repeat(256)));
        assertTrue(CommandBinds.valid("/" + "z".repeat(255)));
    }
}
