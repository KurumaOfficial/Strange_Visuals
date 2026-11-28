package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

/** Every hit sound the choice offers has an event in the sound table and its file; the two of the 2.0 snapshot included. */
final class HitSoundsAssetsTest {

    private static final Path ASSETS = Path.of("..", "hooks", "src", "main", "resources", "assets", "kuruma");

    @Test
    void everySoundOfTheChoiceHasItsEventAndFile() throws IOException {
        JsonObject table = JsonParser.parseString(Files.readString(ASSETS.resolve("sounds.json"), StandardCharsets.UTF_8))
            .getAsJsonObject();
        for (HitSoundsFeature.HitSound sound : HitSoundsFeature.HitSound.values()) {
            if (sound.sound == null || sound.style2()) {
                continue;
            }
            assertTrue(table.has(sound.sound), "no event for " + sound);
            assertEquals("kuruma:" + sound.sound,
                table.getAsJsonObject(sound.sound).getAsJsonArray("sounds").get(0).getAsString());
            assertTrue(Files.size(ASSETS.resolve("sounds").resolve(sound.sound + ".ogg")) > 0, "no file for " + sound);
        }
    }

    @Test
    void bonesAndPumpkinFollowSquish() {
        HitSoundsFeature.HitSound[] all = HitSoundsFeature.HitSound.values();
        assertEquals(HitSoundsFeature.HitSound.BONES, all[HitSoundsFeature.HitSound.SQUISH.ordinal() + 1]);
        assertEquals(HitSoundsFeature.HitSound.PUMPKIN, all[HitSoundsFeature.HitSound.SQUISH.ordinal() + 2]);
        assertTrue(!HitSoundsFeature.HitSound.PUMPKIN.style2());
    }
}
