package pulse;

import aethereal.NativeMethodLookup;

public class b {
   public static native String a();

   public static native String b();

   public static native String c();

   public static native String d();

   public static native String[] e();

   public static native String[] f();

   public static native String[] g();

   public static native String[] h();

   static {
      NativeMethodLookup.lookup(b.class, 8);
   }
}
