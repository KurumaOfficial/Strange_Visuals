package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class gB {
   public static Map<String, ModelPart> a;
   public static Map<String, Vector3f> b;
   public static Map<String, String> c;
   public static Map<String, Matrix4f> d;

   public static native void a(Identifier var0);

   private static native ModelPart a(ModelPart var0, String var1);

   private static native Map<String, ModelPart> a(ModelPart var0);

   private static native Matrix4f a(String var0, Set<String> var1);

   static {
      NativeMethodLookup.lookup(gB.class, 847);
      compiled$clinit$5e8b4ef1();
   }
}
