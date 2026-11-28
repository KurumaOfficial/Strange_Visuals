package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class fW {
   public static native Map<String, fQ> a(ResourceManager var0);

   private static native void a(ResourceManager var0, Identifier var1, Map<String, fQ> var2);

   private static native void a(Resource var0, Map<String, fQ> var1);

   private static native fQ a(String var0, JsonObject var1);

   private static native fW.b a(JsonObject var0);

   private static native fS b(String var0, JsonObject var1);

   private static native fW.a a(Map<Float, fW.a> var0, float var1);

   private static native Vector3f a(JsonElement var0, String var1);

   private static native Quaternionf a(JsonElement var0);

   private static native Vector3f b(JsonElement var0);

   private static native Vector3f b(JsonElement var0, String var1);

   private static native boolean a(String var0);

   private static native boolean b(String var0);

   private static native JsonElement c(JsonElement var0);

   private static native void a(Map<String, fQ> var0);

   static {
      NativeMethodLookup.lookup(fW.class, 773);
   }

   private static class a {
      Vector3f a;
      Vector3f b;
      Quaternionf c;
      Vector3f d;
   }

   private record b() {
      private final boolean a;
      private final boolean b;

      private b(boolean var1, boolean var2) {
         this.compiled$init$68f335e5$830(var1, var2);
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
         NativeMethodLookup.lookup(fW.b.class, 772);
      }
   }
}
