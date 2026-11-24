package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.api.client.HitColor;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.HitColorRenderState;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Binds a known hit to its render snapshot and colours, or flattens, the base model's submission;
 * marks the snapshot of the target whose rings are drawn.
 */
@Mixin(LivingEntityRenderer.class)
abstract class LivingEntityRendererMixin {

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;F)V",
        at = @At("TAIL"))
    private void kuruma$captureHitColor(LivingEntity entity, LivingEntityRenderState state, float partialTick, CallbackInfo ci) {
        HitColor tint = RuntimeBridge.override(OverrideSlots.HIT_COLOR);
        HitColor.Flash flash = tint == null || state.isInvisible || state.isInvisibleToPlayer ? null : tint.forEntity(entity);
        ((HitColorRenderState) state).kuruma$hitColor(flash);
        dev.kuruma.api.client.TargetRings rings = RuntimeBridge.override(OverrideSlots.TARGET_RINGS);
        ((dev.kuruma.hooks.TargetRingsRenderState) state).kuruma$ringMask(rings != null && !state.isInvisible
            && !state.isInvisibleToPlayer && rings.marks(entity));
        if (flash != null && !flash.solid() && state instanceof AvatarRenderState) {
            state.hasRedOverlay = false;
        }
    }

    @ModifyExpressionValue(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/entity/LivingEntityRenderer;getRenderType(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;ZZZ)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType kuruma$solidBody(RenderType type, @Local(argsOnly = true) LivingEntityRenderState state) {
        HitColor.Flash flash = ((HitColorRenderState) state).kuruma$hitColor();
        return type == null || flash == null || !flash.solid() || state.isInvisible || state.isInvisibleToPlayer
            ? type : HitColorRenderState.solidBody();
    }

    @ModifyExpressionValue(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ARGB;multiply(II)I"))
    private int kuruma$tintBody(int argb, @Local(argsOnly = true) LivingEntityRenderState state) {
        HitColor.Flash flash = ((HitColorRenderState) state).kuruma$hitColor();
        return flash == null || state.isInvisible || state.isInvisibleToPlayer ? argb : flash.tint(argb);
    }

    @org.spongepowered.asm.mixin.Shadow protected net.minecraft.client.model.EntityModel<?> model;

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/LivingEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/model/EntityModel;setupAnim(Ljava/lang/Object;)V", shift = At.Shift.AFTER))
    private void kuruma$bodyGlow(LivingEntityRenderState state, com.mojang.blaze3d.vertex.PoseStack pose,
                                 net.minecraft.client.renderer.SubmitNodeCollector nodes,
                                 net.minecraft.client.renderer.state.CameraRenderState camera, CallbackInfo ci) {
        dev.kuruma.api.client.BodyGlow glow = RuntimeBridge.override(OverrideSlots.BODY_GLOW);
        if (glow != null && RuntimeBridge.worldFrame() && !state.isInvisible && glow.allows(state)) {
            dev.kuruma.render.BodyGlowEffect.draw(model.root(), pose, state.scale, glow);
        }
    }
}
