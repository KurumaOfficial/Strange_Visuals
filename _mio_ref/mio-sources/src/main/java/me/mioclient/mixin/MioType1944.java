package me.mioclient.mixin;

import java.awt.Color;
import me.mioclient.MioType0941;
import me.mioclient.MioType1030;
import net.minecraft.client.gui.hud.MessageIndicator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MessageIndicator.class)
public class MioType1944 {
   private static int protectionSeed;

   @Inject(method = "indicatorColor", at = @At("HEAD"), cancellable = true)
   private void m$$xs1j7N9mxKhUXHB6G5Gp9KAYMB73dF6JkG4rwVybDpjJpw2rKJ7qA62AZxVSWIz3LT4GaYKM4hev8eb4S24GKzHT7LpTeL2Vk(CallbackInfoReturnable var1) {
      if (((java.lang.Object) this) == MioType0941.m$$mNYHjJfAbif8fI3LWbuoLy97jbNbuUJDp7Ynryo2psxBiqne5dDUqCGZ0Fywsxs1Y9O6rIdtaeDuWYhPDSWEJpOs6Bs9xuVtS) {
         Color var2 = MioType1030.m$$4XZ2ozYHCTKJWLcJeAkzdlAzcgCwmxEyPKFbrAfCQQ1oHrlHtgV7AYqW8rkR4Npxh62J1gPVs5m0Cj5vVxgOw510vF9iRqU1v();
         var1.setReturnValue(
            MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var2.darker(), 3000.0, 0.0)
               .hashCode()
         );
         var1.cancel();
      }
   }
}
