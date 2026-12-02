package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A PNG from a module's class path, drawn with {@link Draw#sprite}.
 *
 * <p>Without Fabric API a mod's assets are not part of the resource manager, so the image is read
 * straight from the class path. Creating the handle is free; the image is decoded and uploaded on
 * the first draw, on the render thread, and kept for the session. An image that cannot be read is
 * reported once and drawn as a magenta box (ADR-0007), so the gap is visible and the cause is in the
 * log.
 *
 * <p>A {@linkplain #mipmapped() mipmapped} texture also keeps every halving of the image, each pixel
 * the average of four with their alpha weighed in, and is sampled between them: an image drawn much
 * smaller than it is then stays smooth and steady instead of shimmering at its edges as it moves.
 */
public final class GuiTexture {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/render");

    private final String resource;
    /** The file the picture is read from, or {@code null} for one of the class path. */
    private final java.nio.file.Path file;
    private final boolean mipmapped;
    private TextureSetup setup;
    private GpuTextureView view;
    private DynamicTexture dynamic;
    private boolean failed;
    private int width;
    private int height;

    private GuiTexture(String resource, java.nio.file.Path file, boolean mipmapped) {
        this.resource = resource;
        this.file = file;
        this.mipmapped = mipmapped;
    }

    /**
     * A texture read from {@code resource}, an absolute class-path location such as
     * {@code /assets/kuruma/textures/gui/search.png}.
     */
    public static GuiTexture classpath(String resource) {
        Objects.requireNonNull(resource, "resource");
        if (!resource.startsWith("/")) {
            throw new IllegalArgumentException("Texture location must be absolute: " + resource);
        }
        return new GuiTexture(resource, null, false);
    }

    /**
     * A picture the player put on disk: PNG, or JPEG, GIF or BMP (the first frame), of any size. Decoded
     * and uploaded on the first draw like a class path picture; one that cannot be read is reported once
     * and drawn as a magenta box.
     */
    public static GuiTexture file(java.nio.file.Path file) {
        Objects.requireNonNull(file, "file");
        return new GuiTexture(file.toString(), file, false);
    }

    /** The same image with its mip chain, for an image drawn far smaller than its pixels. */
    public GuiTexture mipmapped() {
        return mipmapped ? this : new GuiTexture(resource, file, true);
    }

    /** The width of the picture in pixels, loading it first; 0 when it cannot be loaded. Render thread only. */
    public int width() {
        setup();
        return width;
    }

    /** The height of the picture in pixels, loading it first; 0 when it cannot be loaded. Render thread only. */
    public int height() {
        setup();
        return height;
    }

    /** The texture to sample, or {@code null} when it cannot be loaded. Render thread only. */
    TextureSetup setup() {
        if (setup == null && !failed) {
            load();
        }
        return setup;
    }

    /**
     * Frees the uploaded image; the next draw reads and uploads it again. For a large picture that
     * is shown only for a while. Render thread only.
     */
    public void close() {
        RenderSystem.assertOnRenderThread();
        if (dynamic != null) {
            dynamic.close();
        } else if (view != null) {
            GpuTexture texture = view.texture();
            view.close();
            texture.close();
        }
        dynamic = null;
        view = null;
        setup = null;
    }

    /** The uploaded texture, or {@code null} when it cannot be loaded. Render thread only. */
    GpuTextureView view() {
        return setup() == null ? null : view;
    }

    private void load() {
        RenderSystem.assertOnRenderThread();
        try (InputStream in = open()) {
            if (in == null) {
                fail(null);
                return;
            }
            NativeImage image = file == null ? NativeImage.read(NativeImage.Format.RGBA, in) : readFile(in);
            width = image.getWidth();
            height = image.getHeight();
            if (mipmapped) {
                view = uploadMipmapped(image);
                setup = TextureSetup.singleTexture(view, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR, true));
            } else {
                dynamic = new DynamicTexture(() -> "kuruma " + resource, image);
                view = dynamic.getTextureView();
                setup = TextureSetup.singleTexture(view, RenderSystem.getSamplerCache().getClampToEdge(FilterMode.LINEAR));
            }
        } catch (IOException e) {
            fail(e);
        }
    }

    private InputStream open() throws IOException {
        return file == null ? GuiTexture.class.getResourceAsStream(resource) : java.nio.file.Files.newInputStream(file);
    }

    /** A picture of the player's: a PNG as it is, any other format the platform reads through its image decoder. */
    private static NativeImage readFile(InputStream in) throws IOException {
        byte[] bytes = in.readAllBytes();
        boolean png = bytes.length > 8 && bytes[0] == (byte) 0x89 && bytes[1] == 'P' && bytes[2] == 'N' && bytes[3] == 'G';
        if (png) {
            return NativeImage.read(NativeImage.Format.RGBA, new java.io.ByteArrayInputStream(bytes));
        }
        java.awt.image.BufferedImage decoded = javax.imageio.ImageIO.read(new java.io.ByteArrayInputStream(bytes));
        if (decoded == null) {
            throw new IOException("Not a picture this client can read");
        }
        NativeImage image = new NativeImage(NativeImage.Format.RGBA, decoded.getWidth(), decoded.getHeight(), false);
        for (int y = 0; y < decoded.getHeight(); y++) {
            for (int x = 0; x < decoded.getWidth(); x++) {
                image.setPixel(x, y, decoded.getRGB(x, y));
            }
        }
        return image;
    }

    /** Uploads {@code image} and each halving of it down to one pixel; closes the images. */
    private GpuTextureView uploadMipmapped(NativeImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        // Down to one pixel along the shorter side: the device takes no level narrower than a pixel.
        int levels = 32 - Integer.numberOfLeadingZeros(Math.min(width, height));
        GpuDevice device = RenderSystem.getDevice();
        GpuTexture texture = device.createTexture(() -> "kuruma " + resource,
            GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, TextureFormat.RGBA8, width, height, 1, levels);
        var encoder = device.createCommandEncoder();
        NativeImage level = image;
        for (int i = 0; i < levels; i++) {
            encoder.writeToTexture(texture, level, i, 0, 0, 0, level.getWidth(), level.getHeight(), 0, 0);
            if (i + 1 < levels) {
                NativeImage next = halve(level);
                level.close();
                level = next;
            }
        }
        level.close();
        return device.createTextureView(texture);
    }

    /**
     * The image at half its size (never below one pixel): each pixel the mean of the two by two it
     * covers, colours weighed by their alpha so clear pixels lend no colour to the edge.
     */
    static NativeImage halve(NativeImage source) {
        int width = Math.max(1, source.getWidth() / 2);
        int height = Math.max(1, source.getHeight() / 2);
        NativeImage result = new NativeImage(NativeImage.Format.RGBA, width, height, false);
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                long a = 0;
                long r = 0;
                long g = 0;
                long b = 0;
                int count = 0;
                for (int dy = 0; dy < 2; dy++) {
                    int sy = Math.min(source.getHeight() - 1, y * 2 + dy);
                    for (int dx = 0; dx < 2; dx++) {
                        int sx = Math.min(source.getWidth() - 1, x * 2 + dx);
                        int argb = source.getPixel(sx, sy);
                        int alpha = argb >>> 24;
                        a += alpha;
                        r += (long) (argb >> 16 & 0xFF) * alpha;
                        g += (long) (argb >> 8 & 0xFF) * alpha;
                        b += (long) (argb & 0xFF) * alpha;
                        count++;
                    }
                }
                int outA = (int) Math.round(a / (double) count);
                int outR = a == 0 ? 0 : (int) Math.round(r / (double) a);
                int outG = a == 0 ? 0 : (int) Math.round(g / (double) a);
                int outB = a == 0 ? 0 : (int) Math.round(b / (double) a);
                result.setPixel(x, y, outA << 24 | outR << 16 | outG << 8 | outB);
            }
        }
        return result;
    }

    private void fail(IOException cause) {
        failed = true;
        if (cause == null) {
            LOGGER.error("GUI texture {} is missing; it is drawn as a magenta box", resource);
        } else {
            LOGGER.error("GUI texture {} cannot be read; it is drawn as a magenta box", resource, cause);
        }
    }

    @Override
    public String toString() {
        return "GuiTexture[" + resource + ']';
    }
}
