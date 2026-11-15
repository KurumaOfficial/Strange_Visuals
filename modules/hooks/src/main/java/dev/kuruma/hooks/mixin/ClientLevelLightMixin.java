package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.LightOverride;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.attribute.EnvironmentAttributeMap;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Appends the client's own light colour layer to the environment attributes of the level.
 *
 * <p>1.21.11 treats light as an environment attribute; layers are assembled once per level in this
 * method, so one constant layer is enough and nothing is evaluated per frame.
 *
 * <p>With the colour off the builder is returned untouched.
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelLightMixin {

    @Inject(method = "addEnvironmentAttributeLayers", at = @At("RETURN"), cancellable = true)
    private void kuruma$light(EnvironmentAttributeSystem.Builder builder,
        CallbackInfoReturnable<EnvironmentAttributeSystem.Builder> callbackInfo) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        LightOverride light = KurumaRuntime.services().require(LightOverride.class);
        if (!light.customColor()) {
            return;
        }
        EnvironmentAttributeMap.Builder layer = EnvironmentAttributeMap.builder();
        layer.set(EnvironmentAttributes.SKY_LIGHT_COLOR, light.color());
        builder.addConstantLayer(layer.build());
        callbackInfo.setReturnValue(builder);
    }
}
