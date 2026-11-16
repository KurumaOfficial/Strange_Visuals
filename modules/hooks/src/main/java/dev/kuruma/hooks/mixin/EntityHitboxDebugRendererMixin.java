package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.debug.EntityHitboxDebugRenderer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Leaves the hitbox view to the feature that draws it, when one does. */
@Mixin(EntityHitboxDebugRenderer.class)
abstract class EntityHitboxDebugRendererMixin {

    @Inject(method = "showHitboxes", at = @At("HEAD"), cancellable = true)
    private void kuruma$hitboxes(Entity entity, float partialTick, boolean server, CallbackInfo callbackInfo) {
        if (RuntimeBridge.overridden(dev.kuruma.api.client.OverrideSlots.HITBOXES_REPLACED)) {
            callbackInfo.cancel();
        }
    }
}
