package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Vector3f;

public final class gz {
   private static final Map<Identifier, gx> a;

   private gz() {
   }

   public static native void a(ResourceManager var0);

   public static native gx a(Identifier var0);

   private static native gx a(Identifier var0, JsonObject var1);

   private static native void a(
      JsonArray var0, String var1, Map<String, Vector3f> var2, Map<String, Vector3f> var3, Map<String, String> var4, Map<Integer, String> var5
   );

   private static native EnumMap<Direction, gx.d> a(JsonObject var0);

   private static native Direction a(String var0);

   private static native Vector3f a(JsonObject var0, String var1, Vector3f var2);

   private static native void a(JsonObject var0, gx var1);

   private static native boolean a(JsonObject var0, String var1, HumanoidArm var2, gx var3);

   private static native String a(String var0, Set<String> var1, int var2);

   static {
      NativeMethodLookup.lookup(gz.class, 845);
      compiled$clinit$5e8b4f29();
   }
}
