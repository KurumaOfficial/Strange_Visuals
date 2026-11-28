package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.InputConstants.Key;
import java.util.Map;

public final class C {
   public static final int a = 1450;
   private static final int b = 8;
   private static Map<String, Integer> c;
   private static final Map<String, String> d;

   public static native C.a a(String var0);

   private static native Integer d(String var0);

   private static native Map<String, Integer> a();

   public static native Integer b(String var0);

   public static native Key c(String var0);

   public static native String a(int var0);

   private C() {
   }

   static {
      NativeMethodLookup.lookup(C.class, 60);
      compiled$clinit$72889f4d();
   }

   public record a() {
      private final boolean a;
      private final boolean b;
      private final int c;

      public a(boolean var1, boolean var2, int var3) {
         this.compiled$init$72de04ca$60(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native boolean b();

      public native int c();

      static {
         NativeMethodLookup.lookup(C.a.class, 59);
      }
   }
}
