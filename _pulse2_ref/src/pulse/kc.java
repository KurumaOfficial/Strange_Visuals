package pulse;

import aethereal.NativeMethodLookup;
import java.util.BitSet;

public final class kc {
   private static final int a = 12;
   private static final int b = 4095;
   private static final BitSet c;

   private kc() {
   }

   public static native int a(int var0, int var1);

   public static native int a(int var0);

   public static native int b(int var0);

   public static native boolean c(int var0);

   public static native boolean b(int var0, int var1);

   public static native boolean c(int var0, int var1);

   public static native boolean d(int var0);

   public static native void d(int var0, int var1);

   public static native boolean e(int var0);

   static {
      NativeMethodLookup.lookup(kc.class, 1189);
      compiled$clinit$5e8b4f8e();
   }

   public static final class a {
      private int a;

      public native int a(int var1);

      public native int a();

      public native int b();

      public native void c();

      static {
         NativeMethodLookup.lookup(kc.a.class, 1188);
      }
   }
}
