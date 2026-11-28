package ru.pulse.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.lC;
import pulse.mR;

@Mixin({ClientLevel.class})
public abstract class ClientWorldMixin {
   @Inject(
      method = {"getSkyFlashTime"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onGetLightningTicks(CallbackInfoReturnable<Integer> var1) {
      mR var2 = kC.h;
      if (var2 != null && var2.p()) {
         var1.setReturnValue(0);
      }
   }

   @ModifyVariable(
      method = {"pollLightUpdates"},
      at = {@At("STORE")},
      ordinal = 1
   )
   private int pulse$clampChunkUpdatesPerFrame(int var1) {
      lC var2 = kC.aC;
      return var2 != null ? var2.c(var1) : var1;
   }
}
