package ru.pulse.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.mH;
import pulse.oA;
import pulse.oC;

@Mixin({OverlayTexture.class})
public class OverlayTextureMixin {
   @Shadow
   @Final
   private DynamicTexture texture;
   @Unique
   private int pulse$lastColor;

   @Inject(
      method = {"<init>"},
      at = {@At("TAIL")}
   )
   private void pulse$initDefaults(CallbackInfo var1) {
      this.pulse$lastColor = -1291911168;
      oA.a(oC.b, var1x -> this.pulse$applyHitColor());
   }

   @Unique
   private void pulse$applyHitColor() {
      int var1 = mH.t();
      if (var1 != this.pulse$lastColor) {
         NativeImage var2 = this.texture.getPixels();
         if (var2 != null) {
            this.pulse$lastColor = var1;

            for (int var3 = 0; var3 < 8; var3++) {
               for (int var4 = 0; var4 < 16; var4++) {
                  var2.setPixel(var4, var3, var1);
               }
            }

            this.texture.upload();
         }
      }
   }
}
