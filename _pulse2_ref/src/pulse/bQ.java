package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class bQ extends bN {
   private final BlockPos a;
   private final Direction b;

   @Generated
   public native BlockPos a();

   @Generated
   public native Direction b();

   @Generated
   public bQ(BlockPos var1, Direction var2) {
      this.compiled$init$5e8b4e65$338(var1, var2);
   }

   static {
      NativeMethodLookup.lookup(bQ.class, 299);
   }
}
