package dev.kuruma.hooks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;

/**
 * The sixth style's recordings (ADR-0315 to ADR-0318) and the eighth style's opening sound (ADR-0391): every file is the reference's, byte for byte; every event of
 * {@code sounds.json} points at a file that exists; every event the code names is in {@code sounds.json}.
 */
final class SoundAssetsTest {

    private static final Path ASSETS = Path.of("src", "main", "resources", "assets", "kuruma");
    private static final Path WAVS = Path.of("..", "core", "src", "main", "resources", "assets", "kuruma", "wav");

    /** File and the SHA-256 of the reference's bytes: the kill scenes', the weather's and the server list's Ogg files. */
    private static final String[] OGG = {
        "kill/prison_close.ogg", "c25365c6109744a5fb57d1e3a8b3597a1162b6e6d9c01ad9fcf846765b863faf",
        "kill/prison_open.ogg", "654e0483d65e6e6bcb71d14a5b8139dc4ef71b7f42baad084253fd972946a3f5",
        "kill/sever.ogg", "8b0a85e629ceb3e6505eefb2b57108b596f6da2ffeee7bb1980961e8aaf17e9c",
        "kill/shahed_left.ogg", "d5f2d3ccea5436af87eac62a377045170ee38fcd49caffbf5c8f1a3691010b61",
        "kill/shahed_right.ogg", "6d99149284c175ae023cf55cedb27361bddb18c14d38d8e1ecaee6a029b819e7",
        "style8/open.ogg", "93c3c7395dae86fe2ab99cf473da94098527501226e22562f8ceed84e6b3fcc8",
        "weather/autumn.ogg", "da31cdf1868a05d227853b5f7a1541b6ced529e547c2b4a49562804d1c7d6d81",
        "weather/bell.ogg", "a66a90664d2f3c0fea97693ca95ee7e3ec9404fe5843c29e14e1428cbca4e8e7",
        "weather/blizzard.ogg", "546a4db862d632fe8737f8ad274088a5a4a14be9ed50bba5120e6ed35bd49707",
        "weather/blizzard_inside.ogg", "60d06444163db859ccc5c7edc71545a013f4336ecca5bbf60316375ae34e11bb",
        "weather/gust1.ogg", "2497c451a99de16464ec66c16312d766aa3577a0fc4c0e5f1775885499be6b1c",
        "weather/gust2.ogg", "bcbcad3244f098de2045fe0f076189ab9e7ae4d20f6aa1bd1a7b4d66d70970e5",
        "weather/gust3.ogg", "6c8d4802d763cf8b112f8a09899d3f44f2be609d4974e4c064b4c64dd424e6e0",
        "weather/halloween.ogg", "8e0bdb4614f584a8467af4282939d763c39beb045058f5527b1c835e8782e15a",
        "weather/leaves1.ogg", "9d156f23e3a8aa4ea4a972eb0a5aab1395858f5fea9e3fd442b96ad517cfd6ef",
        "weather/leaves2.ogg", "e64638d4d260b71f72e9fcaf2cac514fbaef2f6a9d1574a529f5bf2e1f979692",
        "weather/moan1.ogg", "2bdf3590eca7d82f9c93bbb85ed57454264098f24747250e608d4d6d2c92ce15",
        "weather/moan2.ogg", "af94ee31a1195e4382aeccc50ab8dfcf5def663e828d0b71ebda463bd62c3f5b",
        "weather/downpour.ogg", "d963b78400cfd100a5ef1dadc994919da41f1c3402d67cfee1dd801a6ea33560",
        "weather/downpour_inside.ogg", "8a8172cb02044fed8f30f06801aa0dabc8ae93e0fdaa88e032e894e0506a08f0",
        "weather/snow.ogg", "cb0479b5c55955751388b6e918f439bcf1518f0dfea36cff44096f95152981e4",
        "weather/storm.ogg", "09aad1d251d5c2c7ef4f4def99615719e84f68c80c531f38793ced40023a0a01",
        // The hand clips' cues (ADR-0389), from the second hand-clip set's reference.
        "handclip/firstspinv2.ogg", "5de54e27ac70280233b1c263ab74c0344f1812d3a8583d0b8cdcf16db302086e",
        "handclip/lastspinv2.ogg", "cbfd146397595b63114c5079136dde879195aa4b613667fb05a7f1f9931bcbdf",
        "handclip/load_bow.ogg", "02cca7cadc4a298eb85fe382d75becedf02bbfb7d73b5c9bfb560fa2d07df087",
        "handclip/move3.ogg", "0d348118fdb01d6433c219db65e83efbf392d95341c8473d254d2a9d5283f89a",
        "handclip/spin2.ogg", "0346333e3d3abd1a90309b2e3abe633edbb4edeac7afe40e4dab095f0133fe82",
        "handclip/sword-attack2.ogg", "93b1c2751625659d6a9b09d0f2d64734e3beac1564afbc785320cca359449174",
        // The seventh style's hit sounds (ADR-0415).
        "style7_bell.ogg", "e0a8c3b3c525c72e9cca50e5336f20393f6035b920d36d65111247ede1871156",
        "style7_bonk.ogg", "1e4b214369419583a5e379763ebd327ef054eab5bbfba2854f2ad3becd6e1630",
        "style7_bubble.ogg", "cada9afbfae3b4ee26c597a95d5f7c5136ddd8e7e0ac8cee128803718b1420b2",
        "style7_pop.ogg", "5df1bf34ddf86980f7cbc97afbb37ac7024b0658e8236a1fcca55b73560e52e7",
        "style7_uwu.ogg", "fda56fc5eefae28581a76de319346062e4a82f8de05857050a3711225c8d11bf",
        "style7_vk.ogg", "a57804a2646332fba81e41fad11b0735614d25e899d11d90aa91223c59d6b1b5"
    };

