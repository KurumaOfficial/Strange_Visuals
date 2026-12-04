package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.GuiZoom;
import dev.kuruma.api.client.HandTransform;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.ZoomCamera;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Projects the world with the overriding aspect ratio, leaves out the hurt tilt when hidden, and
 * marks the hand pass (ADR-0020).
 *
 * <p>In a perspective matrix the horizontal scale is the vertical one divided by the aspect ratio,
 * so replacing that one element is the whole change; field of view, clip planes and the vertical
 * axis stay vanilla's.
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    private static final int KURUMA_INVENTORY_BLUR_RADIUS = 10;

    @Shadow public abstract boolean isPanoramicMode();

    @ModifyExpressionValue(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/Options;getMenuBackgroundBlurriness()I"))
    private int kuruma$inventoryBlurRadius(int vanilla) {
        return RuntimeBridge.inventoryBlur(Minecraft.getInstance().screen) ? KURUMA_INVENTORY_BLUR_RADIUS : vanilla;
    }

    /** Steps the magnified interface once a frame, before the mouse is read for the screen (ADR-0453). */
    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$guiZoomFrame(DeltaTracker tracker, boolean advance, CallbackInfo callbackInfo) {
        GuiZoom zoom = RuntimeBridge.override(OverrideSlots.GUI_ZOOM);
        if (zoom != null) {
            zoom.frame();
        }
    }

    /**
     * Scales everything the frame's GUI draws about the zoom's fixed point by putting the scale into the drawing
     * context's own matrix. Scissors, bounds the blur reads and the mouse position the screen gets all follow it
     * because they pass through that matrix (ADR-0453).
     */
    @WrapOperation(method = "render", at = @At(value = "NEW", target = "(Lnet/minecraft/client/Minecraft;"
        + "Lnet/minecraft/client/gui/render/state/GuiRenderState;II)Lnet/minecraft/client/gui/GuiGraphics;"))
    private GuiGraphics kuruma$zoomGui(Minecraft minecraft, GuiRenderState state, int mouseX, int mouseY,
                                       Operation<GuiGraphics> original) {
        GuiGraphics graphics = original.call(minecraft, state, mouseX, mouseY);
        GuiZoom zoom = RuntimeBridge.override(OverrideSlots.GUI_ZOOM);
        if (zoom != null) {
            float scale = zoom.scale();
            if (scale != 1.0f) {
                float x = zoom.pivotX();
                float y = zoom.pivotY();
                graphics.pose().translate(x, y).scale(scale, scale).translate(-x, -y);
            }
        }
        return graphics;
    }

    @Inject(method = "renderLevel", at = @At("HEAD"))
    private void kuruma$prepareZoom(DeltaTracker tracker, CallbackInfo callbackInfo) {
        ZoomCamera zoom = RuntimeBridge.override(OverrideSlots.ZOOM_CAMERA);
        if (zoom != null && !isPanoramicMode()) {
            zoom.prepareFrame();
        }
    }

    @ModifyReturnValue(method = "getFov", at = @At("RETURN"))
    private float kuruma$zoomFov(float vanilla) {
        ZoomCamera zoom = RuntimeBridge.override(OverrideSlots.ZOOM_CAMERA);
        return zoom == null || isPanoramicMode() ? vanilla : vanilla * zoom.factor();
    }

    @Inject(method = "getProjectionMatrix", at = @At("RETURN"))
    private void kuruma$aspectRatio(float partialTick, CallbackInfoReturnable<Matrix4f> callbackInfo) {
        OverrideSlots.ProjectionRatio projection = RuntimeBridge.override(OverrideSlots.ASPECT_RATIO);
        if (projection == null) {
            return;
        }
        Window window = Minecraft.getInstance().getWindow();
        float ratio = projection.ratio(window.getHeight() <= 0 ? 1.0f : (float) window.getWidth() / window.getHeight());
        if (!(ratio > 0.0f)) {
            return;
        }
        Matrix4f matrix = callbackInfo.getReturnValue();
        matrix.m00(matrix.m11() / ratio);
    }

    @Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideHurtTilt(com.mojang.blaze3d.vertex.PoseStack pose, float partialTick, CallbackInfo callbackInfo) {
        OverrideSlots.HiddenOverlays hidden = RuntimeBridge.override(OverrideSlots.HIDDEN_OVERLAYS);
        if (hidden != null && hidden.hurtTilt()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "displayItemActivation", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideTotemActivation(ItemStack stack, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.TOTEM_ACTIVATION) && stack.is(Items.TOTEM_OF_UNDYING)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "bobView", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideWalkBob(com.mojang.blaze3d.vertex.PoseStack pose, float partialTick, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.WALK_BOB)) {
            callbackInfo.cancel();
        }
    }

    @WrapWithCondition(method = "renderItemInHand", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/GameRenderer;bobView(Lcom/mojang/blaze3d/vertex/PoseStack;F)V"))
    private boolean kuruma$vanillaHandBob(GameRenderer renderer, PoseStack pose, float partialTick) {
        HandTransform transform = RuntimeBridge.override(OverrideSlots.HAND_TRANSFORM);
        return transform == null || !transform.replacesViewBob(Minecraft.getInstance().player);
    }

    /** Just before the depth buffer is cleared for the hand: the screen holds the world alone. */
    @Inject(method = "renderLevel", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V"))
    private void kuruma$beforeHand(net.minecraft.client.DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        RuntimeBridge.beforeHand();
    }

    /** Once the hand and the screen effects with it are drawn: the depth buffer holds the hand alone. */
    @Inject(method = "renderLevel", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V", ordinal = 0, shift = At.Shift.AFTER))
    private void kuruma$afterHand(net.minecraft.client.DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        RuntimeBridge.afterHand();
    }

    /** Once the world, the hand and the entity outlines are on the screen, before the GUI. */
    @Inject(method = "render", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/LevelRenderer;doEntityOutline()V", shift = At.Shift.AFTER))
    private void kuruma$worldFinished(net.minecraft.client.DeltaTracker deltaTracker, boolean advanceGameTime,
                                      CallbackInfo callbackInfo) {
        RuntimeBridge.worldFinished();
    }

    /** Hands the world a view matrix swayed by the view sway, if one is set (SmoothCamera). */
    @WrapOperation(method = "renderLevel", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/LevelRenderer;renderLevel(Lcom/mojang/blaze3d/resource/GraphicsResourceAllocator;Lnet/minecraft/client/DeltaTracker;ZLnet/minecraft/client/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V"))
    private void kuruma$sway(net.minecraft.client.renderer.LevelRenderer level, com.mojang.blaze3d.resource.GraphicsResourceAllocator allocator,
                             net.minecraft.client.DeltaTracker delta, boolean outline, net.minecraft.client.Camera camera, Matrix4f view,
                             Matrix4f projection, Matrix4f cullingProjection, com.mojang.blaze3d.buffers.GpuBufferSlice fog,
                             org.joml.Vector4f fogColor, boolean sky, Operation<Void> original) {
        original.call(level, allocator, delta, outline, camera, RuntimeBridge.swayView(camera, delta, view), projection,
            cullingProjection, fog, fogColor, sky);
    }
}
