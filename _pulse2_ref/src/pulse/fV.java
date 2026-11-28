package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.slf4j.Logger;

public class fV {
   private static final Logger b;
   private static boolean c;
   public static final String a = "handanim_default";
   private static final String d = "pack:handanim:handanim";
   private static final List<Identifier> e;

   public static native boolean a();

   public static native fQ a(ResourceManager var0, Identifier var1, String var2);

   public static native Map<String, fQ> a(ResourceManager var0);

   public static native Map<String, LinkedHashMap<String, fQ>> b(ResourceManager var0);

   private static native String a(fV.a var0);

   private static native List<fV.a> c(ResourceManager var0);

   private static native Map<Identifier, Boolean> d(ResourceManager var0);

   private static native void a(ResourceManager var0, String var1, String var2, String var3, Map<Identifier, Boolean> var4);

   private static native List<Resource> a(ResourceManager var0, Identifier var1);

   private static native Map<String, Integer> b();

   private static native List<String> c();

   private static native String a(Minecraft var0);

   private static native Map<String, fQ> a(Resource var0);

   private static native Map<String, fQ> a(JsonObject var0, String var1);

   private static native fS a(String var0, JsonObject var1);

   private static native void a(JsonElement var0, TreeMap<Float, fV.b> var1, BiConsumer<fV.b, JsonElement> var2);

   private static native void a(fV.b var0, JsonElement var1);

   private static native fV.b a(Map<Float, fV.b> var0, float var1);

   private static native fV.d a(JsonElement var0, float var1);

   private static native String a(JsonElement var0);

   private static native boolean b(String var0);

   private static native boolean c(String var0);

   private static native JsonElement b(JsonElement var0);

   static native void a(fQ var0, JsonObject var1);

   static native void b(fQ var0, JsonObject var1);

   private static native void a(fQ var0, JsonElement var1);

   private static native void a(fQ var0, float var1, JsonElement var2);

   private static native void b(fQ var0, JsonElement var1);

   private static native float d(String var0);

   private static native fV.c a(JsonObject var0);

   private static native fQ b(String var0, JsonObject var1);

   public static native String a(String var0);

   private static native boolean e(String var0);

   static {
      NativeMethodLookup.lookup(fV.class, 771);
      compiled$clinit$5e8b4ee6();
   }

   private record a() {
      private final Identifier a;
      private final Resource b;
      private final int c;
      private final int d;
      private final int e;

      private a(Identifier var1, Resource var2, int var3, int var4, int var5) {
         this.compiled$init$68f33223$824(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier a();

      public native Resource b();

      public native int c();

      public native int d();

      public native int e();

      static {
         NativeMethodLookup.lookup(fV.a.class, 768);
      }
   }

   private static class b {
      Vector3f a;
      Vector3f b;
      Vector3f c;
      Quaternionf d;
      Vector3f e;
      String f;
      Vector3f g;
      Vector3f h;
      fU i;
      fU j;
      fU k;
      fU l;
      fU m;
      fU n;
   }

   private record c() {
      private final boolean a;
      private final boolean b;

      private c(boolean var1, boolean var2) {
         this.compiled$init$68f33225$826(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native boolean b();

      static {
         NativeMethodLookup.lookup(fV.c.class, 769);
      }
   }

   private record d() {
      private final Vector3f a;
      private final fU b;

      private d(Vector3f var1, fU var2) {
         this.compiled$init$68f33226$827(var1, var2);
      }

      native fV.d a(int var1, int var2, int var3);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vector3f a();

      public native fU b();

      static {
         NativeMethodLookup.lookup(fV.d.class, 770);
      }
   }
}
