package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.BrightService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.renderer.LightTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Raises the vanilla gamma used while rebuilding the lightmap.
 *
 * <p>Soup modified the gamma option read in 1.21.4; 1.21.11 stores the same value in a local of
 * {@code LightTexture.updateLightTexture}. The hook is a no-op while the feature is disabled.</p>
 */
@Mixin(LightTexture.class)
public abstract class LightTextureMixin {
    @ModifyVariable(method = "updateLightTexture", at = @At("STORE"), index = 16)
    private float kuruma$brightness(float gamma) {
        BrightService bright = KurumaCore.brightService();
        if (bright == null || !bright.active()) {
            return gamma;
        }
        return Math.max(gamma, bright.brightness() * 10.0f);
    }
}
