package kotakbaz.rain.mixin;

import kotakbaz.rain.avatar.AvatarPreviewRenderer;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import other.figura.math.matrix.FiguraMat4;
import other.figura.model.rendering.EntityRenderMode;

@Pseudo
@Mixin(targets = "other/figura/avatar/Avatar", remap = false)
public abstract class MixinFiguraAvatarInput {
    @Shadow(remap = false)
    public EntityRenderMode renderMode;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true, remap = false)
    private void rain$freezeFiguraPreviewTick(CallbackInfo callbackinfo) {
        if (AvatarPreviewRenderer.isRenderingPreview()) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "renderEvent", at = @At("HEAD"), cancellable = true, remap = false)
    private void rain$freezeFiguraPreviewRenderEvent(
            float f, FiguraMat4 figuramat4, CallbackInfo callbackinfo) {
        if (AvatarPreviewRenderer.isRenderingPreview()) {
            callbackinfo.cancel();
        }
    }

    @Inject(
            method = {"mouseScrollEvent", "mouseMoveEvent", "mousePressEvent", "keyPressEvent"},
            at = @At("HEAD"),
            cancellable = true,
            remap = false)
    private void rain$blockFiguraAvatarInput(
            CallbackInfoReturnable<Boolean> callbackinforeturnable) {
        callbackinforeturnable.setReturnValue(false);
    }

    @Inject(method = "applyAnimations", at = @At("HEAD"), cancellable = true, remap = false)
    private void rain$freezeFiguraPreviewAnimations(CallbackInfo callbackinfo) {
        if (AvatarPreviewRenderer.isRenderingPreview()) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "charTypedEvent", at = @At("HEAD"), cancellable = true, remap = false)
    private void rain$blockFiguraAvatarTextInput(CallbackInfo callbackinfo) {
        callbackinfo.cancel();
    }

    @Inject(method = "postRenderEvent", at = @At("HEAD"), cancellable = true, remap = false)
    private void rain$freezeFiguraPreviewPostRenderEvent(
            float f, FiguraMat4 figuramat4, CallbackInfo callbackinfo) {
        if (AvatarPreviewRenderer.isRenderingPreview()) {
            this.renderMode = EntityRenderMode.OTHER;
            callbackinfo.cancel();
        }
    }
}
