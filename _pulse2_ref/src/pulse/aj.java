package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import org.json.JSONObject;
import org.slf4j.Logger;

final class aj {
   private static final Logger c;
   static final int a = 12;
   private static final long d = 45000L;
   private static final long e = 3500L;
   private static final int f = 16;
   private static final int g = 4;
   private static final long h = 12000L;
   private static final int i = 8;
   private static final int j = 256;
   private static final long k = 4000000L;
   private static final int l = 3;
   private static final long m = 5000L;
   private static final int n = 3;
   private static final long o = 2000L;
   private static final long p = 10000L;
   private static final int q = 32768;
   private static final long r = 60000L;
   private final ao s;
   private final Supplier<ap> t;
   private final aj.d u;
   private final long v;
   private ak w;
   private volatile aj.f x;
   private volatile String y;
   private volatile an z;
   private volatile boolean A;
   private volatile ap B;
   private final Object C;
   private boolean D;
   private Runnable E;
   private volatile boolean F;
   private volatile int G;
   private volatile af H;
   private volatile ae I;
   private volatile Path J;
   private volatile Path K;
   private volatile ao.b L;
   private volatile boolean M;
   private boolean N;
   private volatile boolean O;
   private volatile boolean P;
   private volatile boolean Q;
   static final long b = 6000L;
   private volatile long R;
   private volatile boolean S;
   private final AtomicReference<Integer> T;
   private volatile af U;
   private int V;
   private final List<aj.g> W;
   private final List<String> X;
   private int Y;
   private long Z;
   private static final long aa = 10000L;
   private int ab;
   private int ac;
   private boolean ad;
   private boolean ae;
   private long af;
   private volatile int ag;
   private final AtomicReference<String> ah;
   private final ArrayDeque<String> ai;
   private String aj;
   private aj.b ak;
   private final Deque<aj.c> al;
   private final Deque<aj.e> am;
   private long an;
   private int ao;
   private long ap;
   private int aq;
   private long ar;
   private boolean as;
   private int at;
   private int au;
   private double av;
   private int aw;
   private int ax;
   private double ay;
   private long az;
   private boolean aA;

   static native af a(ao.b var0, List<String> var1, Path var2);

   aj(ao var1, Supplier<ap> var2, aj.d var3, long var4, ak var6, int var7) {
      this.compiled$init$5e8b4e5f$130(var1, var2, var3, var4, var6, var7);
   }

   static native aj a(Path var0, ak var1, int var2);

   native void a(ak var1);

   native aj.f a();

   native String b();

   native ao.b c();

   native boolean d();

   native an e();

   native ap f();

   native ae g();

   native boolean h();

   native List<aj.g> i();

   native aj.g j();

   native int k();

   native String l();

   native aj.c m();

   native aj.e n();

   native boolean o();

   private native void a(String var1, String var2, boolean var3);

   private native boolean K();

   private native void a(String var1, String var2);

   private native boolean L();

   private native void M();

   native void p();

   native void q();

   native void r();

   native void s();

   native void t();

   private native void a(Runnable var1);

   private native void d(String var1);

   private native void N();

   private native void a(ap var1);

   native boolean u();

   private native void a(ap var1, String var2, boolean var3);

   private native boolean a(an var1);

   private native void O();

   private native void P();

   private native void Q();

   private native void e(int var1);

   private native aj.a a(ao.b var1, int var2);

   private native void a(ao.b var1);

   private static native void a(Path var0);

   private static native void b(Path var0);

   native void v();

   private native void a(af var1);

   private native void R();

   private native void S();

   private native void T();

   private native void U();

   private native void V();

   private native void W();

   native boolean w();

   native String x();

   private native void a(JSONObject var1);

   private static native String e(String var0);

   native aj.b y();

   native void a(int var1, String var2);

   private native void b(JSONObject var1);

   private native void a(aj.c var1);

   private native void b(af var1);

   private native void X();

   native aj.g a(int var1);

   private native aj.g f(int var1);

   native boolean a(String var1);

   private native boolean f(String var1);

   private native boolean g(String var1);

   private native boolean a(String var1, boolean var2);

   native void z();

   native void b(int var1);

   native void c(int var1);

   private native void g(int var1);

   native void b(String var1);

   private native void h(String var1);

   native void A();

   native void B();

   native void C();

   native void D();

   native void c(String var1);

   private native void i(String var1);

   native String a(boolean var1, String var2);

   private native void a(int var1, boolean var2, String var3);

   native void a(int var1, int var2, double var3);

   native int E();

   native int F();

   private native void Y();

   native void a(boolean var1);

   native boolean G();

   native void d(int var1);

   native void a(int var1, int var2, int var3);

   native void H();

   native void a(int var1, int var2, int var3, boolean var4, int var5, int var6);

   native void a(int var1, int var2, int var3, int var4);

   native void a(int var1, int var2, boolean var3, int var4);

   native void a(int var1, int var2);

   native void b(boolean var1);

   native void I();

   native boolean J();

   static {
      NativeMethodLookup.lookup(aj.class, 126);
      compiled$clinit$5e8b4e5f();
   }

   private static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(aj.a.class, 120);
         compiled$clinit$68f1375c();
      }
   }

   record b() {
      private final int a;
      private final int b;
      private final int c;
      private final String d;
      private final String e;
      private final boolean f;
      private final boolean g;
      private final boolean h;
      private final boolean i;
      private final boolean j;
      private final boolean k;
      private final boolean l;
      private final boolean m;

      b(
         int var1,
         int var2,
         int var3,
         String var4,
         String var5,
         boolean var6,
         boolean var7,
         boolean var8,
         boolean var9,
         boolean var10,
         boolean var11,
         boolean var12,
         boolean var13
      ) {
         this.compiled$init$68f1375d$125(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      public native String d();

      public native String e();

      public native boolean f();

      public native boolean g();

      public native boolean h();

      public native boolean i();

      public native boolean j();

      public native boolean k();

      public native boolean l();

      public native boolean m();

      static {
         NativeMethodLookup.lookup(aj.b.class, 121);
      }
   }

   record c() {
      private final int a;
      private final String b;
      private final String c;
      private final String d;
      private final String e;
      private final int f;

      c(int var1, String var2, String var3, String var4, String var5, int var6) {
         this.compiled$init$68f1375e$126(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native String b();

      public native String c();

      public native String d();

      public native String e();

      public native int f();

      static {
         NativeMethodLookup.lookup(aj.c.class, 122);
      }
   }

   interface d {
      af create(ao.b var1, List<String> var2, Path var3);
   }

   record e() {
      private final String a;
      private final String b;
      private final boolean c;

      e(String var1, String var2, boolean var3) {
         this.compiled$init$68f13760$127(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(aj.e.class, 123);
      }
   }

   static enum f {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(aj.f.class, 124);
         compiled$clinit$68f13761();
      }
   }

   static final class g {
      final int a;
      String b;
      String c;
      boolean d;
      boolean e;
      boolean f;
      boolean g;

      g(int var1, String var2) {
         this.compiled$init$68f13762$129(var1, var2);
      }

      static {
         NativeMethodLookup.lookup(aj.g.class, 125);
      }
   }
}
