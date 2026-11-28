package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.Display;

public final class nr {
   private static final float a = 0.025F;

   private nr() {
   }

   public static native float a(Display var0);

   static {
      NativeMethodLookup.lookup(nr.class, 1419);
   }

   public interface a {
      int[] pulse$textSize();
   }
}
