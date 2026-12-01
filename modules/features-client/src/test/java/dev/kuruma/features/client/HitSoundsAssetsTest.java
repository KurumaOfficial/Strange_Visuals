package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import org.junit.jupiter.api.Test;

/** Every hit sound the choice offers has its file: a game sound's event and Ogg, or a WAV of the client's own. */
final class HitSoundsAssetsTest {

    private static final Path ASSETS = Path.of("..", "hooks", "src", "main", "resources", "assets", "kuruma");
    private static final Path WAVS = Path.of("..", "core", "src", "main", "resources", "assets", "kuruma", "wav");

    @Test
    void everySoundOfTheChoiceHasItsFile() throws IOException {
        JsonObject table = JsonParser.parseString(Files.readString(ASSETS.resolve("sounds.json"), StandardCharsets.UTF_8))
            .getAsJsonObject();
        for (HitSoundsFeature.HitSound sound : HitSoundsFeature.HitSound.values()) {
            if (sound.sound == null) {
                continue;
            }
            if (sound.wav()) {
                assertTrue(Files.size(WAVS.resolve(sound.sound + ".wav")) > 0, "no WAV for " + sound);
                continue;
            }
            assertTrue(table.has(sound.sound), "no event for " + sound);
            assertEquals("kuruma:" + sound.sound,
                table.getAsJsonObject(sound.sound).getAsJsonArray("sounds").get(0).getAsString());
            assertTrue(Files.size(ASSETS.resolve("sounds").resolve(sound.sound + ".ogg")) > 0, "no file for " + sound);
        }
    }

    @Test
    void bonesAndPumpkinAreWavsAfterSquishAndKeepTheSnapshotsBytes() throws IOException {
        HitSoundsFeature.HitSound[] all = HitSoundsFeature.HitSound.values();
        assertEquals(HitSoundsFeature.HitSound.BONES, all[HitSoundsFeature.HitSound.SQUISH.ordinal() + 1]);
        assertEquals(HitSoundsFeature.HitSound.PUMPKIN, all[HitSoundsFeature.HitSound.SQUISH.ordinal() + 2]);
        assertTrue(HitSoundsFeature.HitSound.PUMPKIN.wav());
        assertFalse(HitSoundsFeature.HitSound.SQUISH.wav());
        // 16-bit mono samples at 44.1 kHz: half a second and 0.45 s, as in the snapshot.
        assertFrames(WAVS.resolve("bones.wav"), 22050);
        assertFrames(WAVS.resolve("pumpkin.wav"), 19845);
    }

    private static void assertFrames(Path file, long frames) throws IOException {
        try (var audio = AudioSystem.getAudioInputStream(file.toFile())) {
            AudioFormat format = audio.getFormat();
            assertEquals(frames, audio.getFrameLength());
            assertEquals(1, format.getChannels());
            assertEquals(16, format.getSampleSizeInBits());
            assertEquals(44100f, format.getSampleRate());
        } catch (UnsupportedAudioFileException e) {
            throw new IOException(e);
        }
    }
}
