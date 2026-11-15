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
 * <p>Metrics are kept per em, so they scale to any size with one multiplication. They follow the
 * text model of SOUP, whose layout the styles reproduce: SOUP rasterises a face at twice the size it
 * shows and rounds every advance and the ascent to whole pixels at that resolution. {@link
 * #advance} and {@link #ascent} apply the same rounding, so strings measure exactly as wide as in
 * SOUP whatever the GUI scale - only the glyph images are rasterised at the real screen resolution.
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

    private FontFace(FontFamily family, ByteBuffer data, STBTTFontinfo info) {
        this.family = family;
        this.data = data;
        float unitsToEm = STBTruetype.stbtt_ScaleForMappingEmToPixels(info, 1.0f);
        try (MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer ascent = stack.mallocInt(1);
            IntBuffer descent = stack.mallocInt(1);
            IntBuffer lineGap = stack.mallocInt(1);
            STBTruetype.stbtt_GetFontVMetrics(info, ascent, descent, lineGap);
            this.ascentEm = ascent.get(0) * unitsToEm;
            this.lineHeightEm = (ascent.get(0) - descent.get(0) + lineGap.get(0)) * unitsToEm;
            this.advanceEm = new float[CharacterSet.size()];
            IntBuffer advance = stack.mallocInt(1);
            IntBuffer bearing = stack.mallocInt(1);
            for (int[] range : CharacterSet.ranges()) {
                for (int codePoint = range[0]; codePoint < range[1]; codePoint++) {
                    STBTruetype.stbtt_GetCodepointHMetrics(info, codePoint, advance, bearing);
                    advanceEm[CharacterSet.slot(codePoint)] = advance.get(0) * unitsToEm;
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

    /** The raw font, as stb_truetype's packer needs it. */
    ByteBuffer data() {
        return data;
    }

    /** Horizontal advance of a character at {@code size}, in GUI units, rounded the way SOUP does. */
    float advance(int slot, float size) {
        return Math.round(advanceEm[slot] * size * 2.0f) * 0.5f;
    }

    /** Distance from the top of the line to the baseline at {@code size}, in GUI units. */
    float ascent(float size) {
        return Math.round(ascentEm * size * 2.0f) * 0.5f;
    }

    /** Height of one line at {@code size}, in GUI units. */
    float lineHeight(float size) {
        return (float) Math.ceil(lineHeightEm * size * 2.0f) * 0.5f;
    }
}
