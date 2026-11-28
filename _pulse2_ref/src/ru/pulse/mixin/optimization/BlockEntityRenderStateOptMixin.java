package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.np;
import pulse.nw;

@Mixin({BlockEntityRenderState.class})
public class BlockEntityRenderStateOptMixin {
   @WrapOperation(
      method = {"extractBase"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/LightCoordsUtil;getLightCoords(Lnet/minecraft/world/level/BlockAndLightGetter;Lnet/minecraft/core/BlockPos;)I"
      )}
   )
   private static int pulse$cachedLight(BlockAndLightGetter var0, BlockPos var1, Operation<Integer> var2, BlockEntity var3) {
      if (!nw.c) {
         return (Integer)var2.call(new Object[]{var0, var1});
      } else {
         np var4 = (np)var3;
         long var5 = nw.x;
         if (var4.pulse$lightClock() != var5) {
            var4.pulse$light((Integer)var2.call(new Object[]{var0, var1}), var5);
         }

         return var4.pulse$light();
      }
   }
}
