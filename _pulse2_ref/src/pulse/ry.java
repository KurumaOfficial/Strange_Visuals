package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;

public final class ry {
   public static final String a = "passed";
   public static final String b = "skipped";
   public static final boolean c;
   private static final int d = 88;
   private static final long e = 6000L;
   private static final long f = 5000L;
   private static boolean g;
   private static boolean h;
   private static String i;
   private static boolean j;
   private static boolean k;
   private static boolean l;
   private static long m;
   private static long n;

   private ry() {
   }

   private static native Path c();

   private static native void d();

   private static native void e();

   public static native ry.a a();

   public static native void a(String var0);

   public static native void b();

   static {
      NativeMethodLookup.lookup(ry.class, 1740);
      compiled$clinit$5e8b507d();
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(ry.a.class, 1739);
         compiled$clinit$68f929fa();
      }
   }
}
