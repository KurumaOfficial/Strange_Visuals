package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.api.client.OverrideSlots.WeatherLevels;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.VisualWeatherEnvironment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.WeatherRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherEffectRenderer.class)
abstract class WeatherEffectRendererMixin {

    @WrapOperation(method = "extractRenderState", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/level/Level;getRainLevel(F)F"))
    private float kuruma$visualRain(Level level, float partialTick, Operation<Float> vanilla) {
        WeatherLevels weather = VisualWeatherEnvironment.active(level);
        return weather == null ? vanilla.call(level, partialTick) : weather.precipitation();
    }

    @ModifyReturnValue(method = "getPrecipitationAt", at = @At("RETURN"))
    private Biome.Precipitation kuruma$visualSnow(Biome.Precipitation precipitation, Level level, BlockPos pos) {
        WeatherLevels weather = VisualWeatherEnvironment.active(level);
        return weather != null && weather.snow() && precipitation == Biome.Precipitation.RAIN
            ? Biome.Precipitation.SNOW : precipitation;
    }

    @WrapOperation(method = "tickRainParticles", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/multiplayer/ClientLevel;getRainLevel(F)F"))
    private float kuruma$rainPresentation(ClientLevel level, float partialTick, Operation<Float> vanilla) {
        WeatherLevels weather = VisualWeatherEnvironment.active(level);
        return weather == null ? vanilla.call(level, partialTick) : weather.rain();
    }

    /** Vanilla's drops and smoke over the ground: the shader weather draws its own splashes (ADR-0369); sounds stay vanilla's. */
    @WrapOperation(method = "tickRainParticles", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/multiplayer/ClientLevel;addParticle(Lnet/minecraft/core/particles/ParticleOptions;DDDDDD)V"))
    private void kuruma$groundSplash(ClientLevel level, ParticleOptions particle, double x, double y, double z, double dx, double dy,
                                     double dz, Operation<Void> vanilla) {
        if (!RuntimeBridge.shaderWeather()) {
            vanilla.call(level, particle, x, y, z, dx, dy, dz);
        }
    }

    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    private void kuruma$precipitation(MultiBufferSource buffers, Vec3 camera, WeatherRenderState state, CallbackInfo callbackInfo) {
        // The eighth style's rain draws its own drops (ADR-0290).
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.PRECIPITATION)
            || RuntimeBridge.ownDownpour()) {
            callbackInfo.cancel();
        }
    }
}
