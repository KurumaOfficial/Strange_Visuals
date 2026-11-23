package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kuruma.api.client.OverrideSlots.VisualWeather;
import dev.kuruma.hooks.RuntimeBridge;
import dev.kuruma.hooks.VisualWeatherEnvironment;
import java.util.Map;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Lets features change the camera's environment values, such as the sky colour, as the sky and the
 * atmospheric fog read them.
 */
@Mixin(EnvironmentAttributeProbe.class)
public abstract class EnvironmentAttributeProbeMixin {

    @Shadow
    Level level;

    @Shadow @Final
    private Map<EnvironmentAttribute<?>, ?> valueProbes;

    @Unique
    private VisualWeather kuruma$weather;

    @Inject(method = "getValue", at = @At("HEAD"))
    private void kuruma$weatherModeChanged(EnvironmentAttribute<?> attribute, float partialTick,
                                           CallbackInfoReturnable<Object> callbackInfo) {
        if (!VisualWeatherEnvironment.affects(attribute)) {
            return;
        }
        VisualWeather weather = VisualWeatherEnvironment.active(level);
        if (kuruma$weather != weather) {
            kuruma$weather = weather;
            valueProbes.keySet().removeIf(VisualWeatherEnvironment::affects);
        }
    }

    @ModifyReturnValue(method = "getValue", at = @At("RETURN"))
    private Object kuruma$environmentValue(Object value, EnvironmentAttribute<?> attribute, float partialTick) {
        return RuntimeBridge.environmentValue(attribute, value, level, partialTick);
    }
}
