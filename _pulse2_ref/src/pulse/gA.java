package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.Identifier;
import org.joml.Vector3f;

public class gA {
   public static Map<String, ModelPart> a;
   public static Map<String, Vector3f> b;

   public static native void a(Identifier var0);

   static {
      NativeMethodLookup.lookup(gA.class, 846);
      compiled$clinit$5e8b4ef0();
   }
}
