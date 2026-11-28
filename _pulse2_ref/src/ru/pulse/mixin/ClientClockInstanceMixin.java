package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ClientClockManager.ClientClockInstance;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.clock.WorldClocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.kC;
import pulse.mv;

@Mixin({ClientClockInstance.class})
public class ClientClockInstanceMixin {
   @ModifyReturnValue(
      method = {"totalTicks"},
      at = {@At("RETURN")}
   )
   private long pulse$atmosphereTime(long var1) {
      mv var3 = kC.u;
      if (var3 != null && var3.p()) {
         ClientLevel var4 = Minecraft.getInstance().level;
         if (var4 == null) {
            return var1;
         } else {
            boolean var5 = var4.registryAccess().get(WorldClocks.OVERWORLD).filter(var2 -> var4.clockManager().getInstance(var2) == this).isPresent();
            return var5 ? var3.s() : var1;
         }
      } else {
         return var1;
      }
   }
}
