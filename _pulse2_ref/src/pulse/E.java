package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.core.BlockPos;
import org.json.JSONObject;

public final class E {
   public static final String a = "add";
   public static final String b = "edit";
   public static final String c = "rename";
   public static final String d = "delete";
   public static final String e = "here";
   public static final String f = "crosshair";
   private static final String k = "none";
   static final int g = 24;
   static final int h = 30000000;
   static final int i = -2048;
   static final int j = 2048;
   private static final int l = 200;
   private static final Map<String, Integer> m;
   private static final Pattern n;
   private static final Pattern o;
   private static final Pattern p;

   static native String a();

   static native String a(aR.a var0);

   static native aR.a a(String var0);

   static native Integer b(String var0);

   static native String a(int var0);

   private static native String d(String var0, String var1);

   static native E.d c(String var0);

   static native String d(String var0);

   private static native List<aR> b();

   static native E.a e(String var0);

   private static native boolean a(String var0, aR var1);

   static native String a(aR var0);

   private static native boolean c();

   private static native String a(E.c var0);

   private static native BlockPos b(E.c var0);

   static native S a(JSONObject var0, P var1);

   private static native String f(String var0);

   public static native p.a a(String var0, String var1, String var2);

   private static native boolean a(aR var0, E.d var1);

   private static native void d();

   public static native boolean b(String var0, String var1, String var2);

   private static native boolean a(long var0);

   private static native JSONObject b(aR var0);

   public static native String c(String var0, String var1, String var2);

   public static native boolean a(String var0, String var1);

   private static native void a(aR var0, JSONObject var1);

   private static native aR a(long var0, int var2);

   public static native String b(String var0, String var1);

   public static native String c(String var0, String var1);

   private E() {
   }

   static {
      NativeMethodLookup.lookup(E.class, 66);
      compiled$clinit$72889f4f();
   }

   record a() {
      private final aR a;
      private final String b;

      a(aR var1, String var2) {
         this.compiled$init$72de0c4c$63(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native aR a();

      public native String b();

      static {
         NativeMethodLookup.lookup(E.a.class, 62);
      }
   }

   static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(E.b.class, 63);
         compiled$clinit$72de0c4d();
      }
   }

   record c() {
      private final E.b a;
      private final int b;
      private final int c;
      private final int d;

      c(E.b var1, int var2, int var3, int var4) {
         this.compiled$init$72de0c4e$65(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native E.b a();

      public native int b();

      public native int c();

      public native int d();

      static {
         NativeMethodLookup.lookup(E.c.class, 64);
      }
   }

   record d() {
      private final E.c a;
      private final aR.a b;
      private final Integer c;
      private final String d;

      d(E.c var1, aR.a var2, Integer var3, String var4) {
         this.compiled$init$72de0c4f$66(var1, var2, var3, var4);
      }

      native boolean a();

      static native E.d a(String var0);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native E.c b();

      public native aR.a c();

      public native Integer d();

      public native String e();

      static {
         NativeMethodLookup.lookup(E.d.class, 65);
      }
   }
}
