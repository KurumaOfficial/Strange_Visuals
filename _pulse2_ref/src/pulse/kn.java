package pulse;

import aethereal.NativeMethodLookup;

public final class kn {
   public static final int a = 0;
   public static final int b = 1;
   public static final int c = 2;
   public static final int d = 3;
   public static final int e = 4;
   public static final int f = 5;
   public static final int g = 6;
   public static final int h = 7;
   public static final int i = 8;
   public static final int j = 60;
   private static final int k = 8;
   private static final int l = 4;
   private static final int m = 7;
   private static final int n = 35;
   private static final int o = 5;
   private static final int p = 5;
   private static final int q = 5;
   private static final int r = 8;
   private static final int s = 15;
   private static final int t = 5;
   private static final int u = 10;
   private static final int v = 10;

   private kn() {
   }

   public static native boolean a(String var0);

   public static native boolean a(int var0);

   private static native boolean b(int var0);

   public static native kn.b a(kn.a var0, int var1, int var2, int var3, String var4);

   private static native int a(kn.a var0, int var1, int var2, int var3, int var4, int var5);

   private static native int a(int var0, int var1);

   private static native int b(kn.a var0, int var1, int var2, int var3, int var4, int var5);

   private static native int c(kn.a var0, int var1, int var2, int var3, int var4, int var5);

   static {
      NativeMethodLookup.lookup(kn.class, 1217);
   }

   public interface a {
      int a(int var1, int var2, int var3);
   }

   public record b() {
      private final int a;
      private final int b;

      public b(int var1, int var2) {
         this.compiled$init$68f5d217$1302(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      static {
         NativeMethodLookup.lookup(kn.b.class, 1216);
      }
   }
}
