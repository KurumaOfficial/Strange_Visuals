package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.InterfaceMotion;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.ItemScrolling;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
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

    @Shadow protected Slot hoveredSlot;
    @Shadow @Final protected AbstractContainerMenu menu;
    @Shadow private ItemStack draggingItem;
    @Unique private InterfaceMotion kuruma$inventoryMotion;
    @Unique private boolean kuruma$inventoryFramePrepared;
    @Unique private boolean kuruma$slotScaled;
    @Unique private boolean kuruma$cursorScaled;

    @Inject(method = "renderSlots", at = @At("HEAD"))
    private void kuruma$inventoryFrame(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
        kuruma$prepareItemMotion(hoveredSlot == null ? -1 : hoveredSlot.index);
    }

    @Unique
    private void kuruma$prepareItemMotion(int focusedSlot) {
        kuruma$inventoryFramePrepared = true;
        InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        kuruma$inventoryMotion = motion != null && motion.inventoryFrame((AbstractContainerScreen<?>) (Object) this,
            focusedSlot, !draggingItem.isEmpty() || !menu.getCarried().isEmpty()) ? motion : null;
    }

    @Inject(method = "renderSlot", at = @At("HEAD"))
    private void kuruma$slotScale(GuiGraphics graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        kuruma$slotScaled = kuruma$inventoryMotion != null
            && kuruma$inventoryMotion.pushInventoryItem(graphics.pose(), slot.index, slot.x + 8.0f, slot.y + 8.0f);
    }

    @Inject(method = "renderSlot", at = @At("RETURN"))
    private void kuruma$restoreSlotScale(GuiGraphics graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (kuruma$slotScaled) {
            graphics.pose().popMatrix();
        }
    }

    @Inject(method = "renderCarriedItem", at = @At("HEAD"))
    private void kuruma$carriedScale(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
        // A narrow recipe book hides the slots but still draws the item on the cursor.
        if (!kuruma$inventoryFramePrepared) {
            kuruma$prepareItemMotion(-1);
        }
        kuruma$cursorScaled = kuruma$inventoryMotion != null
            && kuruma$inventoryMotion.pushInventoryItem(graphics.pose(), -1, mouseX, mouseY);
    }

    @Inject(method = "renderCarriedItem", at = @At("RETURN"))
    private void kuruma$restoreCarriedScale(GuiGraphics graphics, int mouseX, int mouseY, CallbackInfo ci) {
        if (kuruma$cursorScaled) {
            graphics.pose().popMatrix();
        }
        kuruma$inventoryMotion = null;
        kuruma$inventoryFramePrepared = false;
    }

    @Inject(method = "onMouseClickAction", at = @At("HEAD"))
    private void kuruma$inventorySlotAction(Slot slot, ClickType action, CallbackInfo ci) {
        InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        if (motion != null && slot != null) {
            motion.inventorySlotClicked((AbstractContainerScreen<?>) (Object) this, slot.index);
        }
    }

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
