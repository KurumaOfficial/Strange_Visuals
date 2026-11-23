package kotakbaz.rain.mixin;

import com.mojang.blaze3d.textures.GpuTextureView;

import kotakbaz.rain.module.modules.render.HitColorModule;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.awt.Color;

@Mixin(OverlayTexture.class)
public abstract class MixinOverlayTextureHitColor {
    @Unique private boolean rain$customEnabled;
    @Shadow @Final private NativeImageBackedTexture texture;
    @Unique private int rain$lastColorRgb;
    @Unique private static final int rain$VANILLA_HURT_COLOR = -1291911168;
    @Unique private boolean rain$lastSmooth;

    @Unique
    private static int rain$packColor(int i, int j, int k, int l) {
        int i1 = 255 - l;
        return i1 << 24 | i << 16 | j << 8 | k;
    }

    @Unique
    private void rain$rebuildOverlay(Color color, boolean flag) {
        NativeImage nativeimage = this.texture.getImage();
        if (nativeimage != null) {
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 16; j++) {
                    int k;
                    if (color == null) {
                        k = -1291911168;
                    } else {
                        int l =
                                flag
                                        ? Math.round(color.getAlpha() * (j / 15.0F))
                                        : color.getAlpha();
                        k = rain$packColor(color.getRed(), color.getGreen(), color.getBlue(), l);
                    }

                    nativeimage.setColorArgb(j, i, k);
                }
            }

            this.texture.upload();
        }
    }

    @Inject(method = "getTextureView", at = @At("HEAD"))
    private void rain$refreshHitColorTexture(
            CallbackInfoReturnable<GpuTextureView> callbackinforeturnable) {
        boolean flag = HitColorModule.INSTANCE.isEnabled();
        Color color = flag ? HitColorModule.INSTANCE.getColor() : null;
        boolean flag1 = flag && HitColorModule.INSTANCE.isSmoothEnabled();
        int i = color != null ? color.getRGB() : 0;
        if (this.rain$customEnabled != flag
                || this.rain$lastSmooth != flag1
                || flag && this.rain$lastColorRgb != i) {
            this.rain$rebuildOverlay(color, flag1);
            this.rain$customEnabled = flag;
            this.rain$lastColorRgb = i;
            this.rain$lastSmooth = flag1;
        }
    }
}
