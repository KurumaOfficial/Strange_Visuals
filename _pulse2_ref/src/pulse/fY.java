package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class fY {
   private fY() {
   }

   static native Map<String, fQ> a(ResourceManager var0, Identifier var1);

   private static native fQ a(String var0, JsonObject var1);

   private static native fS b(String var0, JsonObject var1);

   private static native fY.a a(Map<Float, fY.a> var0, float var1);

   private static native fY.b a(JsonElement var0);

   private static native Quaternionf a(Vector3f var0);

   private static native fY.b b(JsonElement var0);

   private static native fY.b c(JsonElement var0);

   private static native JsonElement d(JsonElement var0);

   private static native fY.c e(JsonElement var0);

   private static native fR a(fR var0);

   private static native void a(fQ var0, JsonObject var1);

   private static native void b(fQ var0, JsonObject var1);

   private static native void a(fQ var0, float var1, JsonElement var2);

   private static native float a(String var0);

   static {
      NativeMethodLookup.lookup(fY.class, 779);
   }

   private static class a {
      Vector3f a;
      Vector3f b;
      Quaternionf c;
      Vector3f d;
      fU e;
      fU f;
      fU g;
   }

   private record b() {
      private final Vector3f a;
      private final fU b;

      private b(Vector3f var1, fU var2) {
         this.compiled$init$68f33d67$836(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vector3f a();

      public native fU b();

      static {
         NativeMethodLookup.lookup(fY.b.class, 777);
      }
   }

   private record c() {
      private final double a;
      private final fR b;

      private c(double var1, fR var3) {
         this.compiled$init$68f33d68$837(var1, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native double a();

      public native fR b();

      static {
         NativeMethodLookup.lookup(fY.c.class, 778);
      }
   }
}
