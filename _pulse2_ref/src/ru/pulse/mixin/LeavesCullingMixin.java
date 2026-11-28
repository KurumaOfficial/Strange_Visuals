package ru.pulse.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import pulse.kC;

@Mixin({Block.class})
public class LeavesCullingMixin {
   @ModifyReturnValue(
      method = {"shouldRenderFace"},
      at = {@At("RETURN")}
   )
   private static boolean pulse$cullLeaves(boolean var0, BlockState var1, BlockState var2, Direction var3) {
      return var1.getBlock() instanceof LeavesBlock && var2.getBlock() instanceof LeavesBlock && kC.aC.q() ? false : var0;
   }
}
