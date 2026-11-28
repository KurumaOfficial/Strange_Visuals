package ru.pulse.mixin.optimization.hud;

import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.nx;

@Mixin(
   value = {Hud.class},
   priority = 500
)
public class InGameHudLivePartsMixin {
   @Inject(
      method = {"extractCameraOverlays", "extractCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$live(CallbackInfo var1) {
      if (nx.a) {
         var1.cancel();
      }
   }
}