    /** The sixth style's hit sounds, WAV as in the reference. */
    private static final String[] WAV = {
        "style6_bell.wav", "5b3359cf5bae11c985a7065f02493282ad42a9e07c5cceda4ccfc538fb03e852",
        "style6_bonk.wav", "3f5aaf88352a44b7ec0016289447fee96c46d1acfb3cfa58ffbffbad47138dbf",
        "style6_bubble.wav", "fb7de07127169e80ac7af24b03a9453a6e753e55df5c9110417063e5b3e076cc",
        "style6_hit1.wav", "d841b9477dbbd6952bd3ab9ef6734f7d32186c4db165a88428481956db7eb6a0",
        "style6_hit2.wav", "71af87c623a67763c50c8ad8464ab6b886849a7b732c95aee6d23dca6f817cea",
        "style6_hit3.wav", "83b645192edac83795cd6e0175fd04a038b02167f3e2688556e734856794ec48",
        "style6_moan1.wav", "6c39d45c5e1503a73fa3c2cd8c7adc1ff2238f25db76112713e204b94e8d3187",
        "style6_moan2.wav", "6b88350774cfe24e55a4c79154e1199d495f42532cd30b357fc0f55c52c2cfc0",
        "style6_moan3.wav", "86b6af45a06aeb88b0971700d3b38d0659c07b003651bca73aa19ab09ed65632",
        "style6_moan4.wav", "98d50d479d9afd2f20707115fd350e5f49eb1e59129874fedde7b2399eb8caef",
        "style6_pop.wav", "f08f272359c7091f7e60126075842e5f976dac61a876c137b83a5b371a8a7dc2",
        "style6_uwu.wav", "9f2c2341f2b0b3210fd68a6b9aa2340a110cd7c9de879d4262e3b29ccdfbbb25"
    };

    private static JsonObject table() throws IOException {
        return JsonParser.parseString(Files.readString(ASSETS.resolve("sounds.json"), StandardCharsets.UTF_8)).getAsJsonObject();
    }

    private static String sha256(Path file) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(file)));
    }

    @Test
    void theFilesAreTheReferencesBytes() throws Exception {
        for (int i = 0; i < OGG.length; i += 2) {
            assertEquals(OGG[i + 1], sha256(ASSETS.resolve("sounds").resolve(OGG[i])), OGG[i]);
        }
        for (int i = 0; i < WAV.length; i += 2) {
            assertEquals(WAV[i + 1], sha256(WAVS.resolve(WAV[i])), WAV[i]);
        }
    }

    @Test
    void everyEventPointsAtAFileThatExists() throws IOException {
        JsonObject table = table();
        assertTrue(table.size() > 40);
        for (String event : table.keySet()) {
            for (JsonElement entry : table.getAsJsonObject(event).getAsJsonArray("sounds")) {
                String name = entry.isJsonObject() ? entry.getAsJsonObject().get("name").getAsString() : entry.getAsString();
                assertTrue(name.startsWith("kuruma:"), event + " is not in the client's namespace");
                Path file = ASSETS.resolve("sounds").resolve(name.substring("kuruma:".length()) + ".ogg");
                assertTrue(Files.size(file) > 0, event + " has no file " + file);
            }
        }
    }

    @Test
    void theServerListOpeningSoundIsAShortFileOfTheClientsNamespace() throws IOException {
        JsonElement entry = table().getAsJsonObject("style8/open").getAsJsonArray("sounds").get(0);
        assertEquals("kuruma:style8/open", entry.getAsString());
    }

    @Test
    void theLongLoopsAreStreamedAndTheShortOnesAreNot() throws IOException {
        JsonObject table = table();
        for (String loop : List.of("downpour", "downpour_inside", "storm", "snow", "blizzard", "blizzard_inside", "halloween", "autumn")) {
            JsonElement entry = table.getAsJsonObject("weather/" + loop).getAsJsonArray("sounds").get(0);
            assertTrue(entry.isJsonObject() && entry.getAsJsonObject().get("stream").getAsBoolean(), loop);
        }
        for (String name : List.of("kill/prison_open", "kill/prison_close", "kill/shahed_left", "kill/shahed_right", "kill/sever",
            "weather/bell", "weather/moan", "weather/gust", "weather/leaves")) {
            assertTrue(table.getAsJsonObject(name).getAsJsonArray("sounds").get(0).isJsonPrimitive(), name);
        }
    }

    @Test
    void theEventsTheCodeNamesExist() throws IOException {
        JsonObject table = table();
        Pattern named = Pattern.compile("\"((?:kill|weather)/[a-z_]+)\"");
        int found = 0;
        for (String module : List.of("features-visuals", "features-world")) {
            try (Stream<Path> sources = Files.walk(Path.of("..", module, "src", "main", "java"))) {
                for (Path source : sources.filter(path -> path.toString().endsWith(".java")).toList()) {
                    Matcher matcher = named.matcher(Files.readString(source, StandardCharsets.UTF_8));
                    while (matcher.find()) {
                        found++;
                        assertTrue(table.has(matcher.group(1)), source + " names an event that is not in sounds.json: "
                            + matcher.group(1));
                    }
                }
            }
        }
        // Prison (2), drone (2), the weather loops (4) and the Halloween one-shots (4).
        assertTrue(found >= 12, "found " + found);
    }
}
