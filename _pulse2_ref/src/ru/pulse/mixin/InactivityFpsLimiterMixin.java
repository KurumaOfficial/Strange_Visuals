package ru.pulse.mixin;

import com.mojang.blaze3d.platform.FramerateLimitTracker;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.kC;
import pulse.qw;
import pulse.rI;

@Mixin({FramerateLimitTracker.class})
public class InactivityFpsLimiterMixin {
   @Unique
   private static final int PULSE_IN_GUI_FPS = 60;
   @Shadow
   @Final
   private Minecraft minecraft;
   @Shadow
   private int framerateLimit;

   @Inject(
      method = {"getFramerateLimit"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void pulse$dynamicFps(CallbackInfoReturnable<Integer> var1) {
      if (rI.a) {
         var1.setReturnValue(260);
      } else {
         int var2 = var1.getReturnValueI();
         if (var2 == 60 && this.minecraft.level == null && this.minecraft.gui.screen() instanceof qw) {
            var2 = this.framerateLimit;
         }

         var1.setReturnValue(kC.aC.b(var2));
      }
   }
}
