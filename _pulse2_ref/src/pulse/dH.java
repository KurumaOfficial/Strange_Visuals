package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;

public final class dH {
   private static final dH b;
   private static final long c = 500L;
   public static final long a = 250L;
   private final long d;
   private dH.a e;
   private dE f;
   private dO g;
   private final dC h;
   private final dK i;
   private final List<dL> j;
   private final List<dL> k;
   private final Map<Integer, Long> l;
   private static final long m = 30000L;
   private final Map<Integer, Long> n;
   private volatile String o;
   private final dF p;
   private final List<dG> q;
   private final List<dJ> r;
   private final List<dJ.b> s;
   private dJ t;
   private List<dL> u;
   private long v;
   private long w;
   private boolean x;
   private long y;
   private static final dH.a z;

   public static native dH a();

   public native dH.a b();

   public native void a(dH.a var1);

   public native dE c();

   public native void a(dE var1);

   public native long d();

   public native dO e();

   public native void a(dO var1);

   public native dC f();

   public native dK g();

   public native dL h();

   public native String i();

   public native String j();

   public native boolean a(dL var1);

   public native String k();

   public native List<dL> l();

   public native void m();

   public native List<dL> n();

   public native List<dL> o();

   public native List<dL> p();

   public native dL b(dL var1);

   public native boolean c(dL var1);

   public native boolean d(dL var1);

   public native void a(dL var1, boolean var2);

   public static native boolean a(List<dL> var0, dL var1);

   public native List<dL> q();

   public native List<dL> r();

   public native void a(int var1, String var2);

   public native void e(dL var1);

   public native void a(List<dL> var1, List<dL> var2);

   public native void a(List<dL> var1, List<dL> var2, long var3);

   private native boolean a(dL var1, long var2);

   public native void a(int var1);

   public native String s();

   public native void a(String var1);

   public native boolean f(dL var1);

   public native void g(dL var1);

   public native dF t();

   private static native String i(dL var0);

   private native void E();

   public native void u();

   public native void v();

   public native List<dG> w();

   public native List<dG> x();

   public native List<dJ> y();

   public native List<dJ> z();

   public native List<dJ.b> A();

   public native List<dJ.b> B();

   public native dJ C();

   public native void a(dG var1, dD var2);

   public native void a(dJ var1);

   public native dG b(dJ var1);

   public native dG h(dL var1);

   public native long D();

   private dH() {
      this.compiled$init$5e8b4e9a$503();
   }

   static {
      NativeMethodLookup.lookup(dH.class, 457);
      compiled$clinit$5e8b4e9a();
   }

   public interface a {
      dL a(dO var1);

      String a();

      String b();

      int c();

      String d();

      List<dL> e();

      boolean a(int var1);

      void a(int var1, boolean var2);

      int f();

      int g();

      default void a(dH var1) {
      }
   }
}
