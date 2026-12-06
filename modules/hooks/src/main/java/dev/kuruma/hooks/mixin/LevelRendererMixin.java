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

    /**
     * Skips vanilla's whole sky pass (sky disc, sunrise, sun, moon, stars, dark disc, the End's sky)
     * when one of the seventh style's skies was painted in its place (SkyColor, ADR-0211).
     */
    @Inject(method = "method_62215", at = @At("HEAD"), cancellable = true)
    private static void kuruma$replaceSky(com.mojang.blaze3d.buffers.GpuBufferSlice fog,
                                          net.minecraft.client.renderer.state.SkyRenderState state,
                                          net.minecraft.client.renderer.SkyRenderer renderer, CallbackInfo callbackInfo) {
        if (RuntimeBridge.replaceSky(state)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "addMainPass", at = @At("HEAD"))
    private void kuruma$frustum(com.mojang.blaze3d.framegraph.FrameGraphBuilder graph,
                                net.minecraft.client.renderer.culling.Frustum frustum, org.joml.Matrix4f modelView,
                                com.mojang.blaze3d.buffers.GpuBufferSlice fog, boolean outline, LevelRenderState state,
                                net.minecraft.client.DeltaTracker delta, net.minecraft.util.profiling.ProfilerFiller profiler,
                                CallbackInfo callbackInfo) {
        kuruma$frustum = frustum;
    }

    /** The opaque terrain is down and nothing else: the depth snapshot of the terrain (ADR-0359). */
    @Inject(method = "method_62214", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;Lcom/mojang/blaze3d/textures/GpuSampler;)V",
        ordinal = 0, shift = At.Shift.AFTER))
    private void kuruma$terrainDrawn(CallbackInfo callbackInfo) {
        RuntimeBridge.terrainDrawn();
    }

    /** The main pass is over: the depth snapshot of the scene before particles, clouds and precipitation (ADR-0359). */
    @Inject(method = "method_62214", at = @At("TAIL"))
    private void kuruma$sceneDrawn(CallbackInfo callbackInfo) {
        RuntimeBridge.sceneDrawn();
    }

    @Inject(method = "method_62214", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;Lcom/mojang/blaze3d/textures/GpuSampler;)V",
        ordinal = 2, shift = At.Shift.AFTER))
    private void kuruma$world(CallbackInfo callbackInfo, @Local PoseStack pose,
                              @Local(ordinal = 0) MultiBufferSource.BufferSource buffers) {
        dev.kuruma.render.PlayerBoneEffect.flush();
        RuntimeBridge.renderWorld(pose, buffers, kuruma$frustum);
    }

    /** Vanilla's clouds stay out while the shader weather's own deck covers the sky (ADR-0369). */
    @com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation(method = "method_62205", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/CloudRenderer;render(ILnet/minecraft/client/CloudStatus;FLnet/minecraft/world/phys/Vec3;JF)V"))
    private void kuruma$ownClouds(net.minecraft.client.renderer.CloudRenderer renderer, int color, net.minecraft.client.CloudStatus status,
                                  float height, net.minecraft.world.phys.Vec3 camera, long time, float partial,
                                  com.llamalad7.mixinextras.injector.wrapoperation.Operation<Void> original) {
        if (!RuntimeBridge.shaderWeatherClouds()) {
            original.call(renderer, color, status, height, camera, time, partial);
        }
    }

    /** Leaves mobs out of the frame when hidden (the seventh style's Render Tweaks), and dying bodies a feature draws itself. */
    @com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation(method = "extractVisibleEntities", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/entity/EntityRenderDispatcher;shouldRender(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/client/renderer/culling/Frustum;DDD)Z"))
    private boolean kuruma$hideMobs(net.minecraft.client.renderer.entity.EntityRenderDispatcher dispatcher,
                                    net.minecraft.world.entity.Entity entity, net.minecraft.client.renderer.culling.Frustum frustum,
                                    double x, double y, double z,
                                    com.llamalad7.mixinextras.injector.wrapoperation.Operation<Boolean> original) {
        if (entity instanceof net.minecraft.world.entity.Mob
            && RuntimeBridge.hideVanillaOverlay(dev.kuruma.api.client.OverrideSlots.OverlayEffect.MOBS)) {
            return false;
        }
        if (RuntimeBridge.hiddenBody(entity)) {
            return false;
        }
        return original.call(dispatcher, entity, frustum, x, y, z);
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
