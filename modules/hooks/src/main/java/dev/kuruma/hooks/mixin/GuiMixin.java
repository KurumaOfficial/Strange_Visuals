package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.HudRenderer;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Draws the client's HUD after the vanilla one. Inert until the runtime is ready. */
@Mixin(Gui.class)
public abstract class GuiMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void kuruma$hud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        HudRenderer hud = KurumaRuntime.services().get(HudRenderer.class).orElse(null);
        if (hud != null) {
            hud.render(graphics);
        }
    }
}
