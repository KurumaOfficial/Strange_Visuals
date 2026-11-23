package kotakbaz.rain.mixin;

import kotakbaz.rain.module.modules.render.AspectRatioModule;
import kotakbaz.rain.module.modules.render.ZoomModule;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(GameRenderer.class)
public class MixinZoomGameRenderer {
    @Unique private final Vector3f rain$mouseVec = new Vector3f();

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void rain$modifyZoomFov(
            Camera camera,
            float f,
            boolean flag,
            CallbackInfoReturnable<Float> callbackinforeturnable) {
        callbackinforeturnable.setReturnValue(
                ZoomModule.INSTANCE.modifyFov((Float) callbackinforeturnable.getReturnValue()));
    }

    @ModifyArgs(
            method = "render",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/gui/screen/Screen;renderWithTooltip(Lnet/minecraft/client/gui/DrawContext;IIF)V"))
    private void rain$transformScreenMouse(Args args) {
        if (ZoomModule.INSTANCE.shouldTransformScreenMouse()) {
            this.rain$mouseVec.set(
                    ((Number) args.get(1)).floatValue(), ((Number) args.get(2)).floatValue(), 1.0F);
            this.rain$mouseVec.mul(ZoomModule.INSTANCE.getMouseTransform());
            args.set(1, (int) (Object) this.rain$mouseVec.x);
            args.set(2, (int) (Object) this.rain$mouseVec.y);
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$updateZoomFrame(
            RenderTickCounter rendertickcounter, boolean flag, CallbackInfo callbackinfo) {
        AspectRatioModule.INSTANCE.onRenderFrame();
        ZoomModule.INSTANCE.onRenderFrame(rendertickcounter.getFixedDeltaTicks());
    }

    @Inject(method = "getBasicProjectionMatrix", at = @At("RETURN"))
    private void rain$applyAspectRatio(
            float f, CallbackInfoReturnable<Matrix4f> callbackinforeturnable) {
        AspectRatioModule.INSTANCE.applyToProjection(
                (Matrix4f) callbackinforeturnable.getReturnValue());
    }

    @ModifyArgs(
            method = "renderWorld",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"))
    private void rain$applyAspectRatioToHand(Args args) {
        float f = AspectRatioModule.worldRatio();
        if (f != 1.0F) {
            int i = (Integer) args.get(0);
            args.set(0, Math.max(1, Math.round(i / f)));
        }
    }
}
