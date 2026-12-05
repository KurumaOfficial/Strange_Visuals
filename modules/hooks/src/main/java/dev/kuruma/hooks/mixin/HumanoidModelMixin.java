package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Lets a feature pose the arms, and a playing animation every part, once vanilla has posed a humanoid model. */
@Mixin(HumanoidModel.class)
abstract class HumanoidModelMixin {

    @Shadow
    @Final
    public ModelPart rightArm;

    @Shadow
    @Final
    public ModelPart leftArm;

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/HumanoidRenderState;)V", at = @At("TAIL"))
    private void kuruma$poseArms(HumanoidRenderState state, CallbackInfo ci) {
        RuntimeBridge.poseArms(state, rightArm, leftArm);
        RuntimeBridge.poseBody(state, (HumanoidModel<?>) (Object) this);
        RuntimeBridge.animateParts(state, (HumanoidModel<?>) (Object) this);
    }
}
