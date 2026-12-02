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
 * The ninth style's menu sounds (ADR-0396): each file is the reference's recording, byte for byte (the one
 * recording under another client's name is stored as {@code rise}); each choice of the theme names an event of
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
        "cod.ogg", "da2e6f9188209a84a8d0fcfe11c5adbde049f3d0e96a2fb85cf6d99444b5750b",
        "css.ogg", "9bf7a3882217e70878e9b02f64cc6b26de2c5fbb8d1fde8dcf9cd61c9ea089ca",
        "hl2.ogg", "3b06f2b0101752c2d75d783749ce6dcf8348036395563ca454e2d50f40c2470b",
        "hover.ogg", "d0c2fcf306879f10c30066832ffcedb0aae47fbfe71446cf8ecc44c94768c7aa",
        "icq.ogg", "cb45f5cc90a375ac4b15bd65fd2ac66663022051f7b44eeb739c03a7cf6c7d76",
        "kaban.ogg", "dd802c41d4f165fb29ad1a812465c07df7f4745bc9df3452daf8a5afacc5e227",
        "pickup.ogg", "dc97c0a10adaac274d5a818ef5b57a5855a4dc1df18fdff84da9693baaf3d13b",
        "pickup2.ogg", "f2112f807aea3e387a63a824233d51c06691837e9b052c64bb77b701dc3fee25",
        "quake.ogg", "10fb4966598d0ce08c95456d3b77cc30cf9ad27ba7f4984828b77bd0ddc64c7d",
        "rclick.ogg", "2eaa499939d173e73e3d260eb0e06200b61b180be1c1593f06bd613daa91d18c",
        "rise.ogg", "81b2c09274e4c4b6692b05cc1c02b120682e01c0921e81faa50b36719ddd1249",
        "stalker.ogg", "5382c4bf13d7480e245e42d05ca131836ef7e872bc2ea1f924fb7a67d3f3b4ff",
        "steam.ogg", "2ef846ab37a77ce4b9a85737c8a456159938f9f51f5cfb6afedd1f7d12811523",
        "toolbox.ogg", "0c86b9151e880f54484eed71a9b0b1c94dde7d3a56def43719355fc83e373f2c",
        "vk.ogg", "5a27eecd0953352d61bbc9c5d304dc554253ed7b9d0851a3807b5bbf8028d624",
        "warning.ogg", "e977f6098ced41b1dc377cc8659be70ec6cd546b0b1cb6f3f69b30dc6e97b6d3",
        "whatsapp.ogg", "c3bca83a42855550fce75b077be31893125fb2c5faf8bc26a0d99fc0b0cb0434"
    };

    private static String sha256(Path file) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file)));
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
