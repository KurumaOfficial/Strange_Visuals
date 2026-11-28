package ru.pulse.mixin;

import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Screen.class})
public class ScreenNarrationMixin {
   @Inject(
      method = {"handleDelayedNarration"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableUpdateNarrator(CallbackInfo var1) {
      var1.cancel();
   }

   @Inject(
      method = {"triggerImmediateNarration"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$disableInitialNarration(boolean var1, CallbackInfo var2) {
      var2.cancel();
   }
}
