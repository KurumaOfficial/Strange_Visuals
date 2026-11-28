package pulse;

import aethereal.NativeMethodLookup;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class M {
   private static final String[] a;
   private static final Set<String> b;
   private static final Set<String> c;
   private static final Set<String> d;
   private static final int e = 2;
   private static final Map<String, double[]> f;
   private static final double g = 1000.0;

   private static native Object a();

   private static native boolean a(Class<?> var0);

   private static native List<Field> b(Class<?> var0);

   private static native List<M.a> a(Object var0);

   private static native void a(Object var0, String var1, int var2, List<M.a> var3);

   private static native M.a b(String var0);

   static native S a(JSONObject var0, P var1);

   private static native String b();

   private static native String c(String var0);

   private static native String d(String var0);

   private static native String b(M.a var0);

   private static native Object a(Class<?> var0, String var1);

   private static native String a(M.a var0, Object var1);

   public static native p.a a(String var0, String var1);

   public static native boolean b(String var0, String var1);

   private static native boolean b(M.a var0, Object var1);

   public static native String a(String var0);

   public static native boolean c(String var0, String var1);

   private static native boolean b(Object var0);

   private M() {
   }

   static {
      NativeMethodLookup.lookup(M.class, 80);
      compiled$clinit$72889f57();
   }

   private record a() {
      private final String a;
      private final Object b;
      private final Field c;

      private a(String var1, Object var2, Field var3) {
         this.compiled$init$72de2a54$80(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native Object b();

      public native Field c();

      static {
         NativeMethodLookup.lookup(M.a.class, 79);
      }
   }
}
