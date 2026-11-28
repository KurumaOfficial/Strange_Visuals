package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

final class gb {
   private gb() {
   }

   static native gc a(ResourceManager var0, Identifier var1);

   private static native float a(JsonArray var0, int var1);

   private static native float a(float var0);

   private static native float b(float var0);

   private static native float c(float var0);

   private static native void a(ModelPart var0, Map<String, ModelPart> var1);

   private static native Map<Direction, gc.b> a(JsonObject var0);

   private static native Direction a(String var0);

   static {
      NativeMethodLookup.lookup(gb.class, 792);
   }
}
