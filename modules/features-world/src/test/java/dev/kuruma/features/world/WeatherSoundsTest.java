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
    void theBlizzardHasItsOutsideAndInsideRecordingsAndAutumnItsOwnLoopOutdoors() {
        assertEquals("weather/blizzard", WeatherSounds.event(WeatherSounds.Kind.BLIZZARD, true));
        assertEquals("weather/blizzard_inside", WeatherSounds.event(WeatherSounds.Kind.BLIZZARD, false));
        assertEquals("weather/autumn", WeatherSounds.event(WeatherSounds.Kind.AUTUMN, true));
        assertNull(WeatherSounds.event(WeatherSounds.Kind.AUTUMN, false));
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
        WeatherSounds weather = new WeatherSounds(new LoopArbiter());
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
        // The new one begins when the old one has fallen: one loop at a time (ADR-0357).
        assertEquals(1, recorded.loops.size());
        for (int tick = 0; tick < 40; tick++) {
            recorded.tick();
        }
        weather.follow("weather/downpour_inside", false, 0.9f, random);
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
        WeatherSounds weather = new WeatherSounds(new LoopArbiter());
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
        WeatherSounds weather = new WeatherSounds(new LoopArbiter());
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

    /** The length in ticks of an Ogg Vorbis file: its last page's sample position over the rate in its first header. */
    private static int ticksOf(Path file) throws IOException {
        byte[] bytes = Files.readAllBytes(file);
        int header = indexOf(bytes, new byte[] {1, 'v', 'o', 'r', 'b', 'i', 's'}, 0);
        int rate = java.nio.ByteBuffer.wrap(bytes, header + 12, 4).order(java.nio.ByteOrder.LITTLE_ENDIAN).getInt();
        int page = -1;
        for (int at = indexOf(bytes, new byte[] {'O', 'g', 'g', 'S'}, 0); at >= 0;
             at = indexOf(bytes, new byte[] {'O', 'g', 'g', 'S'}, at + 1)) {
            page = at;
        }
        long samples = java.nio.ByteBuffer.wrap(bytes, page + 6, 8).order(java.nio.ByteOrder.LITTLE_ENDIAN).getLong();
        return (int) Math.round(samples * 20.0 / rate);
    }

    private static int indexOf(byte[] bytes, byte[] pattern, int from) {
        for (int i = from; i <= bytes.length - pattern.length; i++) {
            int j = 0;
            while (j < pattern.length && bytes[i + j] == pattern[j]) {
                j++;
            }
            if (j == pattern.length) {
                return i;
            }
        }
        return -1;
    }

    @Test
    void everyLoopRecordingLastsTheCycleTheArbiterCounts() throws IOException {
        Path folder = TABLE.resolveSibling("sounds");
        for (WeatherSounds.Kind kind : WeatherSounds.Kind.values()) {
            for (boolean outside : new boolean[] {true, false}) {
                String event = WeatherSounds.event(kind, outside);
                if (event != null) {
                    assertEquals(LoopArbiter.CYCLE_TICKS, ticksOf(folder.resolve(event + ".ogg")), event);
                }
            }
        }
    }
}
