package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.kuruma.hooks.VisualWeatherEnvironment;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.WeatherAttributes.WeatherAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(EnvironmentAttributeSystem.class)
abstract class EnvironmentAttributeSystemMixin {

    @WrapOperation(method = "addDefaultLayers", at = @At(value = "INVOKE", target =
        "Lnet/minecraft/world/attribute/WeatherAttributes;addBuiltinLayers(Lnet/minecraft/world/attribute/EnvironmentAttributeSystem$Builder;Lnet/minecraft/world/attribute/WeatherAttributes$WeatherAccess;)V"))
    private static void kuruma$visualWeatherLayer(EnvironmentAttributeSystem.Builder builder, WeatherAccess vanilla,
                                                   Operation<Void> original) {
        original.call(builder, VisualWeatherEnvironment.weatherAccess(builder, vanilla));
    }
}
