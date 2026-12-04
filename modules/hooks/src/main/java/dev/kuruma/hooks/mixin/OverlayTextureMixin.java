package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.kuruma.api.client.HurtOverlay;
import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Recolours the red rows of the shared overlay texture while a feature holds {@code HURT_OVERLAY} and puts vanilla's back
 * when it lets go. The texture is rebuilt only when the colour or the smoothness changes; the check is a handful of
 * comparisons per frame.
 */
@Mixin(OverlayTexture.class)
abstract class OverlayTextureMixin {

    /** Vanilla's hurt colour: red, kept at 70 % of the model's own colour. */
    @Unique private static final int KURUMA$VANILLA_HURT = 0xB2FF0000;
    @Unique private static final int KURUMA$HURT_ROWS = 8;
    @Unique private static final int KURUMA$COLUMNS = 16;

    @Shadow @Final private DynamicTexture texture;
    @Unique private boolean kuruma$custom;
    @Unique private boolean kuruma$smooth;
    @Unique private int kuruma$color;

    @Inject(method = "getTextureView", at = @At("HEAD"))
    private void kuruma$refresh(CallbackInfoReturnable<GpuTextureView> callbackInfo) {
        HurtOverlay overlay = RuntimeBridge.override(OverrideSlots.HURT_OVERLAY);
        boolean custom = overlay != null;
        int color = custom ? overlay.color() : 0;
        boolean smooth = custom && overlay.smooth();
        if (custom == kuruma$custom && (!custom || color == kuruma$color && smooth == kuruma$smooth)) {
            return;
        }
        NativeImage pixels = texture.getPixels();
        if (pixels == null) {
            return;
        }
        for (int row = 0; row < KURUMA$HURT_ROWS; row++) {
            for (int column = 0; column < KURUMA$COLUMNS; column++) {
                pixels.setPixel(column, row, custom ? pixel(color, smooth ? column / 15.0f : 1.0f) : KURUMA$VANILLA_HURT);
            }
        }
        texture.upload();
        kuruma$custom = custom;
        kuruma$color = color;
        kuruma$smooth = smooth;
    }

    /** The overlay's alpha is what is kept of the model: the flash's strength taken from 255. */
    @Unique
    private static int pixel(int argb, float share) {
        int strength = Math.round((argb >>> 24) * share);
        return (255 - strength) << 24 | argb & 0xFFFFFF;
    }
}
