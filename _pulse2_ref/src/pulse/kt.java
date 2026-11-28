package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;

public final class kt {
   private static final String[] a;
   private static final Set<String> b;
   private static final String[] c;

   private kt() {
   }

   private static native boolean a(String var0);

   static {
      NativeMethodLookup.lookupPatched(kt.class, 1229);
      compiled$clinit$5e8b4f9f();
   }

   public static final class a {
      public final String a;
      public final Runnable b;

      a(String var1, Runnable var2) {
         this.compiled$init$68f5e89c$1314(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(kt.a.class, 1228);
      }
   }
}
