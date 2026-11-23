package kotakbaz.rain.mixin;

import com.mojang.blaze3d.opengl.GlStateManager;

import kotakbaz.rain.render.state.GlStateCache;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GlStateManager.class)
public abstract class MixinGlStateManager {
    @Inject(method = "_colorMask", at = @At("RETURN"))
    private static void rain$colorMask(
            boolean flag, boolean flag1, boolean flag2, boolean flag3, CallbackInfo callbackinfo) {
        GlStateCache.onColorMask(flag, flag1, flag2, flag3);
    }

    @Inject(method = "_disableScissorTest", at = @At("RETURN"))
    private static void rain$disableScissor(CallbackInfo callbackinfo) {
        GlStateCache.onScissor(false);
    }

    @Inject(method = "_depthMask", at = @At("RETURN"))
    private static void rain$depthMask(boolean flag, CallbackInfo callbackinfo) {
        GlStateCache.onDepthMask(flag);
    }

    @Inject(method = "_disableCull", at = @At("RETURN"))
    private static void rain$disableCull(CallbackInfo callbackinfo) {
        GlStateCache.onCull(false);
    }

    @Inject(method = "_enableScissorTest", at = @At("RETURN"))
    private static void rain$enableScissor(CallbackInfo callbackinfo) {
        GlStateCache.onScissor(true);
    }

    @Inject(method = "_enableBlend", at = @At("RETURN"))
    private static void rain$enableBlend(CallbackInfo callbackinfo) {
        GlStateCache.onBlend(true);
    }

    @Inject(method = "_enableCull", at = @At("RETURN"))
    private static void rain$enableCull(CallbackInfo callbackinfo) {
        GlStateCache.onCull(true);
    }

    @Inject(method = "_glUseProgram", at = @At("RETURN"))
    private static void rain$useProgram(int i, CallbackInfo callbackinfo) {
        GlStateCache.onUseProgram(i);
    }

    @Inject(method = "_disableDepthTest", at = @At("RETURN"))
    private static void rain$disableDepthTest(CallbackInfo callbackinfo) {
        GlStateCache.onDepthTest(false);
    }

    @Inject(method = "_glBindVertexArray", at = @At("RETURN"))
    private static void rain$bindVertexArray(int i, CallbackInfo callbackinfo) {
        GlStateCache.onBindVertexArray(i);
    }

    @Inject(method = "_viewport", at = @At("RETURN"))
    private static void rain$viewport(int i, int j, int k, int l, CallbackInfo callbackinfo) {
        GlStateCache.onViewport(i, j, k, l);
    }

    @Inject(method = "_enableDepthTest", at = @At("RETURN"))
    private static void rain$enableDepthTest(CallbackInfo callbackinfo) {
        GlStateCache.onDepthTest(true);
    }

    @Inject(method = "_disableBlend", at = @At("RETURN"))
    private static void rain$disableBlend(CallbackInfo callbackinfo) {
        GlStateCache.onBlend(false);
    }
}
