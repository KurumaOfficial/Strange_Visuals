package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The client's part of the vanilla HUD: its own elements are drawn at the end of {@code render},
 * over vanilla's, in the same GUI pass; and each vanilla part the client takes over is cancelled at
 * the head of the method that draws it. When nothing is taken over the vanilla path runs untouched.
 */
@Mixin(Gui.class)
public abstract class GuiMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$renderHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        RuntimeBridge.renderHud(graphics);
    }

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

    @Inject(method = "renderEffects", at = @At("HEAD"), cancellable = true)
    private void kuruma$effects(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.STATUS_EFFECTS)) {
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
        return KurumaRuntime.services().require(VanillaHud.class).isHidden(element);
    }
}
