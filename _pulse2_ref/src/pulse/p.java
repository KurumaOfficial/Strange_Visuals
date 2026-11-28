package pulse;

import aethereal.NativeMethodLookup;

public final class p {
   public static final int a = 200;
   public static final int b = 200;
   public static final int c = 256;
   public static final int d = 512;

   static native String a(e.a var0, String var1, String var2, String var3);

   public static native p.a b(e.a var0, String var1, String var2, String var3);

   public static native String a(e.a var0, String var1, String var2);

   public static native String c(e.a var0, String var1, String var2, String var3);

   public static native boolean d(e.a var0, String var1, String var2, String var3);

   public static native boolean a(e.a var0, String var1, String var2, String var3, String var4);

   public static native boolean e(e.a var0, String var1, String var2, String var3);

   private p() {
   }

   static {
      NativeMethodLookup.lookup(p.class, 30);
   }

   public record a() {
      private final String a;
      private final String b;
      private final String c;

      public a(String var1, String var2, String var3) {
         this.compiled$init$72deadb7$30(var1, var2, var3);
      }

      static native p.a a(String var0);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native String c();

      static {
         NativeMethodLookup.lookup(p.a.class, 29);
      }
   }
}
