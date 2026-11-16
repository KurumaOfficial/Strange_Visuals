package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Presses and drags on the survival inventory reach the inventory overlays first (ADR-0019);
 * the screen declares both here, above its container base.
 */
@Mixin(AbstractRecipeBookScreen.class)
public abstract class AbstractRecipeBookScreenMixin {

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void kuruma$press(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> callbackInfo) {
        if (RuntimeBridge.inventoryPress(this, event.x(), event.y(), event.button())) {
            callbackInfo.setReturnValue(true);
        }
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"))
    private void kuruma$drag(MouseButtonEvent event, double dragX, double dragY, CallbackInfoReturnable<Boolean> callbackInfo) {
        RuntimeBridge.inventoryDrag(this, event.x(), event.y(), event.button());
    }
}
