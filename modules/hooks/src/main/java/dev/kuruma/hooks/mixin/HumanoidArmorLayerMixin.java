package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Leaves out worn armour while it is hidden, and on a player drawn as a character (ADR-0482). */
@Mixin(HumanoidArmorLayer.class)
abstract class HumanoidArmorLayerMixin {

    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;"
        + "ILnet/minecraft/client/renderer/entity/state/HumanoidRenderState;FF)V", at = @At("HEAD"), cancellable = true)
    private void kuruma$hide(PoseStack pose, SubmitNodeCollector collector, int light, HumanoidRenderState state,
                             float yaw, float pitch, CallbackInfo callback) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.ARMOR) || RuntimeBridge.character(state)) {
            callback.cancel();
        }
    }
}
