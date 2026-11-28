package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.json.JSONObject;

public final class y {
   private static final String a = "Control Hub (Shift+Tab) → Друзья → шестерёнка «Настройки аккаунта»";
   private static final List<String> b;
   private static final List<String> c;
   private static final Map<String, String[]> d;

   private static native dH a();

   private static native List<y.a> b();

   private static native dM d(String var0, String var1);

   private static native y.a e(String var0);

   static native String a(dO var0);

   static native dO a(String var0);

   static native String a(dC.a var0);

   static native dC.a b(String var0);

   public static native String c(String var0);

   static native S a(JSONObject var0, P var1);

   public static native p.a a(String var0, String var1);

   public static native boolean b(String var0, String var1);

   public static native String d(String var0);

   public static native boolean c(String var0, String var1);

   private y() {
   }

   static {
      NativeMethodLookup.lookup(y.class, 55);
      compiled$clinit$72889f83();
   }

   private record a() {
      private final String a;
      private final String b;
      private final y.b c;
      private final String d;
      private final List<String> e;
      private final Supplier<String> f;
      private final Predicate<String> g;
      private final Supplier<String> h;
      private final Predicate<String> i;

      a(String var1, String var2, y.b var3, String var4, List<String> var5, Supplier<String> var6, Predicate<String> var7) {
         this(var1, var2, var3, var4, var5, var6, var7, var6, var7);
      }

      private a(
         String var1,
         String var2,
         y.b var3,
         String var4,
         List<String> var5,
         Supplier<String> var6,
         Predicate<String> var7,
         Supplier<String> var8,
         Predicate<String> var9
      ) {
         this.compiled$init$72decf80$54(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native y.b c();

      public native String d();

      public native List<String> e();

      public native Supplier<String> f();

      public native Predicate<String> g();

      public native Supplier<String> h();

      public native Predicate<String> i();

      static {
         NativeMethodLookup.lookup(y.a.class, 53);
      }
   }

   private static enum b {
      a,
      b,
      c;

      final String d;

      private b(String var3) {
         this.compiled$init$72decf81$55(var1, var2, var3);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(y.b.class, 54);
         compiled$clinit$72decf81();
      }
   }
}
