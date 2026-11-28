package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.chunk.RenderSectionRegion;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import pulse.pq;

@Mixin({RenderSectionRegion.class})
public class ChunkRendererRegionMixin {
   @Shadow
   @Final
   private ClientLevel level;

   @ModifyReturnValue(
      method = {"getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"},
      at = {@At("RETURN")}
   )
   private BlockState pulse$hideLifted(BlockState var1, BlockPos var2) {
      return pq.a(this.level, var2) ? Blocks.AIR.defaultBlockState() : var1;
   }
}
