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
import java.util.Arrays;

/**
 * One of the style 7 style's MTSDF atlases (msdf-atlas-gen, origin at the bottom), read as style 7'
 * {@code MsdfFont} and {@code MsdfGlyph} read them: per character its advance, the top and size of
 * its box in em and its place in the atlas - u from the left and right bounds over the width, v as
 * one less the top and bottom bounds over the height. As style 7, a glyph's box starts at the pen
 * (its left bound is not used) and its top lies its top bound above the baseline, the baseline
 * {@code lineHeight + descender} em below the given top. Its atlases carry no kerning.
 */
public final class Style7Font {

    public static final Style7Font REGULAR = load("google_sans_regular");
    public static final Style7Font MEDIUM = load("google_sans_medium");
    public static final Style7Font SEMI = load("google_sans_semi");
    /** Style 7's first icon font ({@code ICON}). */
    public static final Style7Font ICON = load("icon");
    /** Style 7's second icon font ({@code ICON2}). */
    public static final Style7Font ICON2 = load("icon2");

    /** Style 7's default edge smoothing of text. */
    static final float SMOOTHNESS = 0.7f;

    private static final int STRIDE = 8;

    /** Sorted code points and per character: advance, top, width, height, u0, v0, u1, v1 (NaN top: no ink). */
    private final int[] codePoints;
    private final float[] glyphs;
    final float baseline;
    private final GuiTexture texture;

    private Style7Font(int[] codePoints, float[] glyphs, float baseline, GuiTexture texture) {
        this.codePoints = codePoints;
        this.glyphs = glyphs;
        this.baseline = baseline;
        this.texture = texture;
    }

    private static Style7Font load(String name) {
        String base = "/assets/kuruma/fonts/style7/" + name;
        JsonObject root;
        try (InputStream in = Style7Font.class.getResourceAsStream(base + ".json")) {
            if (in == null) {
                throw new IllegalStateException("Font atlas " + base + ".json is missing");
            }
            root = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        JsonObject atlas = root.getAsJsonObject("atlas");
        float width = atlas.get("width").getAsFloat();
        float height = atlas.get("height").getAsFloat();
        JsonObject metrics = root.getAsJsonObject("metrics");
        float baseline = metrics.get("lineHeight").getAsFloat() + metrics.get("descender").getAsFloat();
        JsonArray list = root.getAsJsonArray("glyphs");
        long[] keyed = new long[list.size()];
        for (int i = 0; i < list.size(); i++) {
            keyed[i] = (long) list.get(i).getAsJsonObject().get("unicode").getAsInt() << 32 | i;
        }
        Arrays.sort(keyed);
        int[] codePoints = new int[list.size()];
        float[] glyphs = new float[list.size() * STRIDE];
        for (int index = 0; index < keyed.length; index++) {
            JsonObject glyph = list.get((int) keyed[index]).getAsJsonObject();
            codePoints[index] = (int) (keyed[index] >>> 32);
            int at = index * STRIDE;
            glyphs[at] = glyph.get("advance").getAsFloat();
            JsonElement plane = glyph.get("planeBounds");
            JsonElement bounds = glyph.get("atlasBounds");
            if (plane != null && bounds != null) {
                JsonObject p = plane.getAsJsonObject();
                JsonObject b = bounds.getAsJsonObject();
                glyphs[at + 1] = p.get("top").getAsFloat();
                glyphs[at + 2] = p.get("right").getAsFloat() - p.get("left").getAsFloat();
                glyphs[at + 3] = p.get("top").getAsFloat() - p.get("bottom").getAsFloat();
                glyphs[at + 4] = b.get("left").getAsFloat() / width;
                glyphs[at + 5] = 1.0f - b.get("top").getAsFloat() / height;
                glyphs[at + 6] = b.get("right").getAsFloat() / width;
                glyphs[at + 7] = 1.0f - b.get("bottom").getAsFloat() / height;
            } else {
                glyphs[at + 1] = Float.NaN;
            }
        }
        return new Style7Font(codePoints, glyphs, baseline, GuiTexture.classpath(base + ".png"));
    }

    /** The offset of a character's entry, or -1 when the atlas lacks it (style 7 skips those). */
    int find(int codePoint) {
        int index = Arrays.binarySearch(codePoints, codePoint);
        return index < 0 ? -1 : index * STRIDE;
    }

    float advance(int at) {
        return glyphs[at];
    }

    boolean inked(int at) {
        return !Float.isNaN(glyphs[at + 1]);
    }

    /** {@code 0} top, {@code 1} width, {@code 2} height, then u0, v0, u1, v1. */
    float value(int at, int field) {
        return glyphs[at + 1 + field];
    }

    GuiTexture texture() {
        return texture;
    }

    /**
     * Style 7's {@code getWidth}: each known character's advance times the size, summed (its
     * thickness, 0 here, would widen each).
     */
    public float width(CharSequence text, float size) {
        float width = 0;
        for (int index = 0, length = text.length(); index < length; index++) {
            int at = find(text.charAt(index));
            if (at >= 0) {
                width += advance(at) * size;
            }
        }
        return width;
    }

    /** How far below a line's top its baseline lies, in em: {@code lineHeight + descender}. */
    public float baseline() {
        return baseline;
    }

    /** Whether the atlas has every character of {@code text} (style 7 skips the others). */
    public boolean covers(CharSequence text) {
        for (int index = 0, length = text.length(); index < length; index++) {
            char c = text.charAt(index);
            if (c != ' ' && find(c) < 0) {
                return false;
            }
        }
        return true;
    }

    /** Style 7's {@code getHeight}: the size itself. */
    public float height(float size) {
        return size;
    }
}
