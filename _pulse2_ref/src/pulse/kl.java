package pulse;

import aethereal.NativeMethodLookup;

public final class kl {
   public static final String a = "Структура";

   private kl() {
   }

   public static native String a(String var0);

   public static native String b(String var0);

   public static native String c(String var0);

   public static native kl.a a(ki.a var0);

   private static native kl.b b(ki.a var0);

   static native String d(String var0);

   private static native String a(int var0);

   static {
      NativeMethodLookup.lookup(kl.class, 1207);
   }

   public record a() {
      private final String a;
      private final String b;

      public a(String var1, String var2) {
         this.compiled$init$68f5ca94$1289(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      static {
         NativeMethodLookup.lookup(kl.a.class, 1205);
      }
   }

   private record b() {
      private final String a;
      private final int b;
      private final int c;

      private b(String var1, int var2, int var3) {
         this.compiled$init$68f5ca95$1290(var1, var2, var3);
      }

      native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String b();

      public native int c();

      public native int d();

      static {
         NativeMethodLookup.lookup(kl.b.class, 1206);
      }
   }
}
