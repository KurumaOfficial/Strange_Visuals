package ru.pulse.mixin.optimization;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.nw;

@Mixin({GameRenderer.class})
public class FrameClockMixin {
   @Inject(
      method = {"extract(Lnet/minecraft/client/DeltaTracker;Z)V"},
      at = {@At("HEAD")}
   )
   private void pulse$frameClock(DeltaTracker var1, boolean var2, CallbackInfo var3) {
      nw.w++;
      nw.x = Util.getMillis() / 50L;
   }
}
