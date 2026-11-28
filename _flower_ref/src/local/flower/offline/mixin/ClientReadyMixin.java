package local.flower.offline.mixin;

import local.flower.offline.Branding;
import local.flower.offline.NativeClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"net.minecraft.class_310"},
   remap = false
)
public abstract class ClientReadyMixin {
   @Inject(
      method = {"method_1514"},
      at = {@At("HEAD")},
      remap = false
   )
   private void flowerOffline$start(CallbackInfo var1) {
      Branding.apply();
      NativeClient.start();
   }
}
