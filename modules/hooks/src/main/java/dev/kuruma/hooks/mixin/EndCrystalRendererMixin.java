package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.CrystalLook;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.object.crystal.EndCrystalModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.CameraRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets a feature draw end crystals ({@link OverrideSlots#CRYSTAL_LOOK}): the model's submission
 * and the scale before it are its; vanilla's beam and name stay.
 */
@Mixin(EndCrystalRenderer.class)
abstract class EndCrystalRendererMixin {

    @Shadow
    @Final
    private EndCrystalModel model;

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V", ordinal = 0, shift = At.Shift.AFTER))
    private void kuruma$look(EndCrystalRenderState state, PoseStack pose, SubmitNodeCollector collector, CameraRenderState camera,
                             CallbackInfo callbackInfo) {
        CrystalLook look = RuntimeBridge.override(OverrideSlots.CRYSTAL_LOOK);
        if (look != null) {
            look.submit(state, pose, collector, model, state.lightCoords);
            // Vanilla's own scale then sends the model nowhere: its submission is skipped below.
        }
    }

    @WrapOperation(method = "submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SubmitNodeCollector;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/rendertype/RenderType;IIILnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;)V"))
    private void kuruma$skipModel(SubmitNodeCollector collector, Model<?> submitted, Object state, PoseStack pose, RenderType type,
                                  int light, int overlay, int color, ModelFeatureRenderer.CrumblingOverlay crumbling,
                                  Operation<Void> original) {
        if (RuntimeBridge.override(OverrideSlots.CRYSTAL_LOOK) == null) {
            original.call(collector, submitted, state, pose, type, light, overlay, color, crumbling);
        }
    }
}
