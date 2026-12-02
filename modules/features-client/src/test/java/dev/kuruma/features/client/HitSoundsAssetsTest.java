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

    @Test
    void theSixthStylesNineChoicesAreWavsAndItsFourMoansExist() throws IOException {
        HitSoundsFeature.HitSound[] all = HitSoundsFeature.HitSound.values();
        int first = HitSoundsFeature.HitSound.STYLE6_BELL.ordinal();
        assertEquals(HitSoundsFeature.HitSound.STYLE2_HIT_5.ordinal() + 1, first);
        int last = HitSoundsFeature.HitSound.STYLE6_HIT_3.ordinal();
        assertEquals(HitSoundsFeature.HitSound.STYLE7_BELL, all[last + 1]);
        assertEquals(9, last + 1 - first);
        for (int i = first; i <= last; i++) {
            assertTrue(all[i].wav(), all[i] + " must play as a WAV");
            if (all[i] != HitSoundsFeature.HitSound.STYLE6_MOAN) {
                assertTrue(Files.size(WAVS.resolve(all[i].sound + ".wav")) > 0, "no WAV for " + all[i]);
            }
        }
        assertEquals(4, HitSoundsFeature.STYLE6_MOANS.length);
        for (String moan : HitSoundsFeature.STYLE6_MOANS) {
            assertTrue(Files.size(WAVS.resolve(moan + ".wav")) > 0, moan);
        }
        // As the snapshot: the hit sounds are 44.1 kHz stereo, the moans 48 kHz stereo; the lengths in frames are its.
        assertFrames(WAVS.resolve("style6_hit1.wav"), 31104, 2, 44100f);
        assertFrames(WAVS.resolve("style6_moan3.wav"), 37154, 2, 48000f);
    }

    private static void assertFrames(Path file, long frames, int channels, float rate) throws IOException {
        try (var audio = AudioSystem.getAudioInputStream(file.toFile())) {
            assertEquals(frames, audio.getFrameLength());
            assertEquals(channels, audio.getFormat().getChannels());
            assertEquals(rate, audio.getFormat().getSampleRate());
        } catch (UnsupportedAudioFileException e) {
            throw new IOException(e);
        }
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
