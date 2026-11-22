package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.setting.Settings;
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
}
