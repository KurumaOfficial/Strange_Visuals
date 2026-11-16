package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.FreeLookCamera;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Sends mouse turns to the free-look camera instead of the player while it is held. */
@Mixin(MouseHandler.class)
abstract class MouseHandlerMixin {

    @WrapOperation(method = "turnPlayer", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;turn(DD)V"))
    private void kuruma$turn(LocalPlayer player, double yaw, double pitch, Operation<Void> original) {
        FreeLookCamera free = RuntimeBridge.override(OverrideSlots.FREE_LOOK);
        if (free != null) {
            free.turn(yaw, pitch);
        } else {
            original.call(player, yaw, pitch);
        }
    }
}
