package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.Map;

public final class kh {
   private static final String a = "/assets/pulse/i18n/";
   private static final String b = "language.txt";
   private static volatile kh.a c;
   private static volatile Map<String, String> d;
   private static volatile Map<String, Boolean> e;
   private static volatile boolean f;
   private static volatile int g;
   private static int h;

   private kh() {
   }

   public static native kh.a a();

   public static native int b();

   public static native boolean c();

   public static native String a(String var0);

   public static native String a(String var0, Object... var1);

   public static native String a(long var0, String var2, String var3, String var4);

   public static native void d();

   public static native void e();

   public static native void a(kh.a var0);

   private static native void f();

   private static native void b(kh.a var0);

   private static native Map<String, String> c(kh.a var0);

   private static native Path h();

   private static native void d(kh.a var0);

   static {
      NativeMethodLookup.lookup(kh.class, 1195);
      compiled$clinit$5e8b4f93();
   }

   private static native kh.a g();

   private static native kh.a a(Path var0);

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f,
      g,
      h,
      i,
      j;

      public final String k;
      public final String l;

      private a(String var3, String var4) {
         this.compiled$init$68f5bb90$1278(var1, var2, var3, var4);
      }

      static native kh.a a(String var0);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(kh.a.class, 1194);
         compiled$clinit$68f5bb90();
      }
   }
}
