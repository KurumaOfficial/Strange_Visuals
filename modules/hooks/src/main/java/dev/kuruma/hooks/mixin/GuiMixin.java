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
 * so the client's panels land above them in the same GUI pass. The renderer is looked up without
 * allocation; the registry is frozen before the runtime reports ready, so the lookup cannot fail.
 */
@Mixin(Gui.class)
public abstract class GuiMixin {

    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$renderHud(GuiGraphics graphics, DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        KurumaRuntime.services().require(HudRenderer.class).render(graphics);
    }
}
