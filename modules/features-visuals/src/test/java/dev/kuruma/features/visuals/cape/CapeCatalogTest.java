package dev.kuruma.features.visuals.cape;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;

/** The shipped picture capes: their files, sizes, frame layouts and names. */
final class CapeCatalogTest {

    private static JsonObject lang(String code) throws IOException {
        try (InputStream in = CapeCatalogTest.class.getResourceAsStream(
            "/assets/kuruma/lang/kuruma_features_visuals/" + code + ".json")) {
            assertNotNull(in, code);
            return JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        }
    }

    @Test
    void nineteenCapesWithPicturesOfTheSizesTheCatalogSays() throws IOException {
        List<CapeCatalog.Entry> entries = CapeCatalog.read();
        assertEquals(19, entries.size());
        JsonObject ru = lang("ru_ru");
        JsonObject en = lang("en_us");
        Set<String> ids = new HashSet<>();
        int animated = 0;
        for (var entry : entries) {
            assertTrue(ids.add(entry.id()), "unique " + entry.id());
            assertTrue(entry.id().matches("cape_[a-z0-9_]+"), entry.id());
            assertTrue(ru.has("cosmetics.cape." + entry.id()) && en.has("cosmetics.cape." + entry.id()), entry.id());
            try (InputStream png = CapeCatalog.class.getResourceAsStream(entry.resource())) {
                assertNotNull(png, entry.id());
                var image = ImageIO.read(png);
                assertEquals(entry.width(), image.getWidth(), entry.id());
                assertEquals(entry.height(), image.getHeight(), entry.id());
            }
            if (entry.frames() == null) {
                assertTrue(entry.fitsLayout(), entry.id() + " is laid out like the game's capes");
                assertEquals(entry.width(), entry.canvasWidth());
                assertEquals(entry.height(), entry.canvasHeight());
            } else {
                animated++;
                var frames = entry.frames();
                assertFalse(entry.fitsLayout());
                assertEquals(entry.height(), frames.height() * frames.count(), entry.id() + " frames fill the picture");
                assertEquals(entry.width(), frames.width(), entry.id());
                assertEquals(frames.height(), 17 * frames.scale(), entry.id() + " frame is the 22x17 cape enlarged");
                assertEquals(64 * frames.scale(), entry.canvasWidth());
                assertEquals(32 * frames.scale(), entry.canvasHeight());
            }
        }
        assertEquals(3, animated);
    }

    @Test
    void frameShownFollowsTheTicks() {
        var frames = new CapeCatalog.Frames(44, 34, 11, 3);
        assertEquals(0, frames.at(0));
        assertEquals(0, frames.at(149));
        assertEquals(1, frames.at(150));
        assertEquals(10, frames.at(1_649));
        assertEquals(0, frames.at(1_650));
        assertEquals(2, frames.scale());
        assertEquals(8, new CapeCatalog.Frames(176, 136, 14, 1).scale());
        assertEquals(1, new CapeCatalog.Frames(20, 17, 2, 1).scale());
    }

    @Test
    void aPictureNotLaidOutLikeTheGameIsPlacedInTheLayout() {
        var odd = new CapeCatalog.Entry("cape_odd", 46, 22, null);
        assertFalse(odd.fitsLayout());
        assertEquals(128, odd.canvasWidth());
        assertEquals(64, odd.canvasHeight());
        assertTrue(new CapeCatalog.Entry("cape_hd", 2048, 1024, null).fitsLayout());
        assertThrows(IllegalArgumentException.class, () -> new CapeCatalog.Frames(44, 34, 0, 3));
        assertNull(new CapeCatalog.Entry("cape_hd", 2048, 1024, null).frames());
    }

    @Test
    void framesWithTheirOwnDelaysFollowThem() {
        var frames = new CapeCatalog.Frames(64, 32, 3, 1, java.util.List.of(100, 300, 50));
        assertEquals(0, frames.at(0));
        assertEquals(0, frames.at(99));
        assertEquals(1, frames.at(100));
        assertEquals(1, frames.at(399));
        assertEquals(2, frames.at(400));
        assertEquals(0, frames.at(450));
        assertEquals(1, frames.at(450 + 100));
        assertThrows(IllegalArgumentException.class, () -> new CapeCatalog.Frames(64, 32, 3, 1, java.util.List.of(100, 300)));
        assertThrows(IllegalArgumentException.class, () -> new CapeCatalog.Frames(64, 32, 2, 1, java.util.List.of(100, 0)));
    }

    @Test
    void framesThatAreWholeLayoutsFillTheCanvasOneToOne() {
        var whole = new CapeCatalog.Entry("a", 64, 64, new CapeCatalog.Frames(64, 32, 2, 1, java.util.List.of(50, 50)));
        assertTrue(whole.frames().wholeLayout());
        assertEquals(64, whole.canvasWidth());
        assertEquals(32, whole.canvasHeight());
        var big = new CapeCatalog.Entry("b", 512, 768, new CapeCatalog.Frames(512, 256, 3, 2));
        assertEquals(512, big.canvasWidth());
        assertEquals(256, big.canvasHeight());
        var area = new CapeCatalog.Entry("c", 22, 34, new CapeCatalog.Frames(22, 17, 2, 2));
        assertFalse(area.frames().wholeLayout());
        assertEquals(64, area.canvasWidth());
        assertEquals(32, area.canvasHeight());
    }
}
