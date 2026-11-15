package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets the client take over vanilla HUD parts.
 *
 * <p>Each hook asks one bitmask. When nothing is hidden the call returns immediately and the vanilla
 * path runs untouched; when an element is hidden the vanilla method is cancelled at its head, before
 * it draws anything.
 */
@Mixin(Gui.class)
public abstract class GuiHudMixin {

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void kuruma$crosshair(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.CROSSHAIR)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderPlayerHealth", at = @At("HEAD"), cancellable = true)
    private void kuruma$playerHealth(GuiGraphics graphics, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.PLAYER_HEALTH)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderItemHotbar", at = @At("HEAD"), cancellable = true)
    private void kuruma$hotbar(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.HOTBAR)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void kuruma$scoreboard(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.SCOREBOARD)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderBossOverlay", at = @At("HEAD"), cancellable = true)
    private void kuruma$bossBars(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.BOSS_BARS)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderSelectedItemName", at = @At("HEAD"), cancellable = true)
    private void kuruma$selectedItemName(GuiGraphics graphics, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.SELECTED_ITEM_NAME)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderOverlayMessage", at = @At("HEAD"), cancellable = true)
    private void kuruma$overlayMessage(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.OVERLAY_MESSAGE)) {
            callbackInfo.cancel();
        }
    }

    private static boolean hidden(VanillaHudElement element) {
        if (!KurumaRuntime.isReady()) {
            return false;
        }
        VanillaHud hud = KurumaRuntime.services().get(VanillaHud.class).orElse(null);
        return hud != null && hud.isHidden(element);
    }
}
