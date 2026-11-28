package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public abstract class kA implements jY {
   private final String c;
   private final String d;
   private final String g;
   private final kz h;
   private int i;
   public static volatile int a;
   private boolean j;
   private volatile boolean k;
   private volatile long l;
   private volatile long m;
   private boolean n;
   private final List<qK<?>> o;
   public static volatile long b;

   public native void a(int var1);

   public native boolean a();

   public kA() {
      this.compiled$init$5e8b4f6c$1324();
   }

   public native void b();

   public native void a(boolean var1);

   public native void b(boolean var1);

   public native void c();

   public native void d();

   public native void e();

   public native void a(jb.a var1);

   public native void f();

   public native String g();

   public native String h();

   public native String i();

   public native kz j();

   public native int k();

   public native boolean l();

   public native boolean m();

   public native boolean n();

   public native List<qK<?>> o();

   static {
      NativeMethodLookup.lookup(kA.class, 1238);
      compiled$clinit$5e8b4f6c();
   }
}
