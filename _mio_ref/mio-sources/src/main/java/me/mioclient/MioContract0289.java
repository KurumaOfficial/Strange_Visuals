package me.mioclient;

import net.minecraft.util.math.BlockPos;

public interface MioContract0289 {
   boolean isBreakingBlock();

   void setBreakingBlock(boolean var1);

   float getBreakingProgress();

   void setBreakingProgress(float var1);

   BlockPos getCurrentBreakingBlock();

   void setCurrentBreakingBlock(BlockPos var1);
}
