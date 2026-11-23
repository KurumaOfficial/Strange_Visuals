package ru.method.linkenvisuals.api.mixins;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.cosmetics.preview.CosmeticPreviewState;
import ru.method.linkenvisuals.modules.impl.render.SelfNametags;
import ru.method.linkenvisuals.utils.text.StreamerModeUtils;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererLabelMixin {

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void linkenvisuals$stripPreviewLabel(Entity entity, EntityRenderState state, float tickDelta, CallbackInfo ci) {
        if (CosmeticPreviewState.suppressesEntityLabel() && state != null) {
            state.displayName = null;
        }
    }

    @Inject(
            method = "hasLabel(Lnet/minecraft/entity/Entity;D)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void linkenvisuals$suppressPreviewHasLabel(Entity entity, double squaredDistanceToCamera, CallbackInfoReturnable<Boolean> cir) {
        if (CosmeticPreviewState.suppressesEntityLabel()) {
            cir.setReturnValue(false);
        }
    }

    @Inject(
            method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void linkenvisuals$skipCosmeticPreviewLabel(CallbackInfo ci) {
        if (CosmeticPreviewState.suppressesEntityLabel()) {
            ci.cancel();
        }
    }

    @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true)
    private void linkenvisuals$plainPreviewDisplayName(Entity entity, CallbackInfoReturnable<Text> cir) {
        if (CosmeticPreviewState.suppressesEntityLabel()) {
            cir.setReturnValue(null);
        }
    }

    @ModifyVariable(
            method = "renderLabelIfPresent(Lnet/minecraft/client/render/entity/state/EntityRenderState;Lnet/minecraft/text/Text;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
            at = @At("HEAD"),
            argsOnly = true,
            ordinal = 0,
            require = 0
    )
    private Text linkenvisuals$sanitizeSelfLabel(Text text, EntityRenderState state, Text originalText, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light) {
        if (text == null) return null;
        LinkenVisuals instance = LinkenVisuals.getInstance();
        MinecraftClient client = MinecraftClient.getInstance();
        if (instance == null || client == null || client.player == null) {
            return text;
        }
        SelfNametags selfNametags = instance.getModuleManager().getModule(SelfNametags.class);
        if (selfNametags == null || !selfNametags.isToggle()) {
            return text;
        }
        String selfName = client.player.getGameProfile().getName();
        if (selfName == null || selfName.isBlank()) {
            return text;
        }
        String plain = text.getString();
        if (plain == null || !plain.contains(selfName)) {
            return text;
        }
        return StreamerModeUtils.sanitizeSelfNametag(text);
    }
}
