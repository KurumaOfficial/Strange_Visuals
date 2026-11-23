package me.mioclient.mixin;

import me.mioclient.NoNarratorModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.option.NarratorMode;
import net.minecraft.client.util.NarratorManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NarratorManager.class)
public class MioType1849 {
   private static NoNarratorModule m$$9vOZbwgfa6W0OqJsyHQzkzLP5s070KG6kPOdUeCjWEmktsH3JG0wrMYEkDUdZSNaJwHrFAdq0ImdJ7KwxwV2m8cfg7VEQCMhR;

   @Inject(method = "getNarratorMode()Lnet/minecraft/client/option/NarratorMode;", at = @At("HEAD"), cancellable = true)
   private void m$$oV0vk2SNYWSabpDrsUc5vqby2jdNMmtBL6ZF4aVaQWo4UE4IHj8lW9B50bKjgE9QVmlAfWADvSoQ4yiU4Jc31zucAAzeN85Ov(CallbackInfoReturnable var1) {
      if (((NoNarratorModule)NativeBridge.module(NoNarratorModule.class)).isToggled()) {
         var1.setReturnValue(NarratorMode.OFF);
      }
   }

   @Inject(method = "onModeChange(Lnet/minecraft/client/option/NarratorMode;)V", at = @At("HEAD"), cancellable = true)
   private void m$$oiDSbRCYCaXjmk8Vu7GeTPcUsO1ETPsdj8YHt3i2SbJFKSGHQcPOPL4fYODPqbd52uGtQZvkwI0z4XenoBD9PXH2rjIe1B6y2(CallbackInfo var1) {
      if (((NoNarratorModule)NativeBridge.module(NoNarratorModule.class)).isToggled()) {
         var1.cancel();
      }
   }
}
