package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import net.minecraft.resources.Identifier;

final class ru {
   static final float a = 1.7777778F;
   private static final Map<String, Identifier> b;

   private ru() {
   }

   static native boolean a(ob var0, PoseStack var1, String var2, float var3, float var4, float var5, float var6, float var7);

   private static native Identifier a(String var0);

   static {
      NativeMethodLookup.lookup(ru.class, 1734);
      compiled$clinit$5e8b5079();
   }
}
