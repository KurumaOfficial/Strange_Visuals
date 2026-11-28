package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.phys.Vec3;

public final class nn implements jY {
   private static final double a = 4.0;
   private static final double b = 24.0;

   private nn() {
   }

   public static native float a(Vec3 var0);

   static {
      NativeMethodLookup.lookup(nn.class, 1416);
   }
}
