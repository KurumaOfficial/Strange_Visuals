package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

public final class l {
   private static final l a;
   private d b;
   private final List<n> c;
   private final Queue<Runnable> d;
   private n e;
   private boolean f;
   private int g;
   private d.a h;
   private long i;
   private n j;
   private h k;
   private g l;
   private j m;
   private static final int n = 300;

   public static native l a();

   private l() {
      this.compiled$init$72889f76$25();
   }

   public native void a(d var1);

   public native void b();

   private native void l();

   private native void m();

   public native n c();

   public native List<n> d();

   public native int e();

   public native boolean f();

   public native boolean g();

   public native boolean a(n var1);

   public native void h();

   public native void b(n var1);

   public native void c(n var1);

   public native void a(String var1, g var2);

   public native void a(h var1);

   public native void i();

   private native void a(n var1, g var2);

   public native void j();

   public native j k();

   native void a(j var1);

   native void a(n var1, Long var2);

   private native void a(String var1);

   private native void n();

   public native boolean a(i var1);

   public native List<kA> b(i var1);

   public native void c(i var1);

   public native List<kA> d(i var1);

   private static native String b(String var0);

   static {
      NativeMethodLookup.lookup(l.class, 24);
      compiled$clinit$72889f76();
   }

   private final class a implements d.b {
      private final long b;

      a(long var2) {
         Objects.requireNonNull(l.this);
         super();
         this.compiled$init$72de9eb3$24(l.this, var2);
      }

      private native void a(Runnable var1);

      @Override
      public native void a(String var1);

      @Override
      public native void b(String var1);

      @Override
      public native void a(List<e> var1);

      @Override
      public native boolean a();

      @Override
      public native void b();

      @Override
      public native void c(String var1);

      static {
         NativeMethodLookup.lookup(l.a.class, 23);
      }
   }
}
