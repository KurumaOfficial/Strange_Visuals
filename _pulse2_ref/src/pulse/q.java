package pulse;

import aethereal.NativeMethodLookup;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.json.JSONObject;

public final class q {
   private static final String f = "ESC → Откаты → Настройки";
   private static final List<String> g;
   private static final List<String> h;
   private static final List<String> i;
   private static final float j = 2.0F;
   private static final String k = "default";
   private static final String l = "snap:";
   private static final int m = 60;
   private static final int n = 80;
   private static final DateTimeFormatter o;
   public static final String a = "save";
   public static final String b = "record";
   public static final String c = "rename";
   public static final String d = "favorite";
   public static final String e = "delete";
   private static final List<String> p;

   private static native String a();

   private static native String a(String var0);

   private static native String b(String var0);

   private static native String c(String var0);

   private static native boolean d(String var0);

   private static native ru.pulse.clips.f.a e(String var0);

   private static native boolean f(String var0);

   private static native List<q.a> b();

   private static native void c();

   private static native q.a a(String var0, String var1, Supplier<Boolean> var2, Consumer<Boolean> var3);

   private static native q.a a(String var0, String var1, List<String> var2, List<String> var3, q.b var4, q.c var5);

   private static native q.a a(String var0, String var1, String var2, int[] var3, q.b var4, q.c var5);

   private static native q.a b(String var0, String var1, Supplier<Float> var2, Consumer<Float> var3);

   private static native q.a a(String var0, String var1, q.b var2, q.c var3);

   private static native q.a g(String var0);

   public static native String a(String var0, String var1);

   public static native String b(String var0, String var1);

   static native S a(JSONObject var0, P var1);

   public static native p.a a(String var0, String var1, String var2);

   private static native boolean h(String var0);

   public static native boolean b(String var0, String var1, String var2);

   public static native String c(String var0, String var1, String var2);

   public static native boolean c(String var0, String var1);

   private static native String i(String var0);

   private static native List<ru.pulse.clips.a> d();

   private static native String a(ru.pulse.clips.a var0);

   private static native ru.pulse.clips.a j(String var0);

   static native S b(JSONObject var0, P var1);

   private static native String k(String var0);

   private static native p.a d(String var0, String var1, String var2);

   private static native boolean e(String var0, String var1, String var2);

   private static native String f(String var0, String var1, String var2);

   private static native boolean d(String var0, String var1);

   private q() {
   }

   static {
      NativeMethodLookup.lookup(q.class, 33);
      compiled$clinit$72889f7b();
   }

   private record a() {
      private final String a;
      private final String b;
      private final q.d c;
      private final List<String> d;
      private final List<String> e;
      private final Supplier<String> f;
      private final Predicate<String> g;

      private a(String var1, String var2, q.d var3, List<String> var4, List<String> var5, Supplier<String> var6, Predicate<String> var7) {
         this.compiled$init$72deb178$32(var1, var2, var3, var4, var5, var6, var7);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native q.d c();

      public native List<String> d();

      public native List<String> e();

      public native Supplier<String> f();

      public native Predicate<String> g();

      static {
         NativeMethodLookup.lookup(q.a.class, 31);
      }
   }

   private interface b {
      int get();
   }

   private interface c {
      void set(int var1);
   }

   private static enum d {
      a,
      b,
      c,
      d,
      e;

      final String f;

      private d(String var3) {
         this.compiled$init$72deb17b$33(var1, var2, var3);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(q.d.class, 32);
         compiled$clinit$72deb17b();
      }
   }
}
