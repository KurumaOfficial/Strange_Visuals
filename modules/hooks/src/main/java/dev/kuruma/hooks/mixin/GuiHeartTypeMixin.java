package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.hooks.RuntimeBridge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** Shows the player's withered hearts as ordinary ones while that is wanted. */
@Mixin(targets = "net.minecraft.client.gui.Gui$HeartType")
abstract class GuiHeartTypeMixin {

    @ModifyExpressionValue(method = "forPlayer", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/entity/player/Player;hasEffect(Lnet/minecraft/core/Holder;)Z", ordinal = 1))
    private static boolean kuruma$noWitheredHearts(boolean withered) {
        return withered && !RuntimeBridge.hideVanillaOverlay(OverlayEffect.WITHER_HEARTS);
    }
}
