package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.AspectOverride;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Widens or narrows the world projection, leaving everything else vanilla.
 *
 * <p>The matrix vanilla returns is edited in place: only the horizontal term changes, so the effect
 * is exactly a field-of-view change and not a stretch. With the override inactive the matrix is
 * returned untouched.
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Inject(method = "getProjectionMatrix", at = @At("RETURN"))
    private void kuruma$applyAspect(float partialTick, CallbackInfoReturnable<Matrix4f> callbackInfo) {
        AspectOverride aspect = KurumaRuntime.isReady()
            ? KurumaRuntime.services().get(AspectOverride.class).orElse(null)
            : null;
        if (aspect == null || !aspect.isActive()) {
            return;
        }
        float scale = aspect.scale();
        if (scale <= 0.0f) {
            return;
        }
        Matrix4f matrix = callbackInfo.getReturnValue();
        matrix.m00(matrix.m00() / scale);
    }
}
