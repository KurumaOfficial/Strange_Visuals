package dev.kuruma.hooks.mixin;

import dev.kuruma.api.hud.VanillaHudElement;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Suppresses the spectator hotbar when a Kuruma feature replaces the normal hotbar.
 *
 * <p>Vanilla renders {@code SpectatorGui.renderHotbar} instead of {@code Gui.renderItemHotbar}
 * while spectating, so the regular hotbar hook alone would leave both bars visible.</p>
 */
@Mixin(SpectatorGui.class)
public abstract class SpectatorGuiMixin {
    @Inject(method = "renderHotbar", at = @At("HEAD"), cancellable = true)
    private void kuruma$hideVanillaSpectatorHotbar(
        GuiGraphics graphics,
        CallbackInfo callbackInfo
    ) {
        if (KurumaCore.isVanillaHudHidden(VanillaHudElement.HOTBAR)) {
            callbackInfo.cancel();
        }
    }
}
