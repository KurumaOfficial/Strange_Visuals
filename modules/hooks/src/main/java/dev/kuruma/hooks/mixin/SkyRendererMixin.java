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
}
