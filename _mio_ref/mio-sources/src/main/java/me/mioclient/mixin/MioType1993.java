package me.mioclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import me.mioclient.MioType0380;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.InactivityFpsLimiter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InactivityFpsLimiter.class)
public class MioType1993 {
   private static int protectionSeed;

   @ModifyExpressionValue(
      method = "getLimitReason()Lnet/minecraft/client/option/InactivityFpsLimiter$LimitReason;",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;currentScreen:Lnet/minecraft/client/gui/screen/Screen;")
   )
   private Screen m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(Screen var1) {
      return var1 instanceof MioType0380 ? null : var1;
   }
}
