package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;

public final class u {
   public static final String a = "***";
   private static final String[] b;
   private static final Set<String> c;
   private static final int d = 256;

   public static native boolean a(String var0);

   static native boolean b(String var0);

   public static native String a(String var0, r.b var1);

   static native String c(String var0);

   static native String a(String var0, int[] var1);

   private u() {
   }

   static {
      NativeMethodLookup.lookup(u.class, 47);
      compiled$clinit$72889f7f();
   }

   private record a() {
      private final int a;
      private final int b;
      private final String c;

      private a(int var1, int var2, String var3) {
         this.compiled$init$72dec07c$47(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native String c();

      static {
         NativeMethodLookup.lookup(u.a.class, 46);
      }
   }
}
