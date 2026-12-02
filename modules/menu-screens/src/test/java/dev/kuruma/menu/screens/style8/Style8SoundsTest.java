package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.Sounds;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundSource;
import org.junit.jupiter.api.Test;

/** The opening sound of style 8's server list goes through the client's one sound service, once (ADR-0391). */
class Style8SoundsTest {

    /** Remembers what was asked of it. */
    private static final class Recording implements Sounds {
        final List<String> flat = new ArrayList<>();

        @Override public void play(String name, float volume, float pitch) {
            throw new AssertionError("the server list's sound is not placed in the world");
        }

        @Override public void playFlat(String event, SoundSource category, float volume, float pitch) {
            flat.add(event + "|" + category + "|" + volume + "|" + pitch);
        }

        @Override public Loop loop(String event, SoundSource category, float volume) {
            throw new AssertionError("not a loop");
        }

        @Override public void playWav(String name, float volumePercent) {
            throw new AssertionError("not a WAV");
        }

        @Override public void playWavFile(Path file, float volumePercent) {
            throw new AssertionError("not a WAV");
        }
    }

    @Test
    void openingTheListAsksTheServiceForOneFlatSoundOfTheMasterCategory() {
        Recording sounds = new Recording();
        Style8Sounds.serverListOpened(sounds);
        assertEquals(List.of("style8/open|MASTER|1.0|0.9"), sounds.flat);
    }

    @Test
    void theEventIsInTheClientsSoundTable() throws IOException {
        Path table = Path.of("..", "hooks", "src", "main", "resources", "assets", "kuruma", "sounds.json");
        JsonObject json = JsonParser.parseString(Files.readString(table, StandardCharsets.UTF_8)).getAsJsonObject();
        assertTrue(json.has(Style8Sounds.OPEN), "sounds.json has no event " + Style8Sounds.OPEN);
        String file = json.getAsJsonObject(Style8Sounds.OPEN).getAsJsonArray("sounds").get(0).getAsString();
        assertEquals("kuruma:" + Style8Sounds.OPEN, file);
        Path ogg = Path.of("..", "hooks", "src", "main", "resources", "assets", "kuruma", "sounds", Style8Sounds.OPEN + ".ogg");
        assertTrue(Files.size(ogg) > 1000, "the recording is missing: " + ogg);
    }
}
