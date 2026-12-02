package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.ScreenOverlay;
import dev.kuruma.api.start.PausePanelHost;
import dev.kuruma.api.start.StartScreens;
import dev.kuruma.hooks.gui.PauseCosmetics;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Draws the screen overlay ({@link OverrideSlots#SCREEN_OVERLAY}) over every screen, last, leaves out
 * the dimming behind container screens when it is hidden, and gives a start screen style's pause menu
 * the cosmetic panel after each layout.
 */
@Mixin(Screen.class)
abstract class ScreenMixin {

    @Shadow
    public int width;

    @Shadow
    public int height;

    @Shadow
    protected abstract void renderBlurredBackground(GuiGraphics graphics);

    /**
     * Gives a menu the chosen start screen style's backdrop in place of vanilla's: its panorama, vanilla's
     * blur over it, its darkening (ADR-0232). Only the menus the style claims; the rest stay vanilla's.
     */
    @Inject(method = "renderBackground", at = @At("HEAD"), cancellable = true)
    private void kuruma$backdrop(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        StartScreens start = RuntimeBridge.startScreens();
        Screen screen = (Screen) (Object) this;
        if (start != null && start.paintsBackdrop(screen)) {
            start.renderPanorama(graphics, width, height, partialTick);
            if (start.blursBackdrop(screen)) {
                renderBlurredBackground(graphics);
            }
            start.renderDarkening(graphics, 0, 0, width, height);
            callback.cancel();
        }
    }

    @Inject(method = "renderTransparentBackground", at = @At("HEAD"), cancellable = true)
    private void kuruma$containerBackground(GuiGraphics graphics, CallbackInfo callback) {
        if ((Object) this instanceof AbstractContainerScreen<?>
            && RuntimeBridge.hideVanillaOverlay(OverlayEffect.CONTAINER_BACKGROUND)) {
            callback.cancel();
        }
    }

    @Inject(method = "init(II)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screens/Screen;init()V",
        shift = At.Shift.AFTER))
    private void kuruma$firstLayout(int width, int height, CallbackInfo callback) {
        kuruma$pausePanel();
    }

    @Inject(method = "rebuildWidgets", at = @At("TAIL"))
    private void kuruma$relayout(CallbackInfo callback) {
        kuruma$pausePanel();
    }

    /** Hands a start screen style's pause menu the cosmetic panel vanilla's pause menu has. */
    private void kuruma$pausePanel() {
        if ((Object) this instanceof PausePanelHost host) {
            Screen screen = (Screen) (Object) this;
            PauseCosmetics.attach(host, screen.width, screen.height);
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
