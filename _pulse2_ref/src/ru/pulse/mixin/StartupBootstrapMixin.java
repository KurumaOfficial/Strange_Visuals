package ru.pulse.mixin;

import net.minecraft.server.Bootstrap;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.sh;

@Mixin({Bootstrap.class})
public class StartupBootstrapMixin {
   private static boolean pulse$startupBegun;
   private static boolean pulse$startupDone;

   @Inject(
      method = {"bootStrap"},
      at = {@At("HEAD")},
      require = 0
   )
   private static void pulse$startupBootstrapHead(CallbackInfo var0) {
      if (!pulse$startupBegun) {
         pulse$startupBegun = true;
         sh.a("до Bootstrap игры (аргументы, краш-репортер, DataFixer)");
      }
   }

   @Inject(
      method = {"bootStrap"},
      at = {@At("RETURN")},
      require = 0
   )
   private static void pulse$startupBootstrapReturn(CallbackInfo var0) {
      if (!pulse$startupDone) {
         pulse$startupDone = true;
         sh.a("Bootstrap игры (реестры блоков, предметов и т. п.)");
      }
   }
}
