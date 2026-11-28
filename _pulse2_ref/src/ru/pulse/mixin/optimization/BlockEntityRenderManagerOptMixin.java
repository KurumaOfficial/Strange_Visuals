package ru.pulse.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.np;
import pulse.nw;

@Mixin({BlockEntityRenderDispatcher.class})
public class BlockEntityRenderManagerOptMixin {
   @WrapOperation(
      method = {"tryExtractRenderState(Lnet/minecraft/world/level/block/entity/BlockEntity;FLnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;Z)Lnet/minecraft/client/renderer/blockentity/state/BlockEntityRenderState;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/entity/BlockEntityType;isValid(Lnet/minecraft/world/level/block/state/BlockState;)Z"
      )}
   )
   private boolean pulse$cachedValid(BlockEntityType<?> var1, BlockState var2, Operation<Boolean> var3, BlockEntity var4) {
      if (!nw.c) {
         return (Boolean)var3.call(new Object[]{var1, var2});
      } else {
         np var5 = (np)var4;
         if (var5.pulse$validState() != var2) {
            var5.pulse$valid(var2, (Boolean)var3.call(new Object[]{var1, var2}));
         }

         return var5.pulse$valid();
      }
   }

   @WrapOperation(
      method = {"tryExtractRenderState(Lnet/minecraft/world/level/block/entity/BlockEntity;FLnet/minecraft/client/renderer/feature/ModelFeatureRenderer$CrumblingOverlay;Z)Lnet/minecraft/client/renderer/blockentity/state/BlockEntityRenderState;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/BlockEntityRenderer;shouldRender(Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/phys/Vec3;)Z"
      )}
   )
   private boolean pulse$cachedDistance(BlockEntityRenderer<BlockEntity, ?> var1, BlockEntity var2, Vec3 var3, Operation<Boolean> var4) {
      if (!nw.d) {
         return (Boolean)var4.call(new Object[]{var1, var2, var3});
      } else {
         np var5 = (np)var2;
         long var6 = nw.x;
         if (var5.pulse$distanceClock() != var6) {
            var5.pulse$inDistance((Boolean)var4.call(new Object[]{var1, var2, var3}), var6);
         }

         return var5.pulse$inDistance();
      }
   }
}
