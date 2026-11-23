package kotakbaz.rain.render.framebuffer;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;

import net.minecraft.client.gl.GlBackend;
import net.minecraft.client.texture.GlTextureView;

public final class TextureAttachment {
    public static void bindFrameBuffer(int var0, GpuTextureView var1) {
        GlStateManager._glBindFramebuffer(36160, var0);
        GlStateManager._viewport(0, 0, var1.getWidth(0), var1.getHeight(0));
    }

    public static int getFrameBufferId(GpuTextureView var0, GpuTextureView var1) {
        validateFrameBufferTexture("Color", var0);
        if (var1 != null) {
            validateFrameBufferTexture("Depth", var1);
        }

        GlTextureView var2 = (GlTextureView) var0;
        GlBackend var3 = (GlBackend) RenderSystem.getDevice();
        return var2.getOrCreateFramebuffer(
                var3.getBufferManager(), var1 == null ? null : var1.texture());
    }

    public static void validateFrameBufferTexture(String var0, GpuTextureView var1) {
        if (var1.isClosed()) {
            throw new IllegalStateException(var0.concat("texture is closed"));
        }

        if ((var1.texture().usage() & 8) == 0) {
            throw new IllegalStateException(
                    var0.concat("texture must have USAGE_RENDER_ATTACHMENT"));
        }

        if (var1.texture().getDepthOrLayers() > 1) {
            throw new UnsupportedOperationException(
                    "Textures with multiple depths or layers are not yet supported as an attachment");
        }
    }
}
