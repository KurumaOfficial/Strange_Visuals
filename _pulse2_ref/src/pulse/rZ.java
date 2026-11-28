package pulse;

import aethereal.LocalMode;
import aethereal.NativeMethodLookup;
import java.security.KeyPair;
import java.security.PublicKey;

public class rZ implements Runnable {
   private static final int a = 2;
   private static volatile byte[] b;
   private static volatile long c;
   private static volatile int d;
   private static volatile long e;
   private static volatile int f;
   private static volatile Thread g;
   private static volatile boolean h;
   private static volatile KeyPair i;
   private static volatile PublicKey j;
   private static volatile boolean k;
   private static volatile String l;
   private static volatile String m;

   private static native String local$native$a$0(String var0);

   private static native String local$native$c$1(int var0);

   private static native int d(int var0);

   public static native byte[] local$native$a$3();

   private static native byte[] e(int var0);

   private static native void f();

   @Override
   public native void run();

   private static native boolean f(int var0);

   public static native byte[] a(byte[] var0, int var1);

   public static native boolean a(int var0);

   public static native void b(int var0);

   public static native boolean b();

   public static native void c();

   public static native void d();

   public static native void e();

   private static native String b(String var0);

   private static native String c(String var0);

   static {
      NativeMethodLookup.lookup(rZ.class, 1782);
      NativeMethodLookup.patchBound(rZ.class, 1782);
      compiled$clinit$5e8b505e();
      LocalMode.initialized(rZ.class);
   }

   private static String a(String var0) {
      return "";
   }

   private static String c(int var0) {
      return "";
   }

   public static byte[] a() {
      return new byte[32];
   }
}
