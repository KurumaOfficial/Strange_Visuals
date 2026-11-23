package kotakbaz.rain.emote;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.state.GlStateCache;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public record EmoteControllerPreviewGlState(
        boolean depthTest,
        boolean blend,
        boolean cull,
        boolean scissor,
        boolean depthMask,
        int program,
        int vertexArray,
        int drawFramebuffer,
        int readFramebuffer,
        int viewportX,
        int viewportY,
        int viewportWidth,
        int viewportHeight,
        int scissorX,
        int scissorY,
        int scissorWidth,
        int scissorHeight,
        int activeTexture,
        int blendSrcRgb,
        int blendDstRgb,
        int blendSrcAlpha,
        int blendDstAlpha) {
    public static EmoteControllerPreviewGlState capture() {
        int[] var0 = new int[4];
        int[] var1 = new int[4];
        GL11.glGetIntegerv(2978, var0);
        GL11.glGetIntegerv(3088, var1);
        return new EmoteControllerPreviewGlState(
                GL11.glIsEnabled(2929),
                GL11.glIsEnabled(3042),
                GL11.glIsEnabled(2884),
                GL11.glIsEnabled(3089),
                GL11.glGetBoolean(2930),
                GL11.glGetInteger(35725),
                GL11.glGetInteger(34229),
                GL11.glGetInteger(36006),
                GL11.glGetInteger(36010),
                var0[0],
                var0[1],
                var0[2],
                var0[3],
                var1[0],
                var1[1],
                var1[2],
                var1[3],
                GL11.glGetInteger(34016),
                GL11.glGetInteger(32969),
                GL11.glGetInteger(32968),
                GL11.glGetInteger(32971),
                GL11.glGetInteger(32970));
    }

    private static void setEnabled(boolean var0, Runnable var1, Runnable var2) {
        if (var0) {
            var1.run();
        } else {
            var2.run();
        }
    }

    public void restore() {
        GlStateManager._glBindFramebuffer(36009, this.drawFramebuffer);
        GlStateManager._glBindFramebuffer(36008, this.readFramebuffer);
        GlStateManager._viewport(
                this.viewportX, this.viewportY, this.viewportWidth, this.viewportHeight);
        GlStateManager._scissorBox(
                this.scissorX, this.scissorY, this.scissorWidth, this.scissorHeight);
        GlStateManager._glUseProgram(this.program);
        GlStateManager._glBindVertexArray(this.vertexArray);
        GlStateManager._activeTexture(this.activeTexture);
        GlStateManager._depthMask(this.depthMask);
        GL14.glBlendFuncSeparate(
                this.blendSrcRgb, this.blendDstRgb, this.blendSrcAlpha, this.blendDstAlpha);
        setEnabled(
                this.depthTest,
                GlStateManager::_enableDepthTest,
                GlStateManager::_disableDepthTest);
        setEnabled(this.blend, GlStateManager::_enableBlend, GlStateManager::_disableBlend);
        setEnabled(this.cull, GlStateManager::_enableCull, GlStateManager::_disableCull);
        setEnabled(
                this.scissor,
                GlStateManager::_enableScissorTest,
                GlStateManager::_disableScissorTest);
        GlStateCache.invalidateRenderCaches();
    }
}
