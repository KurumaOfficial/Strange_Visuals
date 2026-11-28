package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.DynamicTexture;

/**
 * A texture whose picture is replaced as a whole, frame by frame: an animation drawn with
 * {@link Draw#sprite(net.minecraft.client.gui.GuiGraphics, FrameTexture, float, float, float, float, int)}.
 * It is sampled bilinearly and clamped at its edges, as {@link GuiTexture} is. Render thread only;
 * {@link #close()} frees it.
 */
public final class FrameTexture implements AutoCloseable {

    private final int width;
    private final int height;
    private final String name;
    private DynamicTexture texture;
    private TextureSetup setup;

    /**
     * @param name what the texture is called in GPU debuggers
     */
    public FrameTexture(String name, int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Frame texture size " + width + "x" + height);
        }
        this.name = name;
        this.width = width;
        this.height = height;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    /** Replaces the picture with {@code argb}, {@code width * height} pixels row by row from the top. */
    public void upload(int[] argb) {
        RenderSystem.assertOnRenderThread();
        if (argb.length < width * height) {
            throw new IllegalArgumentException("Frame of " + argb.length + " pixels for " + width + "x" + height);
        }
        if (texture == null) {
            texture = new DynamicTexture(() -> "kuruma " + name, width, height, false);
            setup = TextureSetup.singleTexture(texture.getTextureView(),
                RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
        }
        NativeImage pixels = texture.getPixels();
        int at = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels.setPixel(x, y, argb[at++]);
            }
        }
        texture.upload();
    }

    /** Whether a picture has been uploaded. */
    public boolean ready() {
        return setup != null;
    }

    /** The texture to sample, {@code null} before the first upload. */
    TextureSetup setup() {
        return setup;
    }

    @Override
    public void close() {
        if (texture != null) {
            texture.close();
            texture = null;
            setup = null;
        }
    }
}
