package ru.pulse.clips;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;
import meteordevelopment.orbit.EventHandler;
import pulse.cb;
import pulse.jN;
import pulse.jY;

public final class e implements jY {
   private static final e a;
   private static final int b = 160000;
   private static final long c = 8000L;
   private static final long d = 15000L;
   private final c g;
   private final ExecutorService h;
   private boolean i;
   private boolean j;
   private String k;
   private int l;
   private int m;
   private int n;
   private int o;
   private int[] p;
   private String q;
   private long r;
   private long s;
   private String t;
   private boolean u;
   private long v;
   private boolean w;
   private final List<e.a> x;
   private long y;
   private boolean z;
   private final long[] A;
   private final char[] B;
   private long C;
   private String D;
   private static boolean E;
   private static boolean F;

   public static native e a();

   private e() {
      this.compiled$init$2b98a137$221();
   }

   public static native void b();

   public native void c();

   static native int[] a(int var0, int var1, g var2);

   private native void a(ClipsNative.Api var1, int[] var2, g var3, String var4);

   private native void s();

   @EventHandler
   public native void a(cb var1);

   private native boolean t();

   public native void d();

   public native void e();

   private native void a(ClipsNative.Api var1);

   private native Path a(ru.pulse.clips.a.a var1);

   private native void b(ClipsNative.Api var1);

   private native void a(e.a var1, long var2);

   private native void a(String var1, String var2, jN.b var3);

   private native String u();

   public native boolean f();

   public native boolean g();

   public native boolean h();

   public native long i();

   public native boolean j();

   public native String k();

   public native long l();

   public native String m();

   public native boolean n();

   public native long o();

   public native int p();

   public native int q();

   private native void v();

   public native void r();

   static {
      NativeMethodLookup.lookup(e.class, 191);
      compiled$clinit$2b98a137();
   }

   private record a() {
      private final int a;
      private final Path b;
      private final ru.pulse.clips.a.a c;
      private final String d;

      private a(int var1, Path var2, ru.pulse.clips.a.a var3, String var4) {
         this.compiled$init$27f53434$220(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native Path b();

      public native ru.pulse.clips.a.a c();

      public native String d();

      static {
         NativeMethodLookup.lookup(e.a.class, 190);
      }
   }
}
