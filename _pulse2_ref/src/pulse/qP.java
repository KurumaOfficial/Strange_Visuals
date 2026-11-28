package pulse;

import aethereal.LocalMode;
import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

public final class qP {
   private static final String[] C;
   private static final List<Pattern> D;
   static final int a = 320;
   static final int b = 30;
   static final int c = 300;
   public final long d;
   public final boolean e;
   public final int f;
   public final int g;
   public final int h;
   public final int i;
   public final int j;
   public final int k;
   public final int l;
   public final boolean m;
   public final boolean n;
   public final boolean o;
   public final boolean p;
   public final boolean q;
   public final boolean r;
   private final JSONObject E;
   public final boolean s;
   public final boolean t;
   public final Set<String> u;
   public final Set<String> v;
   public final Map<String, List<String>> w;
   public final List<qP.b> x;
   public final List<qP.b> y;
   public final List<qP.b> z;
   private final List<Pattern> F;
   public final boolean A;
   final JSONObject B;
   private static final String[] G;

   private qP(JSONObject var1) {
      this.compiled$init$5e8b5035$1804(var1);
   }

   native void a();

   public static native qP local$native$a$1(JSONObject var0);

   private static native List<qP.b> a(JSONArray var0);

   private static native Set<String> b(JSONObject var0);

   private static native Set<String> b(JSONArray var0);

   public native boolean a(String var1);

   private static native int a(int var0, int var1, int var2);

   static native String b(String var0);

   public native String c(String var1);

   public native boolean d(String var1);

   static native boolean a(List<qP.b> var0, String var1);

   static native qP.a a(List<qP.b> var0, String var1, String var2, String var3);

   static {
      NativeMethodLookup.lookup(qP.class, 1679);
      compiled$clinit$5e8b5035();
   }

   public static qP a(JSONObject var0) {
      return local$native$a$1((JSONObject)LocalMode.disabledConfig(var0));
   }

   public record a() {
      private final qP.b a;
      private final Matcher b;

      public a(qP.b var1, Matcher var2) {
         this.compiled$init$68f81bb2$1802(var1, var2);
      }

      native JSONObject a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native qP.b b();

      public native Matcher c();

      static {
         NativeMethodLookup.lookup(qP.a.class, 1677);
      }
   }

   public record b() {
      private final String a;
      private final String b;
      private final Pattern c;
      private final Set<String> d;

      public b(String var1, String var2, Pattern var3, Set<String> var4) {
         this.compiled$init$68f81bb3$1803(var1, var2, var3, var4);
      }

      native boolean a(String var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      public native Pattern c();

      public native Set<String> d();

      static {
         NativeMethodLookup.lookup(qP.b.class, 1678);
      }
   }
}
