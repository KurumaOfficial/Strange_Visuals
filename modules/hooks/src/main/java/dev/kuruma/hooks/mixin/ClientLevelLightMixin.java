package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.LightColor;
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
 * Mixes the client's own sky-light colour into the environment attributes of the level.
 *
 * <p>1.21.11 no longer tints the lightmap with an option: light is an environment attribute, and
 * layers are assembled once per level in this method. Appending one constant layer is enough and
 * costs nothing per frame.
 *
 * <p>With no colour set the method returns the builder untouched, so vanilla attributes stay exactly
 * as they are.
 */
@Mixin(ClientLevel.class)
public abstract class ClientLevelLightMixin {

    @Inject(method = "addEnvironmentAttributeLayers", at = @At("RETURN"), cancellable = true)
    private void kuruma$lightColor(EnvironmentAttributeSystem.Builder builder,
        CallbackInfoReturnable<EnvironmentAttributeSystem.Builder> callbackInfo) {
        LightColor light = KurumaRuntime.isReady()
            ? KurumaRuntime.services().get(LightColor.class).orElse(null)
            : null;
        if (light == null || !light.isActive()) {
            return;
        }
        EnvironmentAttributeMap map = EnvironmentAttributeMap.builder()
            .set(EnvironmentAttributes.SKY_LIGHT_COLOR, light.color())
            .build();
        builder.addConstantLayer(map);
        callbackInfo.setReturnValue(builder);
    }
}
