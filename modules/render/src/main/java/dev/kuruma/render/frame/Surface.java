package dev.kuruma.render.frame;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;

/** A colour texture a pass can draw into and then sample, with its view. */
public record Surface(GpuTexture texture, GpuTextureView view, int width, int height, TextureFormat format)
    implements IdlePool.Sized {

    @Override
    public Object kind() {
        return format;
    }

    /** Colour attachment, sampled, and copyable both ways. */
    private static final int USAGE = GpuTexture.USAGE_RENDER_ATTACHMENT | GpuTexture.USAGE_TEXTURE_BINDING
        | GpuTexture.USAGE_COPY_SRC | GpuTexture.USAGE_COPY_DST;

    public static Surface create(GpuDevice device, String name, int width, int height, TextureFormat format) {
        GpuTexture texture = device.createTexture(() -> name, USAGE, format, width, height, 1, 1);
        try {
            return new Surface(texture, device.createTextureView(texture), width, height, format);
        } catch (RuntimeException | Error failure) {
            texture.close();
            throw failure;
        }
    }

    public void close() {
        view.close();
        texture.close();
    }
}
