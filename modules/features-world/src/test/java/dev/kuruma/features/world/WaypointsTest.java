package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.LocalWaypoints.Entry;
import dev.kuruma.api.client.LocalWaypoints.Result;
import dev.kuruma.api.client.LocalWaypoints.Scope;
import dev.kuruma.api.setting.Settings;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

final class WaypointsTest {

    @Test
    void restoresPointNamesInSeparateDimensionsWithCustomAppearanceAndVisibility() {
        JsonObject stored = JsonParser.parseString("""
            {"entries":[
              {"world":"local:a","dimension":"minecraft:overworld","name":"Home","x":-1.25,"y":8.0,"z":2.5,
               "color":"#CC4070","visible":false},
              {"world":"local:a","dimension":"minecraft:the_nether","name":"Home","x":0.0,"y":48.0,"z":3.0,
               "visible":true}
            ]}
            """).getAsJsonObject();
        var waypoints = new Waypoints(Settings.of("gps"));
        waypoints.read(stored);
        JsonObject saved = new JsonObject();
        waypoints.write(saved);
        assertEquals(stored, saved);
    }

    @Test
    void acceptsFiniteSignedCoordinatesAndRejectsMalformedNamesAndValues() {
        assertEquals(new Vec3(-5.5, 0, 23.6), Waypoints.position("-5.5", "0", "23.6"));
        assertEquals(0xFF08CABE, Waypoints.parseColor("#08cabe"));
        assertEquals(0xFFFF0000, Waypoints.parseColor("Red"));
        assertEquals("Маяк", Waypoints.name("Маяк"));
        assertThrows(IllegalArgumentException.class, () -> Waypoints.position("NaN", "0", "Infinity"));
        assertThrows(IllegalArgumentException.class, () -> Waypoints.parseColor("#F0"));
        assertThrows(IllegalArgumentException.class, () -> Waypoints.name("Two words"));
    }

    @Test
    void savedEditsKeepOrderAndDoNotRenameTheSamePointInAnotherDimension() {
        Scope overworld = new Scope("local:a", "minecraft:overworld");
        Scope nether = new Scope("local:a", "minecraft:the_nether");
        var scope = new AtomicReference<>(overworld);
        var edits = new AtomicInteger();
        var store = new Waypoints(Settings.of("gps"), scope::get);
        store.listen(edits::incrementAndGet);
        var home = new Entry("Home", new Vec3(2.25, 12, -5), null, true);
        var camp = new Entry("Camp", new Vec3(2, 3, 4), null, true);
        var mine = new Entry("Mine", new Vec3(2.25, 10, -5), 0xFFCC4070, false);

        assertEquals(Result.SAVED, store.save(overworld, null, home));
        assertEquals(Result.SAVED, store.save(overworld, null, camp));
        assertEquals(Result.DUPLICATE, store.save(overworld, home, new Entry("camp", Vec3.ZERO, null, true)));
        assertEquals(Result.SAVED, store.save(overworld, home, mine));
        assertEquals(Result.MISSING, store.save(overworld, home, camp));
        assertEquals(Result.SAVED, store.save(overworld, mine, mine));
        assertEquals(List.of(mine, camp), store.entries(overworld));
        assertThrows(UnsupportedOperationException.class, () -> store.entries(overworld).clear());

        scope.set(nether);
        assertEquals(Result.UNAVAILABLE, store.save(overworld, null, home));
        assertFalse(store.remove(overworld, mine));
        assertEquals(Result.SAVED, store.save(nether, null, home));
        JsonObject saved = new JsonObject();
        store.write(saved);
        assertEquals(4, edits.get());

        var restored = new Waypoints(Settings.of("gps"), scope::get);
        restored.read(saved);
        assertEquals(List.of(home), restored.entries(nether));
        assertTrue(restored.entries(overworld).isEmpty());
        scope.set(overworld);
        assertEquals(List.of(mine, camp), restored.entries(overworld));
        assertTrue(restored.remove(overworld, camp));
        assertEquals(List.of(mine), restored.entries(overworld));
        scope.set(null);
        assertEquals(Result.UNAVAILABLE, restored.save(overworld, null, home));
        assertTrue(restored.entries(overworld).isEmpty());
    }
}
