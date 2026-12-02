package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

/** The catalogue, its three picture sets and the three emoji fonts that name them agree. */
final class EmojiCatalogTest {

    private static final String ROOT = "/assets/kuruma/";

    @Test
    void catalogueHasTheReferenceCount() {
        assertEquals(138, EmojiCatalog.shared().size());
    }

    @Test
    void everyEntryHasAPictureInEachSizeOfThatSize() throws IOException {
        for (EmojiCatalog.Entry entry : EmojiCatalog.shared().entries()) {
            for (int size : EmojiCatalog.SIZES) {
                try (InputStream in = EmojiCatalogTest.class.getResourceAsStream(ROOT + "textures/emoji/" + size + "/" + entry.code() + ".png")) {
                    assertNotNull(in, entry.code() + " in " + size);
                    BufferedImage image = ImageIO.read(in);
                    assertEquals(size, image.getWidth(), entry.code());
                    assertEquals(size, image.getHeight(), entry.code());
                }
            }
        }
    }

    @Test
    void fontsListTheCatalogueInOrderWithItsGlyphs() throws IOException {
        EmojiCatalog catalog = EmojiCatalog.shared();
        for (int size : EmojiCatalog.SIZES) {
            JsonArray providers;
            try (Reader in = new java.io.InputStreamReader(
                EmojiCatalogTest.class.getResourceAsStream(ROOT + "font/emoji_" + size + ".json"), StandardCharsets.UTF_8)) {
                providers = JsonParser.parseReader(in).getAsJsonObject().getAsJsonArray("providers");
            }
            assertEquals(catalog.size(), providers.size(), "providers in emoji_" + size);
            Set<String> glyphs = new HashSet<>();
            for (int i = 0; i < providers.size(); i++) {
                JsonObject provider = providers.get(i).getAsJsonObject();
                EmojiCatalog.Entry entry = catalog.entries().get(i);
                assertEquals("bitmap", provider.get("type").getAsString());
                assertEquals("kuruma:emoji/" + size + "/" + entry.code() + ".png", provider.get("file").getAsString());
                assertEquals(EmojiFeature.LINE, provider.get("height").getAsInt());
                assertEquals(8, provider.get("ascent").getAsInt());
                String chars = provider.getAsJsonArray("chars").get(0).getAsString();
                assertEquals(String.valueOf(entry.glyph()), chars);
                assertTrue(glyphs.add(chars), "glyph used twice");
            }
        }
    }

    @Test
    void namesAreUniqueTypeableAndLookedUpInAnyCase() {
        EmojiCatalog catalog = EmojiCatalog.shared();
        assertEquals("1f602", catalog.byName("JOY").code());
        assertEquals("1f602", catalog.byName("lol").code());
        assertEquals("1f44d-1f3fb", catalog.byName("+1").code());
        assertEquals(catalog.byName("heart"), catalog.byGlyph(EmojiCatalog.FIRST_GLYPH + catalog.byName("heart").index()));
        assertEquals(":joy:", catalog.byName("joy").typed());
    }

    @Test
    void aBadCatalogueIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> EmojiCatalog.parse(List.of("1f600 a", "1f601 a")));
        assertThrows(IllegalArgumentException.class, () -> EmojiCatalog.parse(List.of("1f600 bad name")));
        assertThrows(IllegalArgumentException.class, () -> EmojiCatalog.parse(List.of("1f600 no:colon")));
    }

    /**
     * SHA-256 of the list "file hash, two spaces, size/file" over all 414 pictures in path order: the reference's
     * pictures byte for byte (the same list over the reference's files gives this value).
     */
    private static final String REFERENCE_LIST_HASH = "1073d46fb59cff4697bf3709007121244f80a1648437e5ea185d17a01ae31e6d";

    @Test
    void thePicturesAreTheReferencesByteForByte() throws IOException, java.security.NoSuchAlgorithmException {
        java.nio.file.Path root = java.nio.file.Path.of("src", "main", "resources", "assets", "kuruma", "textures", "emoji");
        java.util.TreeMap<String, String> hashes = new java.util.TreeMap<>();
        for (int size : EmojiCatalog.SIZES) {
            try (java.util.stream.Stream<java.nio.file.Path> files = java.nio.file.Files.list(root.resolve(String.valueOf(size)))) {
                for (java.nio.file.Path file : files.toList()) {
                    byte[] digest = java.security.MessageDigest.getInstance("SHA-256").digest(java.nio.file.Files.readAllBytes(file));
                    hashes.put(size + "/" + file.getFileName(), java.util.HexFormat.of().formatHex(digest));
                }
            }
        }
        assertEquals(414, hashes.size());
        StringBuilder list = new StringBuilder();
        hashes.forEach((path, hash) -> list.append(hash).append("  ").append(path).append('\n'));
        byte[] all = java.security.MessageDigest.getInstance("SHA-256").digest(list.toString().getBytes(StandardCharsets.UTF_8));
        assertEquals(REFERENCE_LIST_HASH, java.util.HexFormat.of().formatHex(all));
    }
}
