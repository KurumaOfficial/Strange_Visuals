package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Pattern;
import lombok.Generated;

public final class rY implements jY {
   private static final Pattern a;
   private static final Pattern b;
   private static long c;
   private static Object d;
   private static rY.a g;

   public static native rY.a a();

   private static native rY.a b();

   @Generated
   private rY() {
      this.compiled$init$5e8b505d$1910();
   }

   static {
      NativeMethodLookup.lookup(rY.class, 1781);
      compiled$clinit$5e8b505d();
   }

   public static class a {
      private final boolean a;
      private final int b;

      @Generated
      public a(boolean var1, int var2) {
         this.compiled$init$68f8b1da$1909(var1, var2);
      }

      @Generated
      public native boolean a();

      @Generated
      public native int b();

      static {
         NativeMethodLookup.lookup(rY.a.class, 1780);
      }
   }
}
