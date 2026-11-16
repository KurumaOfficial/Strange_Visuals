package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.ScreenOverlay;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Draws the screen overlay ({@link OverrideSlots#SCREEN_OVERLAY}) over every screen, last. */
@Mixin(Screen.class)
abstract class ScreenMixin {

    @Inject(method = "renderWithTooltipAndSubtitles", at = @At("TAIL"))
    private void kuruma$overlay(GuiGraphics graphics, int mouseX, int mouseY, float partialTick, CallbackInfo callback) {
        ScreenOverlay overlay = RuntimeBridge.override(OverrideSlots.SCREEN_OVERLAY);
        if (overlay != null) {
            graphics.nextStratum();
            overlay.render(graphics, mouseX, mouseY);
        }
    }
}
