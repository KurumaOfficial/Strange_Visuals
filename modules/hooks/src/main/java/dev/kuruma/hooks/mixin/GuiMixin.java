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

/**
 * Draws the client HUD on top of the vanilla one.
 *
 * <p>The injection sits at the tail of {@code Gui.render}: vanilla submits its own elements first,
 * so the client's panels land above them in the same GUI pass. The renderer is resolved once and
 * cached, because a lookup allocates an {@code Optional} and this runs every frame.
 */
@Mixin(Gui.class)
public abstract class GuiMixin {

    private static HudRenderer kuruma$hudRenderer;

    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$renderHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        HudRenderer hud = kuruma$hudRenderer;
        if (hud == null) {
            hud = KurumaRuntime.services().get(HudRenderer.class).orElse(null);
            if (hud == null) {
                return;
            }
            kuruma$hudRenderer = hud;
        }
        hud.render(graphics);
    }
}
