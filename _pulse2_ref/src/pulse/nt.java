package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.Entity;

public final class nt {
   private static final String a = "getLightProbePosition";
   private static final ClassValue<Boolean> b;

   private nt() {
   }

   public static native boolean a(Entity var0);

   static {
      NativeMethodLookup.lookup(nt.class, 1423);
      compiled$clinit$5e8b4ffc();
   }
}
