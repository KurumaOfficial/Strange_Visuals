package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.resources.Identifier;

public final class bG {
   private final List<bF.b> a;
   private final Identifier b;
   private final bE c;

   public bG(List<bF.b> var1, Identifier var2) {
      this.compiled$init$5e8b4e5b$327(var1, var2);
   }

   public native bE a();

   public native List<bF.b> b();

   public native Identifier c();

   static {
      NativeMethodLookup.lookup(bG.class, 289);
   }
}
