package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.api.client.OverrideSlots.HiddenOverlays;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.runtime.KurumaRuntime;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.render.hud.HotbarSelection;
import java.util.Locale;
import net.minecraft.client.AttackIndicatorStatus;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * The client's part of the vanilla HUD: its own elements are drawn at the end of {@code render},
 * over vanilla's, in the same GUI pass; and each vanilla part the client takes over is cancelled at
 * the head of the method that draws it. When nothing is taken over the vanilla path runs untouched.
 */
@Mixin(Gui.class)
public abstract class GuiMixin {

    @Shadow @Final
    private PlayerTabOverlay tabList;

    @Unique
    private boolean kuruma$tabPending;

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$beginHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        kuruma$tabPending = false;
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$renderHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        RuntimeBridge.renderHud(graphics);
        if (kuruma$tabPending) {
            RuntimeBridge.drawActiveTab(tabList, graphics);
        }
    }

    // The player list stays above the client's HUD cards in every layout, as it does above vanilla's
    // HUD (ADR-0465): it is drawn after them, on its own stratum. Before the runtime is up there are
    // no cards and the vanilla call runs where it is.
    @WrapWithCondition(method = "renderTabList", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/components/PlayerTabOverlay;render(Lnet/minecraft/client/gui/GuiGraphics;ILnet/minecraft/world/scores/Scoreboard;Lnet/minecraft/world/scores/Objective;)V"))
    private boolean kuruma$showTabNow(PlayerTabOverlay tab, GuiGraphics graphics, int width, Scoreboard scoreboard,
                                      Objective objective) {
        if (!KurumaRuntime.isReady()) {
            return true;
        }
        kuruma$tabPending = true;
        return false;
    }

    @Inject(method = "renderTabList", at = @At("TAIL"))
    private void kuruma$foldingTab(GuiGraphics graphics, DeltaTracker delta, CallbackInfo ci) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        if (RuntimeBridge.override(OverrideSlots.TAB_VIEW) != null) {
            kuruma$tabPending |= RuntimeBridge.style4TabClosing();
        } else {
            kuruma$tabPending |= RuntimeBridge.tabClosing();
        }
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
        if (hidden(VanillaHudElement.HOTBAR) || RuntimeBridge.hideVanillaOverlay(OverlayEffect.HOTBAR_SLOTS)) {
            callbackInfo.cancel();
        }
    }

    @ModifyArg(method = "renderItemHotbar",
        slice = @Slice(from = @At(value = "FIELD",
            target = "Lnet/minecraft/client/gui/Gui;HOTBAR_SELECTION_SPRITE:Lnet/minecraft/resources/Identifier;")),
        at = @At(value = "INVOKE", ordinal = 0, target = "Lnet/minecraft/client/gui/GuiGraphics;blitSprite"
            + "(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;IIII)V"),
        index = 2)
    private int kuruma$hotbarSelection(int x, @Local(index = 3) Player player) {
        int selected = player.getInventory().getSelectedSlot();
        return x + Math.round((HotbarSelection.position(player, selected, selected) - selected) * 20);
    }

    @Inject(method = "renderChat", at = @At("HEAD"), cancellable = true)
    private void kuruma$inactiveChat(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo ci) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.INACTIVE_CHAT)) {
            ci.cancel();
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
        if (hidden(VanillaHudElement.STATUS_EFFECTS) || RuntimeBridge.hideVanillaOverlay(OverlayEffect.STATUS_EFFECTS)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderBossOverlay", at = @At("HEAD"), cancellable = true)
    private void kuruma$bossBars(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (hidden(VanillaHudElement.BOSS_BARS) || RuntimeBridge.hideVanillaOverlay(OverlayEffect.BOSS_BARS)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderAirBubbles", at = @At("HEAD"), cancellable = true)
    private void kuruma$bubbles(GuiGraphics graphics, Player player, int x, int y, int height, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.AIR_BUBBLES)) {
            callbackInfo.cancel();
        }
    }

    /** The saturation row sits where vanilla's air bubbles do: they ride a row higher while it is drawn (ADR-0434). */
    @ModifyVariable(method = "renderAirBubbles", at = @At("HEAD"), argsOnly = true, ordinal = 1)
    private int kuruma$bubblesOverSaturation(int y) {
        return Boolean.TRUE.equals(RuntimeBridge.override(OverrideSlots.AIR_BUBBLES_LIFT)) ? y - 10 : y;
    }

    @Inject(method = "renderVignette", at = @At("HEAD"), cancellable = true)
    private void kuruma$vignette(GuiGraphics graphics, Entity player, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.VIGNETTE)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "renderConfusionOverlay", at = @At("HEAD"), cancellable = true)
    private void kuruma$nausea(GuiGraphics graphics, float strength, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.NAUSEA)) {
            callbackInfo.cancel();
        }
    }

    // The constants are compared with the player's option. No option value matches null.
    @ModifyExpressionValue(method = "renderCrosshair", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/AttackIndicatorStatus;CROSSHAIR:Lnet/minecraft/client/AttackIndicatorStatus;"))
    private AttackIndicatorStatus kuruma$crosshairAttackIndicator(AttackIndicatorStatus indicator) {
        return RuntimeBridge.hideVanillaOverlay(OverlayEffect.ATTACK_INDICATOR) ? null : indicator;
    }

    @ModifyExpressionValue(method = "renderItemHotbar", at = @At(value = "FIELD",
        target = "Lnet/minecraft/client/AttackIndicatorStatus;HOTBAR:Lnet/minecraft/client/AttackIndicatorStatus;"))
    private AttackIndicatorStatus kuruma$hotbarAttackIndicator(AttackIndicatorStatus indicator) {
        return RuntimeBridge.hideVanillaOverlay(OverlayEffect.ATTACK_INDICATOR) ? null : indicator;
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

    @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
    private void kuruma$portal(GuiGraphics graphics, float strength, CallbackInfo callbackInfo) {
        HiddenOverlays hidden = RuntimeBridge.override(OverrideSlots.HIDDEN_OVERLAYS);
        if (hidden != null && hidden.portal()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "displayScoreboardSidebar", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideScoreboard(GuiGraphics graphics, Objective objective, CallbackInfo callbackInfo) {
        HiddenOverlays hidden = RuntimeBridge.override(OverrideSlots.HIDDEN_OVERLAYS);
        if (hidden != null && hidden.scoreboard()) {
            callbackInfo.cancel();
        }
    }

    /** The carved pumpkin's view is a texture overlay whose path names the pumpkin. */
    @Inject(method = "renderTextureOverlay", at = @At("HEAD"), cancellable = true)
    private void kuruma$pumpkin(GuiGraphics graphics, Identifier texture, float alpha,
        CallbackInfo callbackInfo) {
        HiddenOverlays hidden = RuntimeBridge.override(OverrideSlots.HIDDEN_OVERLAYS);
        if (hidden != null && hidden.pumpkin() && texture != null
            && texture.getPath().toLowerCase(Locale.ROOT).contains("pumpkin")) {
            callbackInfo.cancel();
        }
    }

    private static boolean hidden(VanillaHudElement element) {
        if (!KurumaRuntime.isReady()) {
            return false;
        }
        return KurumaRuntime.services().require(VanillaHud.class).isHidden(element);
    }

    @Redirect(method = "renderHotbarAndDecorations", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;renderBackground(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"))
    private void kuruma$contextualBackground(ContextualBarRenderer renderer, GuiGraphics graphics, DeltaTracker deltaTracker) {
        if (!hidden(VanillaHudElement.CONTEXTUAL_BAR)) {
            renderer.renderBackground(graphics, deltaTracker);
        }
    }

    @Redirect(method = "renderHotbarAndDecorations", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V"))
    private void kuruma$contextualBar(ContextualBarRenderer renderer, GuiGraphics graphics, DeltaTracker deltaTracker) {
        if (!hidden(VanillaHudElement.CONTEXTUAL_BAR)) {
            renderer.render(graphics, deltaTracker);
        }
    }

    @Redirect(method = "renderHotbarAndDecorations", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/gui/contextualbar/ContextualBarRenderer;renderExperienceLevel(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;I)V"))
    private void kuruma$experienceLevel(GuiGraphics graphics, Font font, int level) {
        if (!hidden(VanillaHudElement.CONTEXTUAL_BAR)) {
            ContextualBarRenderer.renderExperienceLevel(graphics, font, level);
        }
    }
}
