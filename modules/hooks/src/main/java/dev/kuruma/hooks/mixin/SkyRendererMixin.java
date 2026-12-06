package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;
import dev.kuruma.hooks.VisualWeatherEnvironment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SkyRenderer.class)
abstract class SkyRendererMixin {

    @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"))
    private float kuruma$weatherBrightness(ClientLevel level, float partialTick, Operation<Float> vanilla) {
        WeatherLevels weather = VisualWeatherEnvironment.active(level);
        return weather == null ? vanilla.call(level, partialTick) : weather.rain();
    }

    /** Paints a procedural sky over the sky disc just drawn, if one is set (SkyColor). */
    @org.spongepowered.asm.mixin.injection.Inject(method = "renderSkyDisc", at = @At("TAIL"))
    private void kuruma$skyShader(int color, org.spongepowered.asm.mixin.injection.callback.CallbackInfo callbackInfo) {
        dev.kuruma.hooks.RuntimeBridge.drawSkyShader();
    }

    /** The eighth style's sky has no sunrise glow (ADR-0216), nor a sky shader with its own sun (ADR-0496). */
    @org.spongepowered.asm.mixin.injection.Inject(method = "renderSunriseAndSunset", at = @At("HEAD"), cancellable = true)
    private void kuruma$noSunriseGlow(com.mojang.blaze3d.vertex.PoseStack pose, float sunAngle, int color,
                                      org.spongepowered.asm.mixin.injection.callback.CallbackInfo callbackInfo) {
        if (dev.kuruma.hooks.RuntimeBridge.style8SkyActive() || dev.kuruma.hooks.RuntimeBridge.skyShaderOwnsSun()) {
            callbackInfo.cancel();
        }
    }

    /**
     * Takes the sun's angle for a sky shader whose sun follows it, and leaves out the game's sun, moon and stars under a
     * sky shader that paints its own (ADR-0496).
     */
    @org.spongepowered.asm.mixin.injection.Inject(method = "renderSunMoonAndStars", at = @At("HEAD"), cancellable = true)
    private void kuruma$ownSun(com.mojang.blaze3d.vertex.PoseStack pose, float sunAngle, float moonAngle, float starAngle,
                               net.minecraft.world.level.MoonPhase phase, float rain, float stars,
                               org.spongepowered.asm.mixin.injection.callback.CallbackInfo callbackInfo) {
        dev.kuruma.render.ProceduralSky.sunAngle(sunAngle);
        if (dev.kuruma.hooks.RuntimeBridge.skyShaderOwnsSun()) {
            callbackInfo.cancel();
        }
    }

    /** Nor the dark disc below the horizon (ADR-0216). */
    @org.spongepowered.asm.mixin.injection.Inject(method = "renderDarkDisc", at = @At("HEAD"), cancellable = true)
    private void kuruma$noDarkDisc(org.spongepowered.asm.mixin.injection.callback.CallbackInfo callbackInfo) {
        if (dev.kuruma.hooks.RuntimeBridge.style8SkyActive()) {
            callbackInfo.cancel();
        }
    }
}
