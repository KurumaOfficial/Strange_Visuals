package dev.kuruma.render.text;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.render.GuiVertex;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2fc;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.Objects;

/**
 * Immutable pre-baked font atlas and batched text mesh builder.
 *
 * <p>Atlases are generated offline by {@code tools/FontAtlasGenerator.java}; the runtime only
 * decodes the bundled PNG and JSON metrics. No AWT classes are loaded at runtime. Drawing a string
 * emits one quad per glyph into the caller's vertex consumer, so a string costs a single GUI render
 * state instead of one draw call per glyph.</p>
 *
 * <p>Client-thread confined. Instances are cached by {@link KurumaFonts} and never mutated after
 * construction.</p>
 */
public final class KurumaFont {
    private static final int FALLBACK_CHAR = '?';
    /** Soup's font renderer offsets every glyph by -3 GUI pixels before scaling. */
    private static final float SOUP_BASELINE_OFFSET = -3.0f;

    private final String label;
    private final float pixelSize;
    private final float ascent;
    private final float lineHeight;
    private final int atlasWidth;
    private final int atlasHeight;
    private final GpuTexture texture;
    private final GpuTextureView textureView;
    private final GpuSampler sampler;
    private final TextureSetup textureSetup;
    private final Glyph[] ascii = new Glyph[128];
    private final Glyph[] cyrillic = new Glyph[256];
    private final Glyph fallback;

    /**
     * Loads one pre-baked family/size pair and uploads its atlas.
     *
     * @param family  font family
     * @param guiSize Soup-compatible size where the actual pixel size is {@code guiSize / 2}
     */
    KurumaFont(KurumaFontFamily family, int guiSize) {
        Objects.requireNonNull(family, "family");
        if (guiSize < 4 || guiSize > 64) {
            throw new IllegalArgumentException("guiSize must be in [4, 64]");
        }
        this.label = family.assetName() + "_" + guiSize;
        String basePath = "/assets/kuruma/fonts/" + label;

        JsonObject root = readJson(basePath + ".json");
        this.pixelSize = root.get("pixelSize").getAsFloat();
        this.ascent = root.get("ascent").getAsFloat();
        this.lineHeight = Math.max(1.0f, root.get("lineHeight").getAsFloat());
        this.atlasWidth = root.get("atlasWidth").getAsInt();
        this.atlasHeight = root.get("atlasHeight").getAsInt();

        JsonObject glyphs = root.getAsJsonObject("glyphs");
        for (Map.Entry<String, JsonElement> entry : glyphs.entrySet()) {
            int code = Integer.parseInt(entry.getKey());
            Glyph glyph = readGlyph(entry.getValue().getAsJsonArray());
            if (code < 128) {
                ascii[code] = glyph;
            } else if (code >= 0x0400 && code <= 0x04FF) {
                cyrillic[code - 0x0400] = glyph;
            }
        }
        this.fallback = ascii[FALLBACK_CHAR];
        if (fallback == null) {
            throw new IllegalStateException("Kuruma font atlas is missing the fallback glyph: " + label);
        }

        NativeImage image = readImage(basePath + ".png");
        try {
            if (image.getWidth() != atlasWidth || image.getHeight() != atlasHeight) {
                throw new IllegalStateException(
                    "Kuruma font atlas dimensions do not match metrics: " + label
                );
            }
            GpuDevice device = RenderSystem.getDevice();
            if (device == null) {
                throw new IllegalStateException("Cannot create Kuruma font texture: GPU device is unavailable");
            }
            this.texture = device.createTexture(
                "kuruma-font-" + label,
                GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST,
                TextureFormat.RGBA8,
                atlasWidth,
                atlasHeight,
                1,
                1
            );
            device.createCommandEncoder().writeToTexture(texture, image);
            this.textureView = device.createTextureView(texture);
            this.sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
            this.textureSetup = TextureSetup.singleTexture(textureView, sampler);
        } finally {
            image.close();
        }
    }

    private JsonObject readJson(String path) {
        try (InputStream input = KurumaFont.class.getResourceAsStream(path)) {
            if (input == null) {
                throw new IllegalStateException("Missing Kuruma font metrics: " + path);
            }
            return JsonParser.parseReader(new InputStreamReader(input, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read Kuruma font metrics: " + path, exception);
        }
    }

    private NativeImage readImage(String path) {
        try (InputStream input = KurumaFont.class.getResourceAsStream(path)) {
            if (input == null) {
                throw new IllegalStateException("Missing Kuruma font atlas: " + path);
            }
            return NativeImage.read(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Cannot read Kuruma font atlas: " + path, exception);
        }
    }

    private Glyph readGlyph(JsonArray values) {
        if (values.size() != 9) {
            throw new IllegalStateException("Kuruma font glyph metrics must contain 9 values: " + label);
        }
        return new Glyph(
            values.get(0).getAsFloat(),
            values.get(1).getAsFloat(),
            values.get(2).getAsFloat(),
            values.get(3).getAsFloat(),
            values.get(4).getAsFloat(),
            values.get(5).getAsFloat(),
            values.get(6).getAsFloat(),
            values.get(7).getAsFloat(),
            values.get(8).getAsFloat()
        );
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
        int newline = text.indexOf('\n');
        while (newline >= 0) {
            lines++;
            newline = text.indexOf('\n', newline + 1);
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
        // Soup's font renderer translates glyphs by -3 GUI pixels before scaling; matching that
        // baseline keeps HUD and GUI text on the same ink rows as Soup at every size.
        float penY = y + SOUP_BASELINE_OFFSET;
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            if (character == '\n') {
                penX = x;
                penY += lineHeight;
                continue;
            }
            Glyph glyph = glyph(character);
            if (character == ' ') {
                // Soup's space cell is fully transparent; advancing the pen without emitting an
                // invisible quad keeps the vertex stream identical while saving four vertices.
                penX += glyph.advance;
                continue;
            }
            if (glyph.width > 0.0f && glyph.height > 0.0f) {
                float x0 = Math.round(penX + glyph.offsetX);
                float y0 = Math.round(penY + glyph.offsetY);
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
        GuiVertex.add(consumer, pose, x, y).setColor(color).setUv(u, v);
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
     * Returns the cached GUI texture setup for this atlas.
     *
     * @return texture setup bound to the atlas view and sampler
     */
    public TextureSetup textureSetup() {
        return textureSetup;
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
}
