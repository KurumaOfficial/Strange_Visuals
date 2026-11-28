package pulse;

import aethereal.NativeMethodLookup;
import java.net.HttpURLConnection;
import java.nio.file.Path;

public final class nK {
   private static final int a = 6;
   private static final int b = 5000;

   private nK() {
   }

   public static native void a();

   private static native void b();

   private static native int a(int var0);

   private static native boolean b(int var0);

   private static native void a(String var0);

   private static native void a(int var0, String var1);

   private static native String a(HttpURLConnection var0) throws Exception;

   private static native Path c();

   private static native Path d();

   private static native Path e();

   private static native String f();

   private static native String g();

   private static native void a(String var0, String var1);

   static {
      NativeMethodLookup.lookup(nK.class, 1447);
   }
}
