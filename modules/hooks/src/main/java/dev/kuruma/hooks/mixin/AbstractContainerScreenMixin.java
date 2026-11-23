package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.ItemScrolling;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Container screen hooks: the hovered item's preview (ShulkerPreview) and fast item moving
 * (ItemScroller): scroll, shift-click and shift-drag.
 */
@Mixin(AbstractContainerScreen.class)
abstract class AbstractContainerScreenMixin {

    @org.spongepowered.asm.mixin.Shadow
    protected net.minecraft.world.inventory.Slot hoveredSlot;

    @Inject(method = "renderBackground", at = @At("HEAD"))
    private void kuruma$inventoryBlur(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (RuntimeBridge.inventoryBlur(this)) {
            graphics.blurBeforeThisStratum();
        }
    }

    /**
     * Every container screen asks for its tooltip once a frame, the recipe-book screens too (they
     * draw themselves without the base screen's {@code render}): the preview is drawn there, and
     * replaces the tooltip of the stacks it previews.
     */
    @Inject(method = "renderTooltip", at = @At("HEAD"), cancellable = true)
    private void kuruma$preview(net.minecraft.client.gui.GuiGraphics graphics, int mouseX, int mouseY,
                                org.spongepowered.asm.mixin.injection.callback.CallbackInfo callback) {
        dev.kuruma.hooks.RuntimeBridge.renderItemPreview(graphics, hoveredSlot, mouseX, mouseY);
        if (dev.kuruma.hooks.RuntimeBridge.previewReplacesTooltip(hoveredSlot)) {
            callback.cancel();
        }
    }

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
