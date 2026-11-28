package pulse;

import net.minecraft.world.level.block.state.BlockState;

public interface np {
   BlockState pulse$validState();

   boolean pulse$valid();

   void pulse$valid(BlockState var1, boolean var2);

   long pulse$distanceClock();

   boolean pulse$inDistance();

   void pulse$inDistance(boolean var1, long var2);

   long pulse$lightClock();

   int pulse$light();

   void pulse$light(int var1, long var2);
}
