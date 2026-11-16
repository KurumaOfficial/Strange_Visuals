package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Lets features change the camera's environment values, such as the sky colour, as the sky and the
 * atmospheric fog read them.
 */
@Mixin(EnvironmentAttributeProbe.class)
public abstract class EnvironmentAttributeProbeMixin {

    @Shadow
    Level level;

    @ModifyReturnValue(method = "getValue", at = @At("RETURN"))
    private Object kuruma$environmentValue(Object value, EnvironmentAttribute<?> attribute, float partialTick) {
        return RuntimeBridge.environmentValue(attribute, value, level, partialTick);
    }
}
