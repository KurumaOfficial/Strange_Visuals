package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.ByteBuffer;
import java.util.Locale;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.stb.STBTTPackContext;
import org.lwjgl.stb.STBTTPackedchar;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryUtil;

/**
 * Every character of the {@link CharacterSet} of one face, rasterised at one pixel size and packed
 * into a single texture.
 *
 * <p>stb_truetype packs the glyphs with two-times horizontal oversampling, which keeps sub-pixel pen
 * positions sharp. The texture is white with the glyph coverage in alpha, so vanilla's textured GUI
 * pipeline tints it with the vertex colour, and it is sampled linearly so a scaled pose stays smooth.
 */
final class GlyphAtlas implements AutoCloseable {

    /** Per character: quad x0, y0, x1, y1 relative to pen and baseline in pixels, then u0, v0, u1, v1. */
    private static final int STRIDE = 8;
    private static final int PADDING = 1;
    private static final int OVERSAMPLE_X = 2;
    private static final int FIRST_SIDE = 128;
    private static final int MAX_SIDE = 4096;

    private final int pixelSize;
    private final float[] glyphs;
    private final DynamicTexture texture;
    private final TextureSetup setup;

    private GlyphAtlas(int pixelSize, float[] glyphs, DynamicTexture texture) {
        this.pixelSize = pixelSize;
        this.glyphs = glyphs;
        this.texture = texture;
        this.setup = TextureSetup.singleTexture(
            texture.getTextureView(), RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
    }

    /** Rasterises {@code face} at {@code pixelSize} pixels per em. Must run on the render thread. */
    static GlyphAtlas build(FontFace face, int pixelSize) {
        RenderSystem.assertOnRenderThread();
        for (int side = FIRST_SIDE; side <= MAX_SIDE; side *= 2) {
            GlyphAtlas atlas = tryBuild(face, pixelSize, side);
            if (atlas != null) {
                return atlas;
            }
        }
        throw new IllegalStateException(
            "Glyphs of " + face.family() + " at " + pixelSize + " px do not fit a " + MAX_SIDE + " px texture");
    }

    private static GlyphAtlas tryBuild(FontFace face, int pixelSize, int side) {
        ByteBuffer bitmap = MemoryUtil.memCalloc(side * side);
        try (STBTTPackContext context = STBTTPackContext.malloc()) {
            if (!STBTruetype.stbtt_PackBegin(context, bitmap, side, side, 0, PADDING, MemoryUtil.NULL)) {
                throw new IllegalStateException("stb_truetype could not start packing");
            }
            STBTruetype.stbtt_PackSetOversampling(context, OVERSAMPLE_X, 1);
            float[] glyphs = new float[CharacterSet.size() * STRIDE];
            boolean fits = true;
            for (int[] range : CharacterSet.ranges()) {
                int count = range[1] - range[0];
                try (STBTTPackedchar.Buffer chars = STBTTPackedchar.malloc(count)) {
                    // A negative size is the em size, matching how the advances are measured.
                    if (!STBTruetype.stbtt_PackFontRange(context, face.data(), 0, -pixelSize, range[0], chars)) {
                        fits = false;
                        break;
                    }
                    store(chars, range[0], side, glyphs);
                }
            }
            STBTruetype.stbtt_PackEnd(context);
            if (!fits) {
                return null;
            }
            NativeImage image = new NativeImage(NativeImage.Format.RGBA, side, side, false);
            for (int y = 0; y < side; y++) {
                for (int x = 0; x < side; x++) {
                    int coverage = bitmap.get(y * side + x) & 0xFF;
                    image.setPixel(x, y, coverage << 24 | 0x00FFFFFF);
                }
            }
            String label = "kuruma font " + face.family().name().toLowerCase(Locale.ROOT) + ' ' + pixelSize;
            return new GlyphAtlas(pixelSize, glyphs, new DynamicTexture(() -> label, image));
        } finally {
            MemoryUtil.memFree(bitmap);
        }
    }

    private static void store(STBTTPackedchar.Buffer chars, int first, int side, float[] glyphs) {
        float texel = 1.0f / side;
        for (int index = 0; index < chars.capacity(); index++) {
            STBTTPackedchar glyph = chars.get(index);
            int offset = CharacterSet.slot(first + index) * STRIDE;
            glyphs[offset] = glyph.xoff();
            glyphs[offset + 1] = glyph.yoff();
            glyphs[offset + 2] = glyph.xoff2();
            glyphs[offset + 3] = glyph.yoff2();
            glyphs[offset + 4] = glyph.x0() * texel;
            glyphs[offset + 5] = glyph.y0() * texel;
            glyphs[offset + 6] = glyph.x1() * texel;
            glyphs[offset + 7] = glyph.y1() * texel;
        }
    }

    int pixelSize() {
        return pixelSize;
    }

    TextureSetup texture() {
        return setup;
    }

    /** Offset of a character's glyph data in {@link #glyphs()}. */
    static int offset(int slot) {
        return slot * STRIDE;
    }

    /** The packed glyph table; see {@link #STRIDE} for its layout. */
    float[] glyphs() {
        return glyphs;
    }

    @Override
    public void close() {
        texture.close();
    }
}
