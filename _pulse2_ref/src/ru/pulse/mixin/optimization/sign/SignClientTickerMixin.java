package ru.pulse.mixin.optimization.sign;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CeilingHangingSignBlock;
import net.minecraft.world.level.block.SignBlock;
import net.minecraft.world.level.block.WallHangingSignBlock;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({SignBlock.class, CeilingHangingSignBlock.class, WallHangingSignBlock.class})
public class SignClientTickerMixin {
   @Inject(
      method = {"getTicker"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void pulse$noClientTicker(Level var1, BlockState var2, BlockEntityType<?> var3, CallbackInfoReturnable<BlockEntityTicker<?>> var4) {
      if (var1.isClientSide()) {
         var4.setReturnValue(null);
      }
   }
}
