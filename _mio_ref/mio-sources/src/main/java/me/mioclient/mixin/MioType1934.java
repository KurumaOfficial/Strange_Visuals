package me.mioclient.mixin;

import me.mioclient.MioClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin(targets = "net/irisshaders/iris/Iris", remap = false)
public class MioType1934 {
   private static int protectionSeed;

   @Inject(method = "isPackInUseQuick", at = @At("HEAD"), cancellable = true, remap = false)
   private static void m$$gHaS0npaJUYx2f9jho13ztMeXfl1AmzQlqQisQ6rVlfKS4vFVoe6ybaK9YqSVTBk3gjTO69fatNVS0LRdH4ogdmoSiR5CdS2e(CallbackInfoReturnable var0) {
      if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6 != null) {
         if (MioClient.m$$iOlDXvp3OBrRVSgkeGArKd4fAQI7hUaBiurFPmyOkqvRawNp869mNqVq2pHytvVJGCHk1Je5r1q7Zg0C9mTxcIXNjjUy2f8K6.m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE
            )
          {
            var0.setReturnValue(false);
         }
      }
   }
}
