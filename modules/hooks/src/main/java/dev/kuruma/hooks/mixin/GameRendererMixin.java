package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.AspectRatioService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Rewrites the level perspective aspect ratio without allocating a second matrix.
 *
 * <p>1.21.11 builds the projection in {@code GameRenderer.getProjectionMatrix}; Soup overrode the
 * equivalent {@code getBasicProjectionMatrix} on 1.21.4. A perspective matrix stores
 * {@code m00 = m11 / aspect}, so replacing only {@code m00} preserves the vanilla near plane and
 * depth-far distance.</p>
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(method = "getProjectionMatrix", at = @At("RETURN"), cancellable = true)
    private void kuruma$applyAspectRatio(
        float fovDegrees,
        CallbackInfoReturnable<Matrix4f> callbackInfo
    ) {
        AspectRatioService projection = KurumaCore.aspectRatioService();
        if (projection == null || !projection.active()) {
            return;
        }
        float ratio = projection.ratio();
        if (ratio <= 0.0f) {
            return;
        }
        Matrix4f matrix = callbackInfo.getReturnValue();
        matrix.m00(matrix.m11() / ratio);
    }
}
