package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.InterfaceMotion;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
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
 * Container screen hooks: the hovered item's preview (ShulkerPreview), the item highlights under
 * the items the slots draw, and the inventory motion: slot and carried-item scales, the screen
 * contents growing open and shrinking shut (a close is held until they have), and the light from
 * a clicked slot (ADR-0193).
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
    @Unique private boolean kuruma$screenScaled;
    @Unique private boolean kuruma$closeForReal;
    @Unique private boolean kuruma$scaleStepped;
    @Unique private float kuruma$scale = 1.0f;

    // The container's own picture (renderBg, inside renderBackground) and its contents
    // (renderContents) grow together; the dimmed or blurred screen behind stays whole. Not
    // render: the recipe-book screens (inventory, crafting, furnaces) draw through their own
    // render, which calls both of these but not this class's render.
    @WrapOperation(method = "renderBackground", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/screens/inventory/AbstractContainerScreen;renderBg(Lnet/minecraft/client/gui/GuiGraphics;FII)V"))
    private void kuruma$growBackground(AbstractContainerScreen<?> screen, GuiGraphics graphics, float partialTick, int mouseX,
                                       int mouseY, Operation<Void> original) {
        boolean scaled = kuruma$pushContainerScale(graphics);
        original.call(screen, graphics, partialTick, mouseX, mouseY);
        if (scaled) {
            graphics.pose().popMatrix();
        }
    }

    @Inject(method = "renderContents", at = @At("HEAD"))
    private void kuruma$containerOpening(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        kuruma$screenScaled = kuruma$pushContainerScale(graphics);
    }

    /** Steps the opening once a frame (at whichever of the two comes first) and pushes its scale. */
    @Unique
    private boolean kuruma$pushContainerScale(GuiGraphics graphics) {
        if (!kuruma$scaleStepped) {
            InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
            kuruma$scale = motion == null ? 1.0f : motion.containerScale((Screen) (Object) this);
            kuruma$scaleStepped = true;
        }
        if (kuruma$scale == 1.0f) {
            return false;
        }
        float centerX = graphics.guiWidth() * 0.5f;
        float centerY = graphics.guiHeight() * 0.5f;
        graphics.pose().pushMatrix().translate(centerX, centerY).scale(kuruma$scale).translate(-centerX, -centerY);
        return true;
    }

    @Inject(method = "renderContents", at = @At("RETURN"))
    private void kuruma$containerClosing(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        if (kuruma$screenScaled) {
            graphics.pose().popMatrix();
            kuruma$screenScaled = false;
        }
        kuruma$scaleStepped = false;
        InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        if (motion != null && motion.containerCloseDone((Screen) (Object) this)) {
            kuruma$closeForReal = true;
            ((Screen) (Object) this).onClose();
        }
    }

    @Inject(method = "onClose", at = @At("HEAD"), cancellable = true)
    private void kuruma$holdClose(CallbackInfo ci) {
        if (kuruma$closeForReal) {
            return;
        }
        InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        if (motion != null && motion.holdContainerClose((Screen) (Object) this)) {
            ci.cancel();
        }
    }

    @Inject(method = "removed", at = @At("HEAD"))
    private void kuruma$forgetClose(CallbackInfo ci) {
        kuruma$closeForReal = false;
        InterfaceMotion motion = RuntimeBridge.override(OverrideSlots.INTERFACE_MOTION);
        if (motion != null) {
            motion.containerRemoved((Screen) (Object) this);
        }
    }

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

    /** The tint goes under the stack the slot really shows: a drag's preview or a split half too. */
    @WrapOperation(method = "renderSlot", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;renderItem(Lnet/minecraft/world/item/ItemStack;III)V"))
    private void kuruma$highlightItem(GuiGraphics graphics, ItemStack stack, int x, int y, int seed,
                                      Operation<Void> original) {
        RuntimeBridge.highlightSlotItem(graphics, stack, x, y);
        original.call(graphics, stack, x, y, seed);
    }

    @WrapOperation(method = "renderSlot", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/GuiGraphics;renderFakeItem(Lnet/minecraft/world/item/ItemStack;III)V"))
    private void kuruma$highlightFakeItem(GuiGraphics graphics, ItemStack stack, int x, int y, int seed,
                                          Operation<Void> original) {
        RuntimeBridge.highlightSlotItem(graphics, stack, x, y);
        original.call(graphics, stack, x, y, seed);
    }

    @Inject(method = "renderSlot", at = @At("RETURN"))
    private void kuruma$restoreSlotScale(GuiGraphics graphics, Slot slot, int mouseX, int mouseY, CallbackInfo ci) {
        if (kuruma$slotScaled) {
            graphics.pose().popMatrix();
        }
        float burst = kuruma$inventoryMotion == null ? -1.0f : kuruma$inventoryMotion.slotBurst(slot.index);
        if (burst >= 0.0f) {
            RuntimeBridge.slotBurst(graphics, slot.x + 8.0f, slot.y + 8.0f, burst);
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
}
