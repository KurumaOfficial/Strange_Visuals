package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.FogTint;
import dev.kuruma.api.runtime.KurumaRuntime;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Replaces the fog colour with the one the client asks for.
 *
 * <p>The hook sits on the single {@code updateBuffer} call of {@code setupFog}: with an inactive
 * tint it calls the vanilla method with the vanilla arguments, so the rendered result is identical
 * to a client without the mod. Distances and shape are never touched.
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @Shadow
    protected abstract void updateBuffer(ByteBuffer buffer, int shape, Vector4f color,
        float first, float second, float third, float fourth, float fifth, float sixth);

    @Redirect(
        method = "setupFog",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
        )
    )
    private void kuruma$applyFogTint(ByteBuffer buffer, int shape, Vector4f color,
        float first, float second, float third, float fourth, float fifth, float sixth) {
        FogTint tint = KurumaRuntime.isReady() ? KurumaRuntime.services().get(FogTint.class).orElse(null) : null;
        if (tint == null || !tint.isActive()) {
            updateBuffer(buffer, shape, color, first, second, third, fourth, fifth, sixth);
            return;
        }
        int argb = tint.color();
        color.set((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f, 1.0f);
        updateBuffer(buffer, shape, color, first, second, third, fourth, fifth, sixth);
    }
}
