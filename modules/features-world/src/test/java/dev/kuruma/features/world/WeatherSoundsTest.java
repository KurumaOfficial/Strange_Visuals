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
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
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

    @Test
    void aLoopIsStartedInTheWeatherCategoryFollowsTheVolumeAndFadesWhenTheRecordingChanges() {
        RecordingSounds recorded = new RecordingSounds();
        WeatherSounds weather = new WeatherSounds();
        weather.bind(recorded);
        RandomSource random = RandomSource.create(5);
        weather.follow("weather/downpour", false, 0.4f, random);
        weather.follow("weather/downpour", false, 0.9f, random);
        assertEquals(1, recorded.loops.size());
        RecordingSounds.RecordedLoop loop = recorded.loops.get(0);
        assertEquals("weather/downpour", loop.event);
        assertEquals(SoundSource.WEATHER, loop.category);
        assertEquals(0.4f, loop.start);
        assertEquals(0.9f, loop.target);
        // Under a roof the other recording takes over: the first fades out by its own ticks, the second starts.
        weather.follow("weather/downpour_inside", false, 0.9f, random);
        assertTrue(loop.fadedOut);
        assertEquals(2, recorded.loops.size());
        assertEquals("weather/downpour_inside", recorded.loops.get(1).event);
        // No weather: the loop fades, nothing new starts.
        weather.follow(null, false, 0.0f, random);
        assertTrue(recorded.loops.get(1).fadedOut);
        assertEquals(2, recorded.loops.size());
        assertTrue(recorded.flats.isEmpty());
    }

    @Test
    void stoppingEndsTheLoopAtOnceAndNoServiceMeansSilence() {
        RecordingSounds recorded = new RecordingSounds();
        WeatherSounds weather = new WeatherSounds();
        weather.follow("weather/snow", false, 0.5f, RandomSource.create(1));
        weather.bind(recorded);
        weather.follow("weather/snow", false, 0.5f, RandomSource.create(1));
        weather.stop();
        assertEquals(1, recorded.loops.size());
        assertTrue(recorded.loops.get(0).stoppedNow);
        weather.stop();
    }

    @Test
    void theHalloweenAccentsComeAsFlatSoundsOfTheWeatherCategoryAtSevenTenthsOfTheVolume() {
        RecordingSounds recorded = new RecordingSounds();
        WeatherSounds weather = new WeatherSounds();
        weather.bind(recorded);
        RandomSource random = RandomSource.create(9);
        for (int tick = 0; tick < 2000; tick++) {
            weather.follow("weather/halloween", true, 0.6f, random);
        }
        assertEquals(1, recorded.loops.size());
        // 160 to 559 ticks apart: between three and twelve in 2000 ticks.
        assertTrue(recorded.flats.size() >= 3 && recorded.flats.size() <= 13, "accents: " + recorded.flats.size());
        for (RecordingSounds.Flat accent : recorded.flats) {
            assertTrue(accent.event().startsWith("weather/") && !accent.event().equals("weather/halloween"), accent.event());
            assertEquals(SoundSource.WEATHER, accent.category());
            assertEquals(0.6f * 0.7f, accent.volume(), 1.0e-6f);
            assertEquals(1.0f, accent.pitch());
        }
        // The loop's own recording is not an accent, and a weather without accents makes none.
        int before = recorded.flats.size();
        for (int tick = 0; tick < 1000; tick++) {
            weather.follow("weather/snow", false, 0.6f, random);
        }
        assertEquals(before, recorded.flats.size());
    }
}
