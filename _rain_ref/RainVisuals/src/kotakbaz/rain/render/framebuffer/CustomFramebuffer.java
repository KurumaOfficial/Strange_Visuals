package kotakbaz.rain.render.framebuffer;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.gl.Framebuffer;

import java.awt.Color;

public class CustomFramebuffer extends Framebuffer {
    private final int clearColor;
    private static final int TRANSLUCENT;

    public CustomFramebuffer(String var1, boolean var2) {
        this(var1, 1, 1, var2);
    }

    public CustomFramebuffer(String var1, int var2, int var3, boolean var4) {
        this(var1, var2, var3, TRANSLUCENT, var4);
    }

    public void bind(boolean var1) {
        GlStateManager._glBindFramebuffer(
                36160,
                TextureAttachment.getFrameBufferId(
                        this.getColorAttachmentView(), this.getDepthAttachmentView()));
        if (var1) {
            GlStateManager._viewport(
                    0,
                    0,
                    this.getColorAttachment().getWidth(0),
                    this.getColorAttachment().getHeight(0));
        }
    }

    public void clearColorTexture() {
        if (this.getColorAttachment() != null) {
            RenderSystem.getDevice()
                    .createCommandEncoder()
                    .clearColorTexture(this.getColorAttachment(), this.clearColor);
        }
    }

    public CustomFramebuffer(String var1, int var2, int var3, int var4, boolean var5) {
        super(var1, var5);
        this.resize(var2, var3);
        this.clearColor = var4;
    }

    public void clearAllTextures() {
        this.clearColorTexture();
        this.clearDepthTexture();
    }

    public void clearDepthTexture() {
        if (this.getDepthAttachment() != null) {
            RenderSystem.getDevice()
                    .createCommandEncoder()
                    .clearDepthTexture(this.getDepthAttachment(), 0.0);
        }
    }

    static {
        TRANSLUCENT = new Color(0.0F, 0.0F, 0.0F, 0.0F).hashCode();
    }
}
