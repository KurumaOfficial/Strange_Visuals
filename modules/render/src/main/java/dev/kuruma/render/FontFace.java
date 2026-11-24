package dev.kuruma.render;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

/**
 * A loaded TrueType file and the metrics every size of it shares.
 *
 * <p>Metrics are kept per em, so they scale to any size with one multiplication. A style 1 face
 * follows style 1's text model: style 1 rasterises a face at twice the size it shows and rounds every
 * advance and the ascent to whole pixels at that resolution, so {@link #advance} and {@link #ascent}
 * apply the same rounding and strings measure exactly as wide as in style 1 whatever the GUI scale. A
 * Style 2 face follows style 2's HarfBuzz shaping instead: exact advances and the font's pair
 * kerning ({@link #kerning}). Either way only the glyph images are rasterised at the real screen
 * resolution.
 *
 * <p>The font data lives in native memory for the whole session: the glyph packer reads it each
 * time an atlas for a new size is built.
 */
final class FontFace {

    private final FontFamily family;
    private final ByteBuffer data;
    private final float ascentEm;
    private final float lineHeightEm;
    private final float[] advanceEm;
    /** Whether the font file has each character of the set (missing ones draw as its blank box). */
    private final boolean[] present;
    private final boolean rounded;
    /** Kerning pairs as {@code first << 16 | second}, sorted; empty for style 1 faces. */
    private final int[] kerningPairs;
    /** Kerning of each pair, per em. */
    private final float[] kerningEm;

    private FontFace(FontFamily family, ByteBuffer data, STBTTFontinfo info) {
        this.family = family;
        this.data = data;
        this.rounded = family.style1Metrics();
        float unitsToEm = STBTruetype.stbtt_ScaleForMappingEmToPixels(info, 1.0f);
        if (rounded) {
            this.kerningPairs = new int[0];
            this.kerningEm = new float[0];
        } else {
            KerningTable table = KerningTable.load(family.kerningResource(), unitsToEm);
            this.kerningPairs = table.pairs();
            this.kerningEm = table.values();
        }
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer ascent = stack.mallocInt(1);
            IntBuffer descent = stack.mallocInt(1);
            IntBuffer lineGap = stack.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(info, ascent, descent, lineGap);
            this.ascentEm = ascent.get(0) * unitsToEm;
            this.lineHeightEm = (ascent.get(0) - descent.get(0) + lineGap.get(0)) * unitsToEm;
            this.advanceEm = new float[CharacterSet.size()];
            this.present = new boolean[CharacterSet.size()];
            IntBuffer advance = stack.mallocInt(1);
            IntBuffer bearing = stack.mallocInt(1);
            for (int[] range : CharacterSet.ranges()) {
                for (int codePoint = range[0]; codePoint < range[1]; codePoint++) {
                    STBTruetype.stbtt_GetCodepointHMetrics(info, codePoint, advance, bearing);
                    advanceEm[CharacterSet.slot(codePoint)] = advance.get(0) * unitsToEm;
                    present[CharacterSet.slot(codePoint)] = STBTruetype.stbtt_FindGlyphIndex(info, codePoint) != 0;
                }
            }
        }
    }

    /** Reads the family's TrueType file from the class path. */
    static FontFace load(FontFamily family) {
        byte[] bytes;
        try (InputStream in = FontFace.class.getResourceAsStream(family.resource())) {
            if (in == null) {
                throw new IllegalStateException("Font file " + family.resource() + " is missing");
            }
            bytes = in.readAllBytes();
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read font " + family.resource(), e);
        }
        ByteBuffer data = MemoryUtil.memAlloc(bytes.length).put(bytes).flip();
        STBTTFontinfo info = STBTTFontinfo.malloc();
        if (!STBTruetype.stbtt_InitFont(info, data)) {
            info.free();
            MemoryUtil.memFree(data);
            throw new IllegalStateException("Font file " + family.resource() + " is not a TrueType font");
        }
        try {
            return new FontFace(family, data, info);
        } finally {
            info.free();
        }
    }

    FontFamily family() {
        return family;
    }

    /** Whether the face draws {@code codePoint} itself: in the character set and in the font file. */
    boolean covers(int codePoint) {
        int slot = CharacterSet.slot(codePoint);
        // Characters outside the set take the fallback's slot.
        if (codePoint != CharacterSet.FALLBACK && slot == CharacterSet.slot(CharacterSet.FALLBACK)) {
            return false;
        }
        return present[slot];
    }

    /** The raw font, as stb_truetype's packer needs it. */
    ByteBuffer data() {
        return data;
    }

    /**
     * Horizontal advance of a character at {@code size}, in GUI units: rounded the way style 1 does for
     * a style 1 face, exact for a style 2 face.
     */
    float advance(int slot, float size) {
        return rounded ? Math.round(advanceEm[slot] * size * 2.0f) * 0.5f : advanceEm[slot] * size;
    }

    /**
     * The pair kerning between two characters at {@code size}, in GUI units, to add to the pen
     * after {@code previous}: zero for a style 1 face. The pairs ship next to the font, taken from
     * HarfBuzz by {@code tools/fonts/make_kerning.py}.
     */
    float kerning(int previous, int codePoint, float size) {
        if (kerningPairs.length == 0 || previous < 0 || previous > 0xFFFF || codePoint > 0xFFFF) {
            return 0.0f;
        }
        int index = java.util.Arrays.binarySearch(kerningPairs, previous << 16 | codePoint);
        return index < 0 ? 0.0f : kerningEm[index] * size;
    }

    /** Distance from the top of the line to the baseline at {@code size}, in GUI units. */
    float ascent(float size) {
        return rounded ? Math.round(ascentEm * size * 2.0f) * 0.5f : ascentEm * size;
    }

    /** Height of one line at {@code size}, in GUI units. */
    float lineHeight(float size) {
        return (float) Math.ceil(lineHeightEm * size * 2.0f) * 0.5f;
    }
}
