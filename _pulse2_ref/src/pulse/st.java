package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class st {
   private static final double a = 1.0;
   private static final double b = 0.92;
   private static final double c = 0.45;
   private static final double d = 0.4;
   private static final double e = 0.38;
   private static final double f = 0.3;
   private static List<st.a> g;
   private static int h;
   private static int i;
   private static String j;
   private static List<st.b> k;

   private st() {
   }

   public static native List<st.b> a(String var0);

   public static native kA b(String var0);

   private static native String a(su.e var0, st.a var1, su.d var2);

   private static native List<st.a> a();

   private static native st.a a(kA var0);

   private static native List<String> c(String var0);

   private static native List<String> a(kz var0);

   static {
      NativeMethodLookup.lookup(st.class, 1810);
      compiled$clinit$5e8b5097();
   }

   private record a() {
      private final kA a;
      private final su.b b;
      private final su.b[] c;

      private a(kA var1, su.b var2, su.b[] var3) {
         this.compiled$init$68f98b94$1937(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native kA a();

      public native su.b b();

      public native su.b[] c();

      static {
         NativeMethodLookup.lookup(st.a.class, 1808);
      }
   }

   public record b() {
      private final kA a;
      private final double b;
      private final String c;

      public b(kA var1, double var2, String var4) {
         this.compiled$init$68f98b95$1938(var1, var2, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native kA a();

      public native double b();

      public native String c();

      static {
         NativeMethodLookup.lookup(st.b.class, 1809);
      }
   }
}
