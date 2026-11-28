package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.ref.WeakReference;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BubbleColumnUpParticle;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import pulse.nw;

@Mixin({BubbleColumnUpParticle.class})
public class BubbleColumnUpParticleMixin {
   @Unique
   private static final Long2ObjectOpenHashMap<FluidState> pulse$fluids = new Long2ObjectOpenHashMap();
   @Unique
   private static long pulse$tick = Long.MIN_VALUE;
   @Unique
   private static WeakReference<ClientLevel> pulse$world = new WeakReference<>(null);

   @WrapOperation(
      method = {"tick"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;getFluidState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/material/FluidState;"
      )}
   )
   private FluidState pulse$cachedFluid(ClientLevel var1, BlockPos var2, Operation<FluidState> var3) {
      if (!nw.d) {
         return (FluidState)var3.call(new Object[]{var1, var2});
      } else {
         long var4 = var1.getGameTime();
         if (var4 != pulse$tick || var1 != pulse$world.get()) {
            pulse$fluids.clear();
            pulse$tick = var4;
            pulse$world = new WeakReference<>(var1);
         }

         long var6 = var2.asLong();
         FluidState var8 = (FluidState)pulse$fluids.get(var6);
         if (var8 == null) {
            var8 = (FluidState)var3.call(new Object[]{var1, var2});
            pulse$fluids.put(var6, var8);
         }

         return var8;
      }
   }
}
