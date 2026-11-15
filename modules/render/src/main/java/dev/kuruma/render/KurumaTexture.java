package dev.kuruma.render;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.io.IOException;
import java.io.InputStream;
import net.minecraft.client.gui.render.TextureSetup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A GUI texture loaded from the mod's class path.
 *
 * <p>GUI icons are not in a resource pack in a development client (see {@code Fix/003}), so the PNG
 * is decoded and uploaded directly. Sampler is nearest-neighbour: the icons are pixel art.
 */
public final class KurumaTexture {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/texture");

    private final TextureSetup textureSetup;
    private final int width;
    private final int height;

    private KurumaTexture(TextureSetup textureSetup, int width, int height) {
        this.textureSetup = textureSetup;
        this.width = width;
        this.height = height;
    }

    /**
     * Loads a texture from an absolute class-path resource.
     *
     * @return the texture, or {@code null} when the resource is missing or the GPU device is not ready
     */
    public static KurumaTexture load(String resource) {
        try (InputStream input = KurumaTexture.class.getResourceAsStream(resource)) {
            if (input == null) {
                LOGGER.error("Missing GUI texture: {}", resource);
                return null;
            }
            NativeImage image = NativeImage.read(input);
            try {
                GpuDevice device = RenderSystem.getDevice();
                if (device == null) {
                    LOGGER.error("Cannot upload GUI texture {}: GPU device is unavailable", resource);
                    return null;
                }
                int width = image.getWidth();
                int height = image.getHeight();
                GpuTexture texture = device.createTexture(
                    "kuruma-gui-" + resource,
                    GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_COPY_DST,
                    TextureFormat.RGBA8,
                    width,
                    height,
                    1,
                    1
                );
                device.createCommandEncoder().writeToTexture(texture, image);
                GpuTextureView view = device.createTextureView(texture);
                GpuSampler sampler = RenderSystem.getSamplerCache().getClampToEdge(FilterMode.NEAREST);
                return new KurumaTexture(TextureSetup.singleTexture(view, sampler), width, height);
            } finally {
                image.close();
            }
        } catch (IOException exception) {
            LOGGER.error("Cannot read GUI texture: {}", resource, exception);
            return null;
        }
    }

    public TextureSetup textureSetup() {
        return textureSetup;
    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }
}
