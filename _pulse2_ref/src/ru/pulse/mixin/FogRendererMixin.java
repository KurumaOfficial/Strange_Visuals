package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.level.material.FogType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;

@Environment(EnvType.CLIENT)
@Mixin({FogRenderer.class})
public abstract class FogRendererMixin {
   @Inject(
      method = {"getFogType(Lnet/minecraft/client/Camera;)Lnet/minecraft/world/level/material/FogType;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$forceAtmospheric(Camera var1, CallbackInfoReturnable<FogType> var2) {
      if (kC.q != null && kC.q.l()) {
         FogType var3 = var1.getFluidInCamera();
         if (var3 == FogType.WATER || var3 == FogType.LAVA) {
            var2.setReturnValue(FogType.ATMOSPHERIC);
         }
      }
   }
}
