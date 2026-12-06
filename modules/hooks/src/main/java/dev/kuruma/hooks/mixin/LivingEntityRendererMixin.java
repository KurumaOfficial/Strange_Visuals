package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.BodyGlow;
import dev.kuruma.api.client.HitColor;
import dev.kuruma.api.client.HurtOverlay;
import dev.kuruma.api.client.ModelFade;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.TargetRings;
import dev.kuruma.hooks.BodyGlowRenderState;
import dev.kuruma.hooks.HitColorRenderState;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.TargetRingsRenderState;
import dev.kuruma.render.BodyGlowEffect;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Binds a known hit to its render snapshot and colours, flattens or fades (souls) the base model's
 * submission, and leaves the body out while a feature draws the model's animation itself.
 */
@Mixin(LivingEntityRenderer.class)
abstract class LivingEntityRendererMixin {

    @Shadow protected EntityModel<?> model;

    /** Another picture for the model, when a feature asks for one (ADR-0474); the game's render type rules stay. */
    @ModifyExpressionValue(method = "getRenderType", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;getTextureLocation(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;)Lnet/minecraft/resources/Identifier;"))
    private net.minecraft.resources.Identifier kuruma$entityTexture(net.minecraft.resources.Identifier original,
                                                                   @Local(argsOnly = true) LivingEntityRenderState state) {
        dev.kuruma.api.client.EntityTexture swap = RuntimeBridge.override(OverrideSlots.ENTITY_TEXTURE);
        if (swap == null) {
            return original;
        }
        net.minecraft.resources.Identifier texture = swap.texture(state);
        return texture == null ? original : texture;
    }

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$captureHitColor(LivingEntity entity, LivingEntityRenderState state, float partialTick, CallbackInfo ci) {
        HitColor tint = RuntimeBridge.override(OverrideSlots.HIT_COLOR);
        HitColor.Flash flash = tint == null || state.isInvisible || state.isInvisibleToPlayer ? null : tint.forEntity(entity);
        ((HitColorRenderState) state).kuruma$hitColor(flash);
        BodyGlow glow = RuntimeBridge.override(OverrideSlots.BODY_GLOW);
        ((BodyGlowRenderState) state).kuruma$bodyGlow(glow != null && !state.isInvisible
            && !state.isInvisibleToPlayer && glow.allows(entity));
        TargetRings rings = RuntimeBridge.override(OverrideSlots.TARGET_RINGS);
        ((TargetRingsRenderState) state).kuruma$ringMask(rings != null && !state.isInvisible
            && !state.isInvisibleToPlayer && rings.marks(entity));
        HurtOverlay hurt = RuntimeBridge.override(OverrideSlots.HURT_OVERLAY);
        ((HitColorRenderState) state).kuruma$hurtProgress(hurt != null && hurt.smooth() ? hurt.progress(entity) : -1.0f);
        if (flash != null && !flash.solid() && state instanceof AvatarRenderState) {
            state.hasRedOverlay = false;
        }
    }

    /** A smoothed hurt flash: the overlay's column follows the entity's progress and the red row stays on while it lasts. */
    @ModifyReturnValue(method = "getOverlayCoords", at = @At("RETURN"))
    private static int kuruma$smoothHurt(int coords, LivingEntityRenderState state, float whiteProgress) {
        float progress = ((HitColorRenderState) state).kuruma$hurtProgress();
        if (progress < 0.0f) {
            return coords;
        }
        return progress <= 0.001f ? OverlayTexture.NO_OVERLAY
            : OverlayTexture.pack(OverlayTexture.u(Math.min(progress, 1.0f)), OverlayTexture.RED_OVERLAY_V);
    }

    @ModifyExpressionValue(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;getRenderType(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;ZZZ)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType kuruma$solidBody(RenderType type, @Local(argsOnly = true) LivingEntityRenderState state) {
        if (type != null && (RuntimeBridge.animated(state) || RuntimeBridge.character(state))) {
            return null;
        }
        HitColor.Flash flash = ((HitColorRenderState) state).kuruma$hitColor();
        return type == null || flash == null || !flash.solid() || state.isInvisible || state.isInvisibleToPlayer
            ? type : HitColorRenderState.solidBody();
    }

    @ModifyExpressionValue(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ARGB;multiply(II)I"))
    private int kuruma$tintBody(int argb, @Local(argsOnly = true) LivingEntityRenderState state) {
        ModelFade fade = RuntimeBridge.override(OverrideSlots.MODEL_FADE);
        float alpha = fade == null ? -1.0f : fade.alpha(state);
        if (alpha >= 0.0f) {
            return argb & 0x00FFFFFF | Math.round(Math.min(alpha, 1.0f) * 255.0f) << 24;
        }
        HitColor.Flash flash = ((HitColorRenderState) state).kuruma$hitColor();
        return flash == null || state.isInvisible || state.isInvisibleToPlayer ? argb : flash.tint(argb);
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;setupAnim(Ljava/lang/Object;)V", shift = At.Shift.AFTER))
    private void kuruma$bodyGlow(LivingEntityRenderState state, PoseStack pose, SubmitNodeCollector nodes,
                                 CameraRenderState camera, CallbackInfo callbackInfo) {
        if (BodyGlowEffect.submittingWorldEntities() && ((BodyGlowRenderState) state).kuruma$bodyGlow()) {
            BodyGlow glow = RuntimeBridge.override(OverrideSlots.BODY_GLOW);
            if (glow != null) {
                BodyGlowEffect.draw(model.root(), pose, state.scale, glow);
            }
        }
    }
}
