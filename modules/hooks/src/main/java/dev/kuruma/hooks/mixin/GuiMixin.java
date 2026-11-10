package dev.kuruma.hooks.mixin;

import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Suppresses vanilla HUD layers that a Kuruma feature replaces.
 *
 * <p>Every hook checks a volatile service mask and is a no-op while the owning feature is disabled.
 * The mixin contains no feature state; ownership lives in {@code kuruma-features-hud}.</p>
 */
@Mixin(Gui.class)
public abstract class GuiMixin {
    @Inject(method = "renderItemHotbar", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaHotbar(
        GuiGraphics graphics,
        DeltaTracker deltaTracker,
        CallbackInfo callbackInfo
    ) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.HOTBAR)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderPlayerHealth", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaStatusBars(GuiGraphics graphics, CallbackInfo callbackInfo) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.STATUS_BARS)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaCrosshair(
        GuiGraphics graphics,
        DeltaTracker deltaTracker,
        CallbackInfo callbackInfo
    ) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.CROSSHAIR)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaScoreboard(
        GuiGraphics graphics,
        DeltaTracker deltaTracker,
        CallbackInfo callbackInfo
    ) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.SCOREBOARD)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderSelectedItemName", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaSelectedItemName(
        GuiGraphics graphics,
        CallbackInfo callbackInfo
    ) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.SELECTED_ITEM_NAME)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaOverlayMessage(
        GuiGraphics graphics,
        DeltaTracker deltaTracker,
        CallbackInfo callbackInfo
    ) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.OVERLAY_MESSAGE)) {
            callbackInfo.cancel();
        }
    }

    @Redirect(
        method = "renderHotbarAndDecorations",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;"
                + "renderExperienceLevel(Lnet/minecraft/client/gui/GuiGraphics;"
                + "Lnet/minecraft/client/gui/Font;I)V"
        )
    )
    private static void kuruma$hideVanillaExperienceLevel(
        GuiGraphics graphics,
        Font font,
        int level
    ) {
        if (!KurumaCore.isVanillaHudHidden(VanillaHudElement.EXPERIENCE_LEVEL)) {
            ContextualBarRenderer.renderExperienceLevel(graphics, font, level);
        }
    }
}
