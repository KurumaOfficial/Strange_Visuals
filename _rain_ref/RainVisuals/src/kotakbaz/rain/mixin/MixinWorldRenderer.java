package kotakbaz.rain.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;

import kotakbaz.rain.event.EventBus;
import kotakbaz.rain.event.impl.DepthRender3DEvent;
import kotakbaz.rain.event.impl.EntitySubmitEvent;
import kotakbaz.rain.event.impl.Render3DEvent;
import kotakbaz.rain.module.modules.render.BlockOverlayModule;
import kotakbaz.rain.module.modules.render.CustomSkyModule;

import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.render.state.WorldRenderState;
import net.minecraft.client.util.Handle;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.memory.ObjectAllocator;

import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public class MixinWorldRenderer {
    @Unique private float rain$partialTicks;

    @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private boolean rain$replaceVanillaBlockOutline(boolean flag) {
        return BlockOverlayModule.INSTANCE.shouldReplaceVanillaOutline() ? false : flag;
    }

    @Inject(method = "pushEntityRenders", at = @At("TAIL"))
    private void rain$onSubmitEntities(
            MatrixStack matrixstack,
            WorldRenderState worldrenderstate,
            OrderedRenderCommandQueue orderedrendercommandqueue,
            CallbackInfo callbackinfo) {
        EventBus.INSTANCE.post(
                new EntitySubmitEvent(
                        matrixstack,
                        worldrenderstate.cameraRenderState,
                        orderedrendercommandqueue,
                        this.rain$partialTicks));
    }

    @Inject(
            method = "method_75413",
            at =
                    @At(
                            value = "INVOKE",
                            target =
                                    "Lnet/minecraft/client/render/gizmo/GizmoDrawerImpl;isEmpty()Z"))
    private void rain$onDepthRender(
            GpuBufferSlice gpubufferslice,
            Handle<Framebuffer> handle,
            CameraRenderState camerarenderstate,
            Matrix4f matrix4f,
            CallbackInfo callbackinfo) {
        MatrixStack matrixstack = new MatrixStack();
        EventBus.INSTANCE.post(new DepthRender3DEvent(matrixstack, this.rain$partialTicks));
    }

    @Inject(method = "method_62215", at = @At("HEAD"), cancellable = true)
    private static void rain$renderCustomSky(
            GpuBufferSlice gpubufferslice,
            SkyRenderState skyrenderstate,
            SkyRendering skyrendering,
            CallbackInfo callbackinfo) {
        if (CustomSkyModule.INSTANCE.renderSky(skyrenderstate)) {
            callbackinfo.cancel();
        }
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void rain$onRender(
            ObjectAllocator objectallocator,
            RenderTickCounter rendertickcounter,
            boolean flag,
            Camera camera,
            Matrix4f matrix4f,
            Matrix4f matrix4f1,
            Matrix4f matrix4f2,
            GpuBufferSlice gpubufferslice,
            Vector4f vector4f,
            boolean flag1,
            CallbackInfo callbackinfo) {
        MatrixStack matrixstack = new MatrixStack();
        matrixstack.multiplyPositionMatrix(new Matrix4f(matrix4f));
        EventBus.INSTANCE.post(
                new Render3DEvent(matrixstack, rendertickcounter.getTickProgress(false)));
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void rain$capturePartialTicks(
            ObjectAllocator objectallocator,
            RenderTickCounter rendertickcounter,
            boolean flag,
            Camera camera,
            Matrix4f matrix4f,
            Matrix4f matrix4f1,
            Matrix4f matrix4f2,
            GpuBufferSlice gpubufferslice,
            Vector4f vector4f,
            boolean flag1,
            CallbackInfo callbackinfo) {
        this.rain$partialTicks = rendertickcounter.getTickProgress(false);
    }
}
