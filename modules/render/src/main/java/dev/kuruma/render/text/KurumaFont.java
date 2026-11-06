package dev.kuruma.render.text;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Matrix3x2fc;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/**
 * Immutable font atlas and batched text mesh builder.
 *
 * <p>Glyphs are rasterized once with AWT into a single alpha atlas and uploaded as one GPU texture.
 * Drawing a string emits one quad per glyph into the caller's vertex consumer, so a string costs a
 * single GUI render state instead of one draw call per glyph.</p>
 *
 * <p>Client-thread confined. Instances are cached by {@link KurumaFonts} and never mutated after
 * construction.</p>
 */
public final class KurumaFont {
    private static final int ATLAS_SIZE = 512;
    private static final int PADDING = 1;
    private static final FontRenderContext RENDER_CONTEXT = new FontRenderContext(null, true, true);
    private static final int FALLBACK_CHAR = '?';

    private final String label;
    private final float pixelSize;
    private final float ascent;
    private final float lineHeight;
    private final GpuTexture texture;
    private final GpuTextureView textureView;
    private final GpuSampler sampler;
    private final Glyph[] ascii = new Glyph[128];
    private final Glyph[] cyrillic = new Glyph[256];
    private final Glyph fallback;
    private final Glyph space;

    /**
     * Builds the atlas for one family and GUI size.
     *
     * @param family    font family
     * @param guiSize   Soup-compatible size where the actual pixel size is {@code guiSize / 2}
     */
    KurumaFont(KurumaFontFamily family, int guiSize) {
        Objects.requireNonNull(family, "family");
        if (guiSize < 4 || guiSize > 64) {
            throw new IllegalArgumentException("guiSize must be in [4, 64]");
        }
        this.label = family.assetName() + "_" + guiSize;
        this.pixelSize = guiSize / 2.0f;

        Font awtFont = loadFont(family);
        BufferedImage atlas = new BufferedImage(ATLAS_SIZE, ATLAS_SIZE, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = atlas.createGraphics();
        try {
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON
            );
            graphics.setFont(awtFont);
            graphics.setColor(Color.WHITE);

            FontMetrics metrics = graphics.getFontMetrics();
            this.ascent = metrics.getAscent();
            this.lineHeight = Math.max(1.0f, metrics.getHeight());
            this.space = measure(awtFont, ' ');

            AtlasWriter writer = new AtlasWriter(atlas, graphics);
            for (int code = 32; code < 128; code++) {
                ascii[code] = writer.write((char) code);
            }
            for (int code = 0x0400; code <= 0x04FF; code++) {
                cyrillic[code - 0x0400] = writer.write((char) code);
            }
            this.fallback = ascii[FALLBACK_CHAR] != null ? ascii[FALLBACK_CHAR] : space;
        } finally {
            graphics.dispose();
        }

        NativeImage nativeImage = toNativeImage(atlas);
        try {
            GpuDevice device = RenderSystem.getDevice();
            if (device == null) {
                throw new IllegalStateException("Cannot create Kuruma font texture: GPU device is unavailable");
            }
            this.texture = device.createTexture(
                "kuruma-font-" + label,
                GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST,
                TextureFormat.RGBA8,
                ATLAS_SIZE,
                ATLAS_SIZE,
                1,
                1
            );
            device.createCommandEncoder().writeToTexture(texture, nativeImage);
            this.textureView = device.createTextureView(texture);
            this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR);
        } finally {
            nativeImage.close();
        }
    }

    private Font loadFont(KurumaFontFamily family) {
        String path = "/assets/kuruma/fonts/" + family.assetName() + ".otf";
        try (InputStream input = KurumaFont.class.getResourceAsStream(path)) {
            if (input == null) {
                throw new IllegalStateException("Missing Kuruma font resource: " + path);
            }
            return Font.createFont(Font.TRUETYPE_FONT, input).deriveFont(Font.PLAIN, pixelSize);
        } catch (IOException | FontFormatException exception) {
            throw new IllegalStateException("Cannot load Kuruma font resource: " + path, exception);
        }
    }

    private Glyph measure(Font font, char character) {
        GlyphVector vector = font.createGlyphVector(RENDER_CONTEXT, String.valueOf(character));
        Rectangle2D bounds = vector.getVisualBounds();
        float advance = (float) vector.getGlyphPosition(1).getX();
        return new Glyph(
            0.0f,
            0.0f,
            0.0f,
            0.0f,
            advance,
            (float) Math.ceil(bounds.getWidth()),
            (float) Math.ceil(bounds.getHeight()),
            (float) bounds.getX(),
            (float) (ascent + bounds.getY())
        );
    }

    private NativeImage toNativeImage(BufferedImage image) {
        NativeImage nativeImage = new NativeImage(NativeImage.Format.RGBA, ATLAS_SIZE, ATLAS_SIZE, false);
        for (int y = 0; y < ATLAS_SIZE; y++) {
            for (int x = 0; x < ATLAS_SIZE; x++) {
                nativeImage.setPixel(x, y, image.getRGB(x, y));
            }
        }
        return nativeImage;
    }

    /**
     * Returns the GUI-space advance width of a string.
     *
     * @param text text to measure
     * @return width in GUI pixels
     */
    public float width(String text) {
        Objects.requireNonNull(text, "text");
        float penX = 0.0f;
        float maxX = 0.0f;
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (character == '\n') {
                maxX = Math.max(maxX, penX);
                penX = 0.0f;
                continue;
            }
            Glyph glyph = glyph(character);
            penX += glyph.advance;
        }
        return Math.max(maxX, penX);
    }

    /**
     * Returns the GUI-space height of a string.
     *
     * @param text text to measure
     * @return height in GUI pixels
     */
    public float height(String text) {
        Objects.requireNonNull(text, "text");
        int lines = 1;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '\n') {
                lines++;
            }
        }
        return lineHeight * lines;
    }

    /**
     * Returns the line height in GUI pixels.
     *
     * @return line height
     */
    public float lineHeight() {
        return lineHeight;
    }

    /**
     * Returns the ascent in GUI pixels.
     *
     * @return ascent
     */
    public float ascent() {
        return ascent;
    }

    /**
     * Emits all glyph quads for one string.
     *
     * @param consumer target vertex consumer
     * @param pose     GUI pose
     * @param x        left edge in GUI coordinates
     * @param y        top edge in GUI coordinates
     * @param color    ARGB color
     * @param text     text to draw
     */
    public void buildVertices(
        VertexConsumer consumer,
        Matrix3x2fc pose,
        float x,
        float y,
        int color,
        String text
    ) {
        float penX = x;
        float penY = y;
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (character == '\n') {
                penX = x;
                penY += lineHeight;
                continue;
            }
            Glyph glyph = glyph(character);
            if (glyph.width > 0.0f && glyph.height > 0.0f) {
                float x0 = penX + glyph.offsetX;
                float y0 = penY + glyph.offsetY;
                float x1 = x0 + glyph.width;
                float y1 = y0 + glyph.height;
                vertex(consumer, pose, x0, y0, glyph.u0, glyph.v0, color);
                vertex(consumer, pose, x0, y1, glyph.u0, glyph.v1, color);
                vertex(consumer, pose, x1, y1, glyph.u1, glyph.v1, color);
                vertex(consumer, pose, x1, y0, glyph.u1, glyph.v0, color);
            }
            penX += glyph.advance;
        }
    }

    private void vertex(
        VertexConsumer consumer,
        Matrix3x2fc pose,
        float x,
        float y,
        float u,
        float v,
        int color
    ) {
        consumer.addVertexWith2DPose(pose, x, y).setColor(color).setUv(u, v);
    }

    private Glyph glyph(char character) {
        if (character < 128) {
            Glyph glyph = ascii[character];
            return glyph != null ? glyph : fallback;
        }
        if (character >= 0x0400 && character <= 0x04FF) {
            Glyph glyph = cyrillic[character - 0x0400];
            return glyph != null ? glyph : fallback;
        }
        return fallback;
    }

    /**
     * Returns the GPU texture view for the atlas.
     *
     * @return texture view
     */
    public GpuTextureView textureView() {
        return textureView;
    }

    /**
     * Returns the sampler for the atlas.
     *
     * @return sampler
     */
    public GpuSampler sampler() {
        return sampler;
    }

    /**
     * Returns the diagnostic label.
     *
     * @return label
     */
    public String label() {
        return label;
    }

    private record Glyph(
        float u0,
        float v0,
        float u1,
        float v1,
        float advance,
        float width,
        float height,
        float offsetX,
        float offsetY
    ) {
    }

    private final class AtlasWriter {
        private final BufferedImage image;
        private final Graphics2D graphics;
        private int cursorX = PADDING;
        private int cursorY = PADDING;
        private int rowHeight;

        private AtlasWriter(BufferedImage image, Graphics2D graphics) {
            this.image = image;
            this.graphics = graphics;
        }

        private Glyph write(char character) {
            GlyphVector vector = graphics.getFont().createGlyphVector(RENDER_CONTEXT, String.valueOf(character));
            Rectangle2D bounds = vector.getVisualBounds();
            float advance = (float) vector.getGlyphPosition(1).getX();
            int glyphWidth = (int) Math.ceil(bounds.getWidth());
            int glyphHeight = (int) Math.ceil(bounds.getHeight());
            if (glyphWidth <= 0 || glyphHeight <= 0) {
                return new Glyph(0.0f, 0.0f, 0.0f, 0.0f, advance, 0.0f, 0.0f, 0.0f, 0.0f);
            }

            int cellWidth = glyphWidth + PADDING * 2;
            int cellHeight = glyphHeight + PADDING * 2;
            if (cellWidth > ATLAS_SIZE - PADDING * 2 || cellHeight > ATLAS_SIZE - PADDING * 2) {
                throw new IllegalStateException(
                    "Glyph does not fit in the Kuruma font atlas: " + character + " (" + cellWidth + "x" + cellHeight + ")"
                );
            }
            if (cursorX + cellWidth > ATLAS_SIZE - PADDING) {
                cursorX = PADDING;
                cursorY += rowHeight + PADDING;
                rowHeight = 0;
            }
            if (cursorY + cellHeight > ATLAS_SIZE - PADDING) {
                throw new IllegalStateException(
                    "Kuruma font atlas overflow while writing '" + character + "' for " + label
                );
            }

            graphics.drawGlyphVector(
                vector,
                cursorX + PADDING - (float) bounds.getX(),
                cursorY + PADDING - (float) bounds.getY()
            );

            float u0 = cursorX / (float) ATLAS_SIZE;
            float v0 = cursorY / (float) ATLAS_SIZE;
            float u1 = (cursorX + glyphWidth) / (float) ATLAS_SIZE;
            float v1 = (cursorY + glyphHeight) / (float) ATLAS_SIZE;
            Glyph glyph = new Glyph(
                u0,
                v0,
                u1,
                v1,
                advance,
                glyphWidth,
                glyphHeight,
                (float) bounds.getX(),
                (float) (ascent + bounds.getY())
            );

            cursorX += cellWidth + PADDING;
            rowHeight = Math.max(rowHeight, cellHeight);
            return glyph;
        }
    }
}
