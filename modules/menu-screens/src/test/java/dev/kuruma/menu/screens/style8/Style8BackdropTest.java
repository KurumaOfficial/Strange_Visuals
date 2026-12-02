package dev.kuruma.menu.screens.style8;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.SelectOption;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Pattern;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/** The choices of style 8's menu background and the arithmetic behind its picture and status screens (ADR-0289). */
class Style8BackdropTest {

    @Test
    void theFifteenShadersThePictureAndThePanoramaAreOfferedWithStorableIds() {
        List<SelectOption> options = Style8Backdrop.options();
        assertEquals(17, options.size());
        Pattern storable = Pattern.compile("[a-z][a-z0-9_]*");
        assertEquals(17, new HashSet<>(options.stream().map(SelectOption::id).toList()).size(), "every id once");
        for (SelectOption option : options) {
            assertTrue(storable.matcher(option.id()).matches(), option.id());
            assertTrue(option.labelKey().startsWith("startscreen.style8.background."));
        }
        assertEquals(Style8Backdrop.DEFAULT, options.get(0).id());
        assertEquals("cosmos", Style8Backdrop.DEFAULT);
    }

    @Test
    void aShaderIsFoundByItsPositionAndAnythingElseGivesTheCosmos() {
        assertEquals(0, Style8Backdrop.shader("cosmos"));
        assertEquals(1, Style8Backdrop.shader("nebula"));
        assertEquals(14, Style8Backdrop.shader("bloom"));
        assertEquals(0, Style8Backdrop.shader("image"));
        assertEquals(0, Style8Backdrop.shader("nothing"));
    }

    @Test
    void aPictureOfAnyShapeCoversTheWindowAndKeepsItsMiddle() {
        assertArrayEquals(new float[] {0, 0, 1, 1}, Style8Backdrop.coverUv(1920, 1080, 960, 540), 1e-6F);
        float[] wide = Style8Backdrop.coverUv(2000, 1000, 1000, 1000);
        assertArrayEquals(new float[] {0.25F, 0, 0.75F, 1}, wide, 1e-6F);
        float[] tall = Style8Backdrop.coverUv(1000, 2000, 1000, 1000);
        assertArrayEquals(new float[] {0, 0.25F, 1, 0.75F}, tall, 1e-6F);
        assertArrayEquals(new float[] {0, 0, 1, 1}, Style8Backdrop.coverUv(0, 0, 10, 10), 1e-6F);
    }

    @Test
    void theFirstPictureByNameIsTheOneDrawnAndOtherFilesAreIgnored(@TempDir Path folder) throws IOException {
        assertNull(Style8Backdrop.firstPicture(folder.resolve("missing")));
        assertNull(Style8Backdrop.firstPicture(folder));
        Files.writeString(folder.resolve("notes.txt"), "x");
        Files.write(folder.resolve("b.JPG"), new byte[] {1});
        Files.write(folder.resolve("A.png"), new byte[] {1});
        Files.createDirectory(folder.resolve("0.png"));
        assertEquals("A.png", Style8Backdrop.firstPicture(folder).getFileName().toString());
        assertTrue(Style8Backdrop.isPicture("x.jpeg"));
        assertTrue(Style8Backdrop.isPicture("x.BMP"));
        assertFalse(Style8Backdrop.isPicture("x.webp"));
        assertFalse(Style8Backdrop.isPicture("png"));
    }

    @Test
    void theFolderIsLookedAtOnTheFirstDrawAndThenEveryFewSeconds() {
        assertTrue(Style8Backdrop.rescanDue(5_000L, Long.MIN_VALUE), "the first draw looks, whatever the clock reads");
        assertTrue(Style8Backdrop.rescanDue(0L, Long.MIN_VALUE));
        assertFalse(Style8Backdrop.rescanDue(10_000L, 8_500L));
        assertTrue(Style8Backdrop.rescanDue(11_500L, 8_500L));
    }
}
