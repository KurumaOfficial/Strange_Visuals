package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.hooks.VisualWeatherEnvironment;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(targets = "net.minecraft.world.attribute.EnvironmentAttributeProbe$ValueProbe")
abstract class EnvironmentValueProbeMixin {

    @WrapOperation(method = "getValueFromLevel", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/world/level/Level;environmentAttributes()Lnet/minecraft/world/attribute/EnvironmentAttributeSystem;"))
    private EnvironmentAttributeSystem kuruma$visualWeatherAttributes(Level level, Operation<EnvironmentAttributeSystem> vanilla,
                                                                     @Local(argsOnly = true) EnvironmentAttribute<?> attribute) {
        if (VisualWeatherEnvironment.affects(attribute)
            && level instanceof VisualWeatherEnvironment.Provider provider) {
            VisualWeather weather = VisualWeatherEnvironment.active(level);
            if (weather != null) {
                return provider.kuruma$visualWeatherAttributes(weather);
            }
        }
        return vanilla.call(level);
    }
}
