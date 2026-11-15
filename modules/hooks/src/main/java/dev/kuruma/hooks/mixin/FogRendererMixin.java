package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.FogTint;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

/**
 * Replaces the fog colour with the one the client asks for.
 *
 * <p>The hook rewrites the arguments of the single {@code updateBuffer} call of {@code setupFog} and
 * nothing else: with an inactive tint the arguments are left untouched and the call is exactly the
 * one vanilla makes. Distances and shape never change, and nothing is allocated per frame - the
 * colour vector is mutated in place.
 */
@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {

    @ModifyArgs(
        method = "setupFog",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/fog/FogRenderer;updateBuffer(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)V"
        )
    )
    private static void kuruma$applyFogTint(Args args) {
        if (!KurumaRuntime.isReady()) {
            return;
        }
        FogTint tint = KurumaRuntime.services().require(FogTint.class);
        if (!tint.isActive()) {
            return;
        }
        int argb = tint.color();
        Vector4f color = args.get(2);
        color.set((argb >> 16 & 0xFF) / 255.0f, (argb >> 8 & 0xFF) / 255.0f, (argb & 0xFF) / 255.0f, 1.0f);
    }
}
