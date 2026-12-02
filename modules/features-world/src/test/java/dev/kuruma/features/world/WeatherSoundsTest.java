package dev.kuruma.features.world;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

/** Which recording the weather loops pick (ADR-0317), and that each of them is an event of the sound table. */
final class WeatherSoundsTest {

    private static final Path TABLE = Path.of("..", "hooks", "src", "main", "resources", "assets", "kuruma", "sounds.json");

    @Test
    void roofsAndWeathersPickTheirRecording() {
        assertEquals("weather/downpour", WeatherSounds.event(WeatherSounds.Kind.DOWNPOUR, true));
        assertEquals("weather/downpour_inside", WeatherSounds.event(WeatherSounds.Kind.DOWNPOUR, false));
        assertEquals("weather/storm", WeatherSounds.event(WeatherSounds.Kind.THUNDER, true));
        assertEquals("weather/downpour_inside", WeatherSounds.event(WeatherSounds.Kind.THUNDER, false));
        assertEquals("weather/snow", WeatherSounds.event(WeatherSounds.Kind.SNOW, true));
        assertNull(WeatherSounds.event(WeatherSounds.Kind.SNOW, false));
        assertEquals("weather/halloween", WeatherSounds.event(WeatherSounds.Kind.HALLOWEEN, true));
        assertNull(WeatherSounds.event(WeatherSounds.Kind.HALLOWEEN, false));
    }

    @Test
    void everyPickedEventIsInTheSoundTable() throws IOException {
        JsonObject table = JsonParser.parseString(Files.readString(TABLE, StandardCharsets.UTF_8)).getAsJsonObject();
        for (WeatherSounds.Kind kind : WeatherSounds.Kind.values()) {
            for (boolean outside : new boolean[] {true, false}) {
                String event = WeatherSounds.event(kind, outside);
                if (event != null) {
                    assertTrue(table.has(event), kind + " " + outside + " names " + event);
                }
            }
        }
    }
}
