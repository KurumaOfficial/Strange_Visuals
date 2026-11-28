package ru.pulse.mixin;

import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.sh;

@Mixin({Main.class})
public class StartupMainMixin {
   @Inject(
      method = {"main"},
      at = {@At("HEAD")},
      require = 0
   )
   private static void pulse$startupMain(String[] var0, CallbackInfo var1) {
      sh.a("Main.main игры начат (Fabric Loader и подготовка миксинов позади)");
   }
}
