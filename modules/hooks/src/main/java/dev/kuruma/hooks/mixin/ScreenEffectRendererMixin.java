package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.VanillaHud;
import dev.kuruma.api.client.VanillaHudElement;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Stops the fire overlay from covering the screen.
 *
 * <p>The overlay is drawn by a private static method, so the hook cancels exactly that call and
 * leaves water, the block overlay and everything else untouched. With the bit clear nothing is
 * cancelled.
 */
@Mixin(ScreenEffectRenderer.class)
public abstract class ScreenEffectRendererMixin {

    @Inject(method = "renderFire", at = @At("HEAD"), cancellable = true)
    private static void kuruma$noFire(CallbackInfo callbackInfo) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        VanillaHud hud = KurumaRuntime.services().get(VanillaHud.class).orElse(null);
        if (hud != null && hud.isHidden(VanillaHudElement.FIRE_OVERLAY)) {
            callbackInfo.cancel();
        }
    }
}
