package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Matrix4f;

public final class gI {
   private gI() {
   }

   public static native Matrix4f a(ModelPart var0);

   static {
      NativeMethodLookup.lookup(gI.class, 868);
   }
}
