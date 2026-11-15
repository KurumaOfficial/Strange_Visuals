package dev.kuruma.render.text;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.jupiter.api.Test;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class FontMetricsTest {
    @Test
    void inter15UsesSoupStringBoundsCells() throws Exception {
        JsonObject root = read("/assets/kuruma/fonts/inter_15.json");
        assertEquals(7.5f, root.get("pixelSize").getAsFloat(), 1e-4f);
        assertEquals(7.5f, root.get("ascent").getAsFloat(), 1e-4f);
        assertEquals(9.5f, root.get("lineHeight").getAsFloat(), 1e-4f);

        JsonObject glyphs = root.getAsJsonObject("glyphs");
        float width = 0.0f;
        for (char character : "88 FPS".toCharArray()) {
            JsonArray glyph = glyphs.getAsJsonArray(Integer.toString(character));
            assertSoupCell(glyph);
            width += glyph.get(4).getAsFloat();
        }
        assertEquals(25.5f, width, 1e-4f);
    }

    @Test
    void interBold15UsesTheSameSoupCellContract() throws Exception {
        JsonObject glyphs = read("/assets/kuruma/fonts/inter_bold_15.json")
            .getAsJsonObject("glyphs");
        for (char character : "ModulesList 15".toCharArray()) {
            assertSoupCell(glyphs.getAsJsonArray(Integer.toString(character)));
        }
    }

    private static void assertSoupCell(JsonArray glyph) {
        assertNotNull(glyph);
        assertEquals(
            glyph.get(4).getAsFloat(),
            glyph.get(5).getAsFloat(),
            1e-4f,
            "Soup advances by the string-bounds cell width"
        );
        assertEquals(9.5f, glyph.get(6).getAsFloat(), 1e-4f);
        assertEquals(0.0f, glyph.get(7).getAsFloat(), 1e-4f);
        assertEquals(0.0f, glyph.get(8).getAsFloat(), 1e-4f);
    }

    private static JsonObject read(String path) throws Exception {
        try (InputStream input = FontMetricsTest.class.getResourceAsStream(path)) {
            assertNotNull(input, "Missing font metrics: " + path);
            return JsonParser.parseReader(
                new InputStreamReader(input, StandardCharsets.UTF_8)
            ).getAsJsonObject();
        }
    }
}
