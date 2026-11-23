package kotakbaz.rain.render.framebuffer;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.TextureFormat;

public final class ColorFramebuffer extends CustomFramebuffer {
    public ColorFramebuffer(String var1, int var2, int var3, boolean var4) {
        super(var1, var2, var3, var4);
    }

    public void initFbo(int var1, int var2) {
        RenderSystem.assertOnRenderThread();
        GpuDevice var3 = RenderSystem.getDevice();
        int var4 = var3.getMaxTextureSize();
        if (var1 > 0 && var2 > 0 && var1 <= var4 && var2 <= var4) {
            this.textureWidth = var1;
            this.textureHeight = var2;
            byte var5 = 15;
            if (this.useDepthAttachment) {
                this.depthAttachment =
                        var3.createTexture(
                                this.name + "", var5, TextureFormat.DEPTH32, var1, var2, 1, 1);
                this.depthAttachmentView = var3.createTextureView(this.depthAttachment);
            }

            int var6 = 32 - Integer.numberOfLeadingZeros(Math.max(var1, var2));
            this.colorAttachment =
                    var3.createTexture(
                            this.name + "", var5, TextureFormat.RGBA8, var1, var2, 1, var6);
            this.colorAttachmentView = var3.createTextureView(this.colorAttachment, 0, 1);
        } else {
            throw new IllegalArgumentException("" + var1 + var2);
        }
    }
}
