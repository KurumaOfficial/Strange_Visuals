package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.BrightOverride;
import dev.kuruma.api.runtime.KurumaRuntime;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Applies the Bright boost where vanilla builds the lightmap brightness factor.
 *
 * <p>The shader blends the resulting light colour towards {@code notGamma(color)} by this factor.
 * Vanilla keeps it at 1.0, which is the maximum the gamma option can express; Bright multiplies the
 * option, exactly like the original module, so night no longer stays night. The factor is written
 * once per lightmap rebuild, not per frame.
 */
@Mixin(LightTexture.class)
public abstract class LightTextureMixin {

    /** Multiplier of the gamma option at maximum Bright; the value the original module used. */
    private static final float MAX_BRIGHTNESS_FACTOR = 10.0f;

    @ModifyArg(
        method = "updateLightTexture",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 6
        ),
        index = 0
    )
    private float kuruma$brightness(float vanilla) {
        if (!KurumaRuntime.isReady()) {
            return vanilla;
        }
        float brightness = KurumaRuntime.services().require(BrightOverride.class).brightness();
        return brightness <= 0.0f ? vanilla : Math.max(vanilla, brightness * MAX_BRIGHTNESS_FACTOR);
    }
}
