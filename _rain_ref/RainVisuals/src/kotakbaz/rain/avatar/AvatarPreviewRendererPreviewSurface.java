package kotakbaz.rain.avatar;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.framebuffer.CustomFramebuffer;

import net.minecraft.client.texture.GlTexture;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;

public final class AvatarPreviewRendererPreviewSurface {
    private final String avatarId;
    int renderAttempts;
    boolean ready;
    final int textureId;
    long lastRenderAttemptMillis;
    boolean lastRenderFailureWasException;
    final CustomFramebuffer target;

    public boolean shouldLogRenderFailure() {
        return this.renderAttempts == 1 || this.renderAttempts % 60 == 0;
    }

    public void uploadPixels(byte[] var1) {
        if (var1 != null && var1.length == 751680) {
            ByteBuffer var2 = MemoryUtil.memAlloc(var1.length);
            int var3 = GL11.glGetInteger(34016);
            int var4 = GL11.glGetInteger(3317);
            int var5 = GL11.glGetInteger(35055);

            try {
                var2.put(var1).flip();
                GlStateManager._activeTexture(33984);
                int var6 = GL11.glGetInteger(32873);

                try {
                    GlStateManager._bindTexture(this.textureId);
                    GL11.glPixelStorei(3317, 1);
                    GL15.glBindBuffer(35052, 0);
                    GL11.glTexSubImage2D(3553, 0, 0, 0, 360, 522, 6408, 5121, var2);
                } finally {
                    GL15.glBindBuffer(35052, var5);
                    GL11.glPixelStorei(3317, var4);
                    GlStateManager._bindTexture(var6);
                }
            } finally {
                GlStateManager._activeTexture(var3);
                MemoryUtil.memFree(var2);
            }
        } else {
            throw new IllegalArgumentException(
                    "Rendered Figura preview pixel data has an invalid size");
        }
    }

    public AvatarPreviewRendererPreviewSurface(String var1, boolean var2) {
        this.avatarId = var1;
        this.target =
                new CustomFramebuffer(AvatarPreviewRenderer.surfaceSequence++ + "", 360, 522, var2);
        this.textureId = ((GlTexture) this.target.getColorAttachment()).getGlId();
        AvatarPreviewRenderer.configureLinearFiltering(this.textureId);
        AvatarPreviewRenderer.LOGGER.debug(
                "Created Figura preview surface: id={}, texture={}, resolution={}x{}",
                new Object[] {var1, this.textureId, 360, 522});
    }

    public AvatarPreviewRendererPreviewSurface(String var1) {
        this(var1, true);
    }

    public void close() {
        AvatarPreviewRenderer.LOGGER.debug(
                "Destroying Figura preview surface: id={}, texture={}",
                this.avatarId,
                this.textureId);
        this.target.delete();
    }
}
