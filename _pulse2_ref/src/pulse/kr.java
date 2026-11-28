package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import net.minecraft.resources.Identifier;

public final class kr {
   private static final Map<kx, Identifier> a;
   private static final Set<kx> b;

   private kr() {
   }

   public static native Identifier a(kx var0);

   static {
      NativeMethodLookup.lookup(kr.class, 1225);
      compiled$clinit$5e8b4f9d();
   }
}
