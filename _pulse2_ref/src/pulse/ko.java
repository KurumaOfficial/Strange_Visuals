package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;

public final class ko {
   public static final int a = 128;
   public static final int b = 7;
   public static final int c = 9;
   public static final int d = 511;
   public static final int e = 3000;
   private static final String f = "minecraft:";

   private ko() {
   }

   public static native int a(int var0, int var1);

   public static native int b(int var0, int var1);

   public static native boolean c(int var0, int var1);

   private static native boolean a(int var0);

   public static native long d(int var0, int var1);

   public static native String a(String var0);

   public static native Map<String, Integer> a(String[] var0);

   static {
      NativeMethodLookup.lookup(ko.class, 1218);
   }
}
