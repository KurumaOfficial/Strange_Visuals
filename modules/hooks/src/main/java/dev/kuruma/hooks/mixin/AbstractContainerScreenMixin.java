package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.ItemScrolling;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Fast item moving in container screens (ItemScroller): scroll, shift-click and shift-drag. */
@Mixin(AbstractContainerScreen.class)
abstract class AbstractContainerScreenMixin {

    @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
    private void kuruma$scroll(double x, double y, double horizontal, double vertical, CallbackInfoReturnable<Boolean> callback) {
        if (ItemScrolling.scroll((AbstractContainerScreen<?>) (Object) this, x, y, vertical)) {
            callback.setReturnValue(true);
        }
    }

    @Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true)
    private void kuruma$click(MouseButtonEvent event, boolean doubleClick, CallbackInfoReturnable<Boolean> callback) {
        if (ItemScrolling.click((AbstractContainerScreen<?>) (Object) this, event)) {
            callback.setReturnValue(true);
        }
    }

    @Inject(method = "mouseDragged", at = @At("HEAD"), cancellable = true)
    private void kuruma$drag(MouseButtonEvent event, double dragX, double dragY, CallbackInfoReturnable<Boolean> callback) {
        if (ItemScrolling.drag((AbstractContainerScreen<?>) (Object) this, event)) {
            callback.setReturnValue(true);
        }
    }
}
