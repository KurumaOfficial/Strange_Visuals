package dev.kuruma.devtools.mixin;

import dev.kuruma.devtools.KurumaDevTools;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Emits one debug frame sample after every rendered frame.
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void kuruma$onFrame(DeltaTracker deltaTracker, boolean renderLevel, CallbackInfo callbackInfo) {
        KurumaDevTools.onFrame();
    }
}
