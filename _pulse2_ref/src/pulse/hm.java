package pulse;

import aethereal.NativeMethodLookup;

public final class hm {
   private static final ThreadLocal<hm.a> a;

   private hm() {
   }

   public static native void a();

   public static native void b();

   public static native boolean c();

   public static native void a(double var0);

   public static native double d();

   public static native void a(float var0);

   public static native float e();

   static {
      NativeMethodLookup.lookup(hm.class, 923);
      compiled$clinit$5e8b4f3b();
   }

   private static final class a {
      int a;
      double b;
      float c;
   }
}
