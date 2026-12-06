package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.api.client.CapeLook;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.CapeLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets the waving cape (ADR-0473) draw a player's cape in place of the game's: asked only while {@link
 * OverrideSlots#CAPE_LOOK} is set; when it answers {@code false} the game's cape layer goes on as usual. A player drawn as a
 * character (ADR-0482) has no cape.
 */
@Mixin(CapeLayer.class)
abstract class CapeLayerMixin {

    @Inject(method = "submit(Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;"
        + "ILnet/minecraft/client/renderer/entity/state/AvatarRenderState;FF)V", at = @At("HEAD"), cancellable = true)
    private void kuruma$capeLook(PoseStack pose, SubmitNodeCollector collector, int light, AvatarRenderState state,
                                 float yRot, float xRot, CallbackInfo callback) {
        if (RuntimeBridge.character(state)) {
            callback.cancel();
            return;
        }
        CapeLook look = RuntimeBridge.override(OverrideSlots.CAPE_LOOK);
        if (look != null && look.submit(pose, collector, light, state)) {
            callback.cancel();
        }
    }
}
