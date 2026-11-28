package ru.pulse.mixin.handanim;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gm;
import pulse.hG;
import pulse.hS;

@Mixin({Gui.class})
public class MinecraftScreenDelayMixin {
   @Inject(
      method = {"setScreen(Lnet/minecraft/client/gui/screens/Screen;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void handanim$delayInterface(Screen var1, CallbackInfo var2) {
      gm.a(var1);
      if (hS.a(var1)) {
         hS.b(var1);
         var2.cancel();
      } else {
         Minecraft var3 = Minecraft.getInstance();
         hG.a(var3, var3.gui.screen(), var1);
      }
   }
}
