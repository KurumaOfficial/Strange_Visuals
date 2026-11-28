package ru.pulse.mixin;

import net.minecraft.client.renderer.Lightmap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.mE;

@Mixin({Lightmap.class})
public class LightmapBrightnessMixin {
   @Inject(
      method = {"getBrightness(Lnet/minecraft/world/level/dimension/DimensionType;I)F"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void onGetBrightness(CallbackInfoReturnable<Float> var0) {
      mE var1 = kC.a;
      if (var1 != null && var1.l()) {
         var0.setReturnValue(1.0F);
      }
   }
}
