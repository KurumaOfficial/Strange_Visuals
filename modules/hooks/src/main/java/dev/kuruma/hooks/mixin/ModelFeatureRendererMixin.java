package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.PlayerBones;
import dev.kuruma.api.client.PlayerOutlines;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.render.PlayerBoneEffect;
import dev.kuruma.render.PlayerOutlineEffect;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Reuses the current animated avatar model for the then-visible parts of its outline, and a marked
 * target's models for the target rings' mask.
 */
@Mixin(ModelFeatureRenderer.class)
abstract class ModelFeatureRendererMixin {

    @Shadow @Final private PoseStack poseStack;

    @Inject(method = "renderModel", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/model/Model;renderToBuffer(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;III)V",
        ordinal = 0, shift = At.Shift.AFTER))
    private <S> void kuruma$outline(SubmitNodeStorage.ModelSubmit<S> submit, RenderType type, VertexConsumer vertices,
                                   OutlineBufferSource outlines, MultiBufferSource.BufferSource crumbling, CallbackInfo ci) {
        if (!type.pipeline().isWriteDepth()) {
            return;
        }
        if (submit.state() instanceof dev.kuruma.hooks.TargetRingsRenderState marked && marked.kuruma$ringMask()) {
            dev.kuruma.render.TargetRingsEffect.capture(submit, type, poseStack);
        }
        if (!(submit.state() instanceof AvatarRenderState avatar)) {
            return;
        }
        PlayerOutlines effect = RuntimeBridge.override(OverrideSlots.PLAYER_OUTLINES);
        if (effect != null && effect.look().color() >>> 24 != 0 && effect.allows(avatar)) {
            PlayerOutlineEffect.capture(submit, type, poseStack);
        }
        if (submit.model() instanceof PlayerModel model && !avatar.isInvisibleToPlayer) {
            PlayerBones bones = RuntimeBridge.override(OverrideSlots.PLAYER_BONES);
            if (bones != null) {
                int color = bones.color(avatar.id);
                if (color >>> 24 != 0) {
                    PlayerBoneEffect.draw(poseStack, model, color, bones.width());
                }
            }
        }
    }
}
