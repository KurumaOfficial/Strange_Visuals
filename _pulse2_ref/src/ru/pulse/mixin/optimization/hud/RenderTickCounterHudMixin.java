package ru.pulse.mixin.optimization.hud;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.DeltaTracker.Timer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nx;

@Mixin({Timer.class})
public class RenderTickCounterHudMixin {
   @ModifyReturnValue(
      method = {"getGameTimeDeltaTicks"},
      at = {@At("RETURN")}
   )
   private float pulse$hudDelta(float var1) {
      return nx.a ? nx.d() : var1;
   }
}
