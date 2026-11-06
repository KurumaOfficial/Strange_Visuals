package dev.kuruma.hooks.mixin;

import dev.kuruma.core.KurumaCore;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Dispatches the vanilla client tick into the Kuruma feature runtime.
 *
 * <p>This is the only hook owned by {@code kuruma-hooks} in the foundation stage. Feature-specific
 * hooks are added as separate, narrowly scoped mixins.</p>
 */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void kuruma$dispatchClientTick(CallbackInfo callbackInfo) {
        KurumaCore.onClientTick();
    }
}
