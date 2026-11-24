package dev.kuruma.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * The distance-field atlas of the style 4 style's typeface (built by
 * {@code tools/fonts/style4_sdf_atlas.py}): per character its advance and, if it has ink, its box
 * in em (left, bottom, right, top) and where it lies on one of two pages. Page 0 is the reference's
 * own atlas (ASCII), its texture coordinates computed from its bounds as the reference computes
 * them; page 1 holds the rest, each cell's edge texels on the box's edges.
 */
final class SdfFont {

    static final SdfFont UNBOUNDED_MEDIUM = load("/assets/kuruma/fonts/unbounded_medium_sdf");

    private static final int STRIDE = 10;

    /** Per character: advance, left, bottom, right, top, u0, v0, u1, v1, page; NaN left for no ink. */
    private final float[] glyphs;
    private final int[] codePoints;
    final float ascender;
    final float distanceRange;
    private final GuiTexture[] pages;

    private SdfFont(float[] glyphs, int[] codePoints, float ascender, float distanceRange, GuiTexture[] pages) {
        this.glyphs = glyphs;
        this.codePoints = codePoints;
        this.ascender = ascender;
        this.distanceRange = distanceRange;
        this.pages = pages;
    }

    private static SdfFont load(String base) {
        JsonObject root;
        try (InputStream in = SdfFont.class.getResourceAsStream(base + ".json")) {
            if (in == null) {
                throw new IllegalStateException("Font atlas " + base + ".json is missing");
            }
            root = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        float width = root.get("width").getAsFloat();
        float height = root.get("height").getAsFloat();
        JsonObject table = root.getAsJsonObject("glyphs");
        JsonObject reference = root.getAsJsonObject("reference");
        float referenceWidth = reference.get("width").getAsFloat();
        float referenceHeight = reference.get("height").getAsFloat();
        int[] codePoints = new int[table.size()];
        float[] glyphs = new float[table.size() * STRIDE];
        int index = 0;
        for (Map.Entry<String, JsonElement> entry : table.entrySet()) {
            JsonObject glyph = entry.getValue().getAsJsonObject();
            codePoints[index] = Integer.parseInt(entry.getKey());
            int at = index * STRIDE;
            glyphs[at] = glyph.get("advance").getAsFloat();
            if (glyph.has("plane")) {
                JsonArray plane = glyph.getAsJsonArray("plane");
                for (int i = 0; i < 4; i++) {
                    glyphs[at + 1 + i] = plane.get(i).getAsFloat();
                }
                int page = glyph.get("page").getAsInt();
                glyphs[at + 9] = page;
                if (page == 0) {
                    // As the reference: u from the left and right bounds, v as one less the top and
                    // bottom bounds (its atlas counts up from the bottom), each over the atlas's size.
                    JsonArray bounds = glyph.getAsJsonArray("bounds");
                    glyphs[at + 5] = bounds.get(0).getAsFloat() / referenceWidth;
                    glyphs[at + 6] = 1.0f - bounds.get(3).getAsFloat() / referenceHeight;
                    glyphs[at + 7] = bounds.get(2).getAsFloat() / referenceWidth;
                    glyphs[at + 8] = 1.0f - bounds.get(1).getAsFloat() / referenceHeight;
                } else {
                    JsonArray size = glyph.getAsJsonArray("size");
                    JsonArray atlas = glyph.getAsJsonArray("atlas");
                    float x = atlas.get(0).getAsFloat() + 0.5f;
                    float y = atlas.get(1).getAsFloat() + 0.5f;
                    glyphs[at + 5] = x / width;
                    glyphs[at + 6] = y / height;
                    glyphs[at + 7] = (x + size.get(0).getAsFloat()) / width;
                    glyphs[at + 8] = (y + size.get(1).getAsFloat()) / height;
                }
            } else {
                glyphs[at + 1] = Float.NaN;
            }
            index++;
        }
        // The table is written in code point order; kept sorted for the binary search.
        GuiTexture[] pages = {
            GuiTexture.classpath("/assets/kuruma/fonts/unbounded_medium_msdf_ascii.png"),
            GuiTexture.classpath(base + ".png"),
        };
        return new SdfFont(glyphs, codePoints, root.get("ascender").getAsFloat(),
            root.get("distanceRange").getAsFloat(), pages);
    }

    /** The offset of a character's entry, or -1 when the atlas lacks it (the reference skips those). */
    int find(int codePoint) {
        int index = java.util.Arrays.binarySearch(codePoints, codePoint);
        return index < 0 ? -1 : index * STRIDE;
    }

    float advance(int at) {
        return glyphs[at];
    }

    boolean inked(int at) {
        return !Float.isNaN(glyphs[at + 1]);
    }

    /** The texture of a character's page. */
    GuiTexture page(int at) {
        return pages[(int) glyphs[at + 9]];
    }

    int pageIndex(int at) {
        return (int) glyphs[at + 9];
    }

    /** {@code 0} left, {@code 1} bottom, {@code 2} right, {@code 3} top, then u0, v0, u1, v1. */
    float value(int at, int field) {
        return glyphs[at + 1 + field];
    }
}
