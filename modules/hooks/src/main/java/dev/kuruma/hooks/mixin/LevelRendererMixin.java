package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.render.BodyGlowEffect;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets features draw into the world once per frame, and hides vanilla's block outline when a
 * feature draws its own.
 *
 * <p>The drawing point is in the main pass right after the tripwire layer, the last terrain
 * layer: the solid world, the entities and the translucent terrain are all down, so the features'
 * translucent shapes blend over water and glass and are hidden by what stands in front. The pose
 * and the buffers are the main pass's own. Vanilla calls the outline method twice and only while
 * the outline is shown (not with F1), so it is not the drawing point.
 */
@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {

    @org.spongepowered.asm.mixin.Unique
    private net.minecraft.client.renderer.culling.Frustum kuruma$frustum;

    @Inject(method = "renderLevel", at = @At("HEAD"))
    private void kuruma$matrices(com.mojang.blaze3d.resource.GraphicsResourceAllocator allocator,
                                 net.minecraft.client.DeltaTracker delta, boolean outline, net.minecraft.client.Camera camera,
                                 org.joml.Matrix4f view, org.joml.Matrix4f projection, org.joml.Matrix4f cullingProjection,
                                 com.mojang.blaze3d.buffers.GpuBufferSlice fog, org.joml.Vector4f fogColor, boolean sky,
                                 CallbackInfo callbackInfo) {
        RuntimeBridge.worldMatrices(view, projection);
    }

    @Inject(method = "addMainPass", at = @At("HEAD"))
    private void kuruma$frustum(com.mojang.blaze3d.framegraph.FrameGraphBuilder graph,
                                net.minecraft.client.renderer.culling.Frustum frustum, org.joml.Matrix4f modelView,
                                com.mojang.blaze3d.buffers.GpuBufferSlice fog, boolean outline, LevelRenderState state,
                                net.minecraft.client.DeltaTracker delta, net.minecraft.util.profiling.ProfilerFiller profiler,
                                CallbackInfo callbackInfo) {
        kuruma$frustum = frustum;
    }

    @Inject(method = "method_62214", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;Lcom/mojang/blaze3d/textures/GpuSampler;)V",
        ordinal = 2, shift = At.Shift.AFTER))
    private void kuruma$world(CallbackInfo callbackInfo, @Local PoseStack pose,
                              @Local(ordinal = 0) MultiBufferSource.BufferSource buffers) {
        dev.kuruma.render.PlayerBoneEffect.flush();
        RuntimeBridge.renderWorld(pose, buffers, kuruma$frustum);
    }

    @WrapMethod(method = "submitEntities")
    private void kuruma$worldEntities(PoseStack pose, LevelRenderState state, SubmitNodeCollector collector,
                                      Operation<Void> original) {
        BodyGlowEffect.worldEntities(true);
        try {
            original.call(pose, state, collector);
        } finally {
            BodyGlowEffect.worldEntities(false);
        }
    }

    @Inject(method = "submitEntities", at = @At("TAIL"))
    private void kuruma$deathEffect(PoseStack pose, LevelRenderState state, SubmitNodeCollector collector,
                                    CallbackInfo callbackInfo) {
        RuntimeBridge.submitDeathEffect(pose, state.cameraRenderState, collector);
    }

    @Inject(method = "renderBlockOutline", at = @At("HEAD"), cancellable = true)
    private void kuruma$outline(MultiBufferSource.BufferSource buffers, PoseStack pose, boolean translucent,
                                LevelRenderState state, CallbackInfo callbackInfo) {
        if (RuntimeBridge.blockOutlineHidden()) {
            callbackInfo.cancel();
        }
    }
}
