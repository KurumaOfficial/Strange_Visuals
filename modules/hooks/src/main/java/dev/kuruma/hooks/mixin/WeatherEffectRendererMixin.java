package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.WeatherRenderState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherEffectRenderer.class)
abstract class WeatherEffectRendererMixin {

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$precipitation(MultiBufferSource buffers, Vec3 camera, WeatherRenderState state, CallbackInfo callbackInfo) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.PRECIPITATION)) {
            callbackInfo.cancel();
        }
    }
}
