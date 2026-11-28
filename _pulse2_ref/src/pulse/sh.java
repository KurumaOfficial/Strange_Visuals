package pulse;

import aethereal.NativeMethodLookup;
import java.lang.management.ClassLoadingMXBean;
import java.util.List;
import org.slf4j.Logger;

public final class sh {
   private static final Logger a;
   private static final long b;
   private static final ClassLoadingMXBean c;
   private static final List<sh.a> d;
   private static final List<sh.b> e;
   private static boolean f;

   private sh() {
   }

   private static native long b();

   private static native long c();

   public static synchronized native void a(String var0);

   public static native long[] a();

   public static synchronized native void a(String var0, long[] var1);

   public static synchronized native void b(String var0);

   static {
      NativeMethodLookup.lookup(sh.class, 1792);
      compiled$clinit$5e8b508b();
   }

   private record a() {
      private final String a;
      private final long b;
      private final long c;
      private final long d;
      private final String e;

      private a(String var1, long var2, long var4, long var6, String var8) {
         this.compiled$init$68f95e88$1919(var1, var2, var4, var6, var8);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native long b();

      public native long c();

      public native long d();

      public native String e();

      static {
         NativeMethodLookup.lookup(sh.a.class, 1790);
      }
   }

   private record b() {
      private final String a;
      private final long b;
      private final long c;
      private final String d;

      private b(String var1, long var2, long var4, String var6) {
         this.compiled$init$68f95e89$1920(var1, var2, var4, var6);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native long b();

      public native long c();

      public native String d();

      static {
         NativeMethodLookup.lookup(sh.b.class, 1791);
      }
   }
}
