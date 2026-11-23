package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.ScreenOverlay;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Draws the screen overlay ({@link OverrideSlots#SCREEN_OVERLAY}) over every screen, last, and
 * leaves out the dimming behind container screens when it is hidden.
 */
@Mixin(Screen.class)
abstract class ScreenMixin {

    @Inject(method = "renderTransparentBackground", at = @At("HEAD"), cancellable = true)
    private void kuruma$containerBackground(GuiGraphics graphics, CallbackInfo callback) {
        if ((Object) this instanceof AbstractContainerScreen<?>
            && RuntimeBridge.hideVanillaOverlay(OverlayEffect.CONTAINER_BACKGROUND)) {
            callback.cancel();
        }
    }

    @Inject(method = "renderWithTooltipAndSubtitles", at = @At("TAIL"))
    private void kuruma$overlay(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        ScreenOverlay overlay = RuntimeBridge.override(OverrideSlots.SCREEN_OVERLAY);
        if (overlay != null) {
            graphics.nextStratum();
            overlay.render(graphics, mouseX, mouseY);
        }
    }
}
