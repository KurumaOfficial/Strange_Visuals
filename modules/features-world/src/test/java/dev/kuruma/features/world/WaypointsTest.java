package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.LocalWaypoints.Entry;
import dev.kuruma.api.client.LocalWaypoints.Result;
import dev.kuruma.api.client.LocalWaypoints.Scope;
import dev.kuruma.api.client.WaypointIcon;
import dev.kuruma.api.hud.GpsView.WaypointLook;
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

    @Test
    void keepsSymbolsWhileOlderAndUnknownEntriesReadWithoutOne() {
        Scope overworld = new Scope("local:a", "minecraft:overworld");
        JsonObject stored = JsonParser.parseString("""
            {"entries":[
              {"world":"local:a","dimension":"minecraft:overworld","name":"Old","x":1.0,"y":2.0,"z":3.0,"visible":true},
              {"world":"local:a","dimension":"minecraft:overworld","name":"Base","x":4.0,"y":5.0,"z":6.0,
               "visible":true,"icon":"shield"},
              {"world":"local:a","dimension":"minecraft:overworld","name":"Odd","x":7.0,"y":8.0,"z":9.0,
               "visible":false,"icon":"rocket"}
            ]}
            """).getAsJsonObject();
        var store = new Waypoints(Settings.of("gps"), () -> overworld);
        store.read(stored);
        List<Entry> read = store.entries(overworld);
        assertNull(read.get(0).icon());
        assertEquals(WaypointIcon.SHIELD, read.get(1).icon());
        assertNull(read.get(2).icon());

        var renamed = new Entry("Keep", read.get(1).position(), 0xFF336699, true, WaypointIcon.DEATH);
        assertEquals(Result.SAVED, store.save(overworld, read.get(1), renamed));
        JsonObject saved = new JsonObject();
        store.write(saved);
        var entries = saved.getAsJsonArray("entries");
        assertFalse(entries.get(0).getAsJsonObject().has("icon"));
        assertEquals("death", entries.get(1).getAsJsonObject().get("icon").getAsString());
        assertFalse(entries.get(2).getAsJsonObject().has("icon"));

        var restored = new Waypoints(Settings.of("gps"), () -> overworld);
        restored.read(saved);
        assertEquals(renamed, restored.entries(overworld).get(1));
        for (WaypointIcon icon : WaypointIcon.values()) {
            assertEquals(icon, WaypointIcon.byId(icon.id()));
        }
    }

    @Test
    void looksDefaultToTheCompassAndPlacedLooksFadeNearThePoint() {
        var waypoints = new Waypoints(Settings.of("gps"));
        assertEquals(WaypointLook.STYLE4, waypoints.look());
        assertEquals(1.0f, waypoints.scale());
        assertEquals(0.0f, Waypoints.fadeAlpha(3.0, 3.0));
        assertEquals(0.5f, Waypoints.fadeAlpha(5.0, 3.0));
        assertEquals(1.0f, Waypoints.fadeAlpha(7.0, 3.0));
        assertEquals(1.0f, Waypoints.fadeAlpha(19.0, 3.0));
        assertEquals(0.25f, Waypoints.fadeAlpha(1.0, 0.0));
    }

    @Test
    void distancesUseRussianPluralsAndThePanelRoundsTwice() {
        assertEquals("message.gps.waypointdistance.under", Waypoints.distanceKey(0.4));
        assertEquals(1, Waypoints.meters(0.4));
        assertEquals("message.gps.waypointdistance.one", Waypoints.distanceKey(1.2));
        assertEquals("message.gps.waypointdistance.few", Waypoints.distanceKey(1.6));
        assertEquals("message.gps.waypointdistance.few", Waypoints.distanceKey(4.4));
        assertEquals("message.gps.waypointdistance.many", Waypoints.distanceKey(4.6));
        assertEquals("message.gps.waypointdistance.many", Waypoints.distanceKey(11.0));
        assertEquals("message.gps.waypointdistance.many", Waypoints.distanceKey(13.0));
        assertEquals("message.gps.waypointdistance.one", Waypoints.distanceKey(21.0));
        assertEquals("message.gps.waypointdistance.few", Waypoints.distanceKey(22.0));
        assertEquals(5, Waypoints.meters(4.6));
        assertEquals(3, Waypoints.panelMeters(2.45));
        assertEquals(2, Waypoints.panelMeters(2.44));
        assertEquals(20, Waypoints.panelMeters(19.96));
    }

    @Test
    void deathKeepsOnePointPerScopeAndLeavesThePlayersOwnPointAlone() {
        Scope overworld = new Scope("local:a", "minecraft:overworld");
        Scope nether = new Scope("local:a", "minecraft:the_nether");
        var scope = new AtomicReference<>(overworld);
        var store = new Waypoints(Settings.of("gps"), scope::get);
        var base = new Entry("Base", new Vec3(1, 2, 3), null, true, WaypointIcon.HOME);
        assertEquals(Result.SAVED, store.save(overworld, null, base));

        assertEquals(Result.SAVED, store.markDeath(overworld, new Vec3(10.5, 64, -3.25), "Death"));
        assertEquals(Result.SAVED, store.markDeath(overworld, new Vec3(-7, 70, 8), "Death"));
        var death = new Entry("Death", new Vec3(-7, 70, 8), Waypoints.DEATH_COLOR, true, WaypointIcon.DEATH);
        assertEquals(List.of(base, death), store.entries(overworld));

        var own = new Entry("Grave", new Vec3(0, 0, 0), null, true);
        assertEquals(Result.SAVED, store.save(overworld, null, own));
        assertEquals(Result.DUPLICATE, store.markDeath(overworld, new Vec3(5, 5, 5), "Grave"));
        assertEquals(own, store.entries(overworld).get(2));

        scope.set(nether);
        assertEquals(Result.SAVED, store.markDeath(nether, new Vec3(1, 40, 1), "Death"));
        assertEquals(1, store.entries(nether).size());
        assertEquals(Result.UNAVAILABLE, store.markDeath(overworld, new Vec3(1, 40, 1), "Death"));
    }

    @Test
    void pointKeysNumberNewPointsAndRemoveTheNewestOfTheScope() {
        Scope overworld = new Scope("local:a", "minecraft:overworld");
        Scope nether = new Scope("local:a", "minecraft:the_nether");
        var scope = new AtomicReference<>(overworld);
        var store = new Waypoints(Settings.of("gps"), scope::get);
        var home = new Entry("2", new Vec3(0, 0, 0), null, true);
        assertEquals(Result.SAVED, store.save(overworld, null, home));

        var first = store.addByKey(overworld, new Vec3(4, 70, -9), Waypoints.KeyPlace.TARGET);
        assertEquals(new Entry("1", new Vec3(4, 70, -9), Waypoints.TARGET_COLOR, true, WaypointIcon.FAST), first);
        var second = store.addByKey(overworld, new Vec3(-1, 64, 3), Waypoints.KeyPlace.PLAYER);
        assertEquals(new Entry("3", new Vec3(-1, 64, 3), null, true, null), second);
        assertEquals(List.of(home, first, second), store.entries(overworld));

        assertEquals(second, store.removeNewest(overworld));
        assertEquals(first, store.removeNewest(overworld));
        assertEquals(List.of(home), store.entries(overworld));

        scope.set(nether);
        assertNull(store.removeNewest(nether));
        assertEquals("1", store.addByKey(nether, new Vec3(0, 40, 0), Waypoints.KeyPlace.PLAYER).name());
        assertNull(store.addByKey(overworld, new Vec3(0, 40, 0), Waypoints.KeyPlace.PLAYER));
        assertTrue(store.entries(overworld).isEmpty());
    }
}
