package dev.kuruma.features.visuals.cape;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** The player's own capes folder (ADR-0233): which pictures count, their ids, the sizes read from headers. */
final class FolderCapesTest {

    private static void png(Path file, int width, int height) throws IOException {
        ImageIO.write(new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB), "png", file.toFile());
    }

    @Test
    void aPictureIsACapeWhenItIsTheLayoutOrTheCapesAreaInAnyEnlargement() {
        assertTrue(FolderCapes.fits(64, 32));
        assertTrue(FolderCapes.fits(128, 64));
        assertTrue(FolderCapes.fits(2048, 1024));
        assertTrue(FolderCapes.fits(22, 17));
        assertTrue(FolderCapes.fits(44, 34));
        assertTrue(FolderCapes.fits(176, 136));
        assertFalse(FolderCapes.fits(64, 64));
        assertFalse(FolderCapes.fits(23, 17));
        assertFalse(FolderCapes.fits(44, 33));
        assertFalse(FolderCapes.fits(0, 0));
        assertFalse(FolderCapes.fits(-64, -32));
    }

    @Test
    void theFolderListsOnlyPngAndGifCapesByNameWithoutRegardToCase(@TempDir Path folder) throws IOException {
        png(folder.resolve("b_cape.png"), 64, 32);
        png(folder.resolve("A_cape.PNG"), 22, 17);
        png(folder.resolve("square.png"), 64, 64);
        Files.writeString(folder.resolve("notes.txt"), "hello");
        Files.write(folder.resolve("broken.png"), new byte[] {1, 2, 3});
        Files.createDirectory(folder.resolve("sub.png"));
        List<FolderCapes.Cape> capes = FolderCapes.scan(folder);
        assertEquals(List.of("A_cape", "b_cape"), capes.stream().map(FolderCapes.Cape::name).toList());
        assertEquals(22, capes.get(0).width());
        assertEquals(17, capes.get(0).height());
        assertFalse(capes.get(0).animated());
        assertEquals(List.of(), FolderCapes.scan(folder.resolve("missing")));
    }

    @Test
    void aGifIsReadByItsLogicalScreen(@TempDir Path folder) throws IOException {
        byte[] gif = new byte[13];
        System.arraycopy("GIF89a".getBytes(), 0, gif, 0, 6);
        gif[6] = 64;
        gif[8] = 32;
        Files.write(folder.resolve("moving.gif"), gif);
        Files.write(folder.resolve("wrong.gif"), new byte[] {'G', 'I', 'F', '8', '9', 'a', 5, 0, 5, 0, 0, 0, 0});
        List<FolderCapes.Cape> capes = FolderCapes.scan(folder);
        assertEquals(1, capes.size());
        assertTrue(capes.get(0).animated());
        assertEquals(64, capes.get(0).width());
        assertEquals(32, capes.get(0).height());
        assertNull(FolderCapes.size(folder.resolve("moving.gif"), false), "a GIF is not a PNG");
    }

    @Test
    void idsAreValidCosmeticIdsAndTellSimilarNamesApart() {
        String a = FolderCapes.idOf("My Cape!.png");
        String b = FolderCapes.idOf("my cape?.png");
        assertTrue(a.matches("[a-z][a-z0-9_]*"), a);
        assertTrue(b.matches("[a-z][a-z0-9_]*"), b);
        assertNotEquals(a, b);
        assertEquals(a, FolderCapes.idOf("My Cape!.png"));
        assertTrue(FolderCapes.idOf("Плащ.png").matches("[a-z][a-z0-9_]*"));
        assertTrue(FolderCapes.idOf("x".repeat(300) + ".png").length() < 64);
    }

    @Test
    void theFingerprintChangesWhenAFileComesGoesOrChanges(@TempDir Path folder) throws IOException {
        assertEquals(0, FolderCapes.fingerprint(folder.resolve("missing")));
        long empty = FolderCapes.fingerprint(folder);
        png(folder.resolve("one.png"), 64, 32);
        long one = FolderCapes.fingerprint(folder);
        assertNotEquals(empty, one);
        assertEquals(one, FolderCapes.fingerprint(folder));
        png(folder.resolve("two.png"), 64, 32);
        assertNotEquals(one, FolderCapes.fingerprint(folder));
        Files.delete(folder.resolve("two.png"));
        assertEquals(one, FolderCapes.fingerprint(folder));
    }

    @Test
    void aGifFramesDelayIsTheReferencesRule() {
        assertEquals(50, FolderCapes.delay(-1));
        assertEquals(50, FolderCapes.delay(0));
        assertEquals(50, FolderCapes.delay(1));
        assertEquals(20, FolderCapes.delay(2));
        assertEquals(100, FolderCapes.delay(10));
    }

    @Test
    void theEntryOfAGifStacksItsFramesAndOfAPictureIsItsOwnSize() {
        var still = new FolderCapes.Cape("capefile_a_1", "a", Path.of("a.png"), false, 22, 17);
        var entry = FolderCapes.entry(still, 1, List.of());
        assertNull(entry.frames());
        assertEquals(22, entry.width());
        var moving = new FolderCapes.Cape("capefile_b_2", "b", Path.of("b.gif"), true, 64, 32);
        var stacked = FolderCapes.entry(moving, 3, List.of(50, 50, 80));
        assertEquals(96, stacked.height());
        assertEquals(3, stacked.frames().count());
        assertEquals(64, stacked.canvasWidth());
        assertEquals(32, stacked.canvasHeight());
        assertEquals(2, stacked.frames().at(120));
    }
}
