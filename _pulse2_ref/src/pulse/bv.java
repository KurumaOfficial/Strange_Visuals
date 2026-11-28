package pulse;

import aethereal.NativeMethodLookup;

public final class bv {
   private static final String a = "1384570279199768750";
   private static final int b = 0;
   private static final int c = 1;
   private static final long d = 4000L;
   private static final long e = 15000L;
   private static final bv f;
   private final long g;
   private volatile boolean h;
   private Thread i;
   private bu j;
   private String k;

   public bv() {
      this.compiled$init$5e8b4e8a$297();
   }

   public static native bv a();

   public native void b();

   public native void c();

   private native void d();

   private native boolean e();

   private native String f();

   private native String g();

   private native int h();

   private native String i();

   private native String j();

   private native long k();

   private native void l();

   private native void a(long var1) throws InterruptedException;

   static {
      NativeMethodLookup.lookup(bv.class, 259);
      compiled$clinit$5e8b4e8a();
   }
}
