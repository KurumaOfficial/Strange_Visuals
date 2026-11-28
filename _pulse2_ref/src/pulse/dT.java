package pulse;

import aethereal.NativeMethodLookup;
import java.util.Deque;

final class dT {
   static final dT a;
   private static final String b = "cloud";
   private static final long c = 15000L;
   private static final long d = 15000L;
   private dJ e;
   private String f;
   private long g;
   private String h;
   private long i;
   private String j;
   private String k;
   private boolean l;
   private boolean m;
   private String n;
   private static final int o = 82;
   private final Deque<dT.a> p;

   native dJ a();

   native boolean a(dJ var1);

   native void a(dH var1);

   private native void e(dH var1);

   private native void a(rd var1);

   private native void c(dJ var1);

   private native void f(dH var1);

   private native void a(dH var1, String var2);

   private static native String a(String var0);

   private native void g(dH var1);

   private native void a(dH var1, rd var2);

   private static native boolean a(String var0, String var1);

   static native dL a(re var0);

   private static native boolean b(String var0);

   private native void h(dH var1);

   private static native dL a(dH var0, rc var1);

   native dJ b(dH var1);

   native void c(dH var1);

   native void b(dJ var1);

   native void a(dH var1, dJ var2);

   native boolean a(dH var1, int var2);

   native void d(dH var1);

   native void a(dH var1, dG var2, String var3);

   native void a(dH var1, int var2, String var3, String var4);

   private native boolean a(String var1, long var2);

   private native dL a(int var1, String var2);

   private dT() {
      this.compiled$init$5e8b4ea6$524();
   }

   static {
      NativeMethodLookup.lookup(dT.class, 477);
      compiled$clinit$5e8b4ea6();
   }

   private record a() {
      private final String a;
      private final long b;

      private a(String var1, long var2) {
         this.compiled$init$68f241e3$523(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native long b();

      static {
         NativeMethodLookup.lookup(dT.a.class, 476);
      }
   }
}
