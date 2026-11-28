package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

public final class L {
   private static final Set<String> a;

   public static native String a(qK<?> var0);

   public static native boolean b(qK<?> var0);

   private static native boolean g(qK<?> var0);

   public static native boolean c(qK<?> var0);

   public static native String d(qK<?> var0);

   private static native boolean h(qK<?> var0);

   public static native JSONObject a(qK<?> var0, String var1, String var2, boolean var3);

   public static native boolean e(qK<?> var0);

   public static native String a(qK<?> var0, String var1);

   public static native boolean b(qK<?> var0, String var1);

   static native Boolean a(String var0);

   static native String a(String[] var0, String var1);

   private static native Set<Integer> a(qG var0, String var1);

   static native Float b(String var0);

   public static native Color c(String var0);

   private static native Object[] d(String var0);

   public static native String a(Color var0);

   static native String a(float var0);

   public static native JSONArray a(List<qK<?>> var0, boolean var1);

   private static native Map<qK<?>, String> b(List<qK<?>> var0);

   public static native Map<qK<?>, String> a(List<qK<?>> var0);

   private static native String e(String var0);

   public static native L.a a(List<qK<?>> var0, String var1);

   public static native String f(qK<?> var0);

   public static native boolean c(qK<?> var0, String var1);

   private L() {
   }

   static {
      NativeMethodLookup.lookup(L.class, 78);
      compiled$clinit$72889f56();
   }

   public record a() {
      private final qK<?> a;
      private final String b;
      private final List<String> c;

      public a(qK<?> var1, String var2, List<String> var3) {
         this.compiled$init$72de2693$78(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native qK<?> a();

      public native String b();

      public native List<String> c();

      static {
         NativeMethodLookup.lookup(L.a.class, 77);
      }
   }
}
