package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.world.entity.player.PlayerModelPart;
import org.json.JSONObject;

public final class H {
   private static final H.c a;
   private static final H.c b;
   private static final H.c c;
   private static final H.c d;
   private static final H.c e;
   private static final H.c f;
   private static final H.c g;
   private static final H.c h;
   private static final H.c i;
   private static final H.c j;
   private static final H.c k;
   private static final Map<String, H.a> l;
   private static final String m = "soundCategory_";
   private static final String n = "modelPart_";
   private static final String o = "lang";

   private static native void a(String var0, H.c var1, Function<Options, OptionInstance<?>> var2);

   static native S a(JSONObject var0, P var1);

   private static native List<String> a();

   private static native H.c c(String var0);

   private static native String a(H.c var0);

   private static native String d(String var0);

   private static native OptionInstance<?> a(Options var0, String var1);

   private static native PlayerModelPart e(String var0);

   private static native String a(Object var0);

   private static native H.d a(OptionInstance<?> var0);

   public static native p.a a(String var0, String var1);

   public static native boolean b(String var0, String var1);

   private static native <T> void a(OptionInstance<T> var0, Object var1);

   private static native H.b a(OptionInstance<?> var0, String var1);

   private static native boolean b(OptionInstance<?> var0, Object var1);

   private static native Double f(String var0);

   private static native Object a(List<?> var0, String var1);

   public static native String a(String var0);

   public static native boolean c(String var0, String var1);

   static native String b(String var0);

   private H() {
   }

   private static native String b(Object var0);

   static {
      NativeMethodLookup.lookup(H.class, 73);
      compiled$clinit$72889f52();
   }

   private record a() {
      private final String a;
      private final H.c b;
      private final Function<Options, OptionInstance<?>> c;

      private a(String var1, H.c var2, Function<Options, OptionInstance<?>> var3) {
         this.compiled$init$72de178f$70(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native H.c b();

      public native Function<Options, OptionInstance<?>> c();

      static {
         NativeMethodLookup.lookup(H.a.class, 69);
      }
   }

   private record b() {
      private final Object a;
      private final String b;

      private b(Object var1, String var2) {
         this.compiled$init$72de1790$71(var1, var2);
      }

      static native H.b a(String var0);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Object a();

      public native String b();

      static {
         NativeMethodLookup.lookup(H.b.class, 70);
      }
   }

   private record c() {
      private final String a;
      private final String b;

      private c(String var1, String var2) {
         this.compiled$init$72de1791$72(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native String b();

      static {
         NativeMethodLookup.lookup(H.c.class, 71);
      }
   }

   private static final class d {
      String a;
      Double b;
      Double c;
      List<?> d;

      private d() {
         this.compiled$init$72de1792$73();
      }

      static {
         NativeMethodLookup.lookup(H.d.class, 72);
      }
   }
}
