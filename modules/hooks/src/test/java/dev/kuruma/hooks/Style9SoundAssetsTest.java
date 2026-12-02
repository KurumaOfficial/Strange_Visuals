package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.api.client.Style9Sound;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import org.junit.jupiter.api.Test;

/**
 * The ninth style's menu sounds (ADR-0396): each file is the reference's recording, byte for byte, and only the
 * neutral ones are carried (no recording of another product: the directory holds exactly the listed files); each choice of the theme names an event of
 * {@code sounds.json}, and the event's file exists.
 */
final class Style9SoundAssetsTest {

    private static final Path ASSETS = Path.of("src", "main", "resources", "assets", "kuruma");

    /** File and the SHA-256 of the reference's bytes. */
    private static final String[] FILES = {
        "blip.ogg", "be5c51bfebafd1c66e61e082d2edea013ee4e0b6bb08f9453a10edf0eede6e3b",
        "blip2.ogg", "3dc651ca99a2d2a471bcfe8fa30f1dc8c60e0f2a94a44fbc396093160bbdb489",
        "bodysplat.ogg", "6e8baeb19ed3ef2c52c49863b5dfc61eefa6ceae90064730816e3e72182487ae",
        "click.ogg", "fb7b267da9f167328dc4a941a3bec89e69a450474dba708aee6efd93e3044c5c",
        "hover.ogg", "d0c2fcf306879f10c30066832ffcedb0aae47fbfe71446cf8ecc44c94768c7aa",
        "pickup.ogg", "dc97c0a10adaac274d5a818ef5b57a5855a4dc1df18fdff84da9693baaf3d13b",
        "pickup2.ogg", "f2112f807aea3e387a63a824233d51c06691837e9b052c64bb77b701dc3fee25",
        "rclick.ogg", "2eaa499939d173e73e3d260eb0e06200b61b180be1c1593f06bd613daa91d18c",
        "toolbox.ogg", "0c86b9151e880f54484eed71a9b0b1c94dde7d3a56def43719355fc83e373f2c",
        "warning.ogg", "e977f6098ced41b1dc377cc8659be70ec6cd546b0b1cb6f3f69b30dc6e97b6d3",
    };

    private static String sha256(Path file) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file)));
    }

    @Test
    void onlyTheListedFilesAreCarried() throws Exception {
        java.util.Set<String> listed = new java.util.TreeSet<>();
        for (int i = 0; i < FILES.length; i += 2) {
            listed.add(FILES[i]);
        }
        java.util.Set<String> found = new java.util.TreeSet<>();
        try (java.util.stream.Stream<Path> files = Files.list(ASSETS.resolve("sounds").resolve("style9"))) {
            files.forEach(file -> found.add(file.getFileName().toString()));
        }
        assertEquals(listed, found);
    }

    @Test
    void theFilesAreTheReferencesBytes() throws Exception {
        for (int i = 0; i < FILES.length; i += 2) {
            assertEquals(FILES[i + 1], sha256(ASSETS.resolve("sounds").resolve("style9").resolve(FILES[i])), FILES[i]);
        }
    }

    @Test
    void everyChoiceHasAnEventAndAFile() throws Exception {
        JsonObject table = JsonParser.parseString(Files.readString(ASSETS.resolve("sounds.json"), StandardCharsets.UTF_8))
            .getAsJsonObject();
        assertNull(Style9Sound.NONE.event());
        int chosen = 0;
        for (Style9Sound sound : Style9Sound.values()) {
            if (sound == Style9Sound.NONE) {
                continue;
            }
            chosen++;
            String event = sound.event();
            assertTrue(table.has(event), event);
            String name = table.getAsJsonObject(event).getAsJsonArray("sounds").get(0).getAsString();
            assertEquals("kuruma:" + event, name);
            assertTrue(Files.size(ASSETS.resolve("sounds").resolve(event + ".ogg")) > 0, event);
        }
        assertEquals(FILES.length / 2, chosen);
    }
}
