package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.resources.Identifier;

public final class nX {
   private static final String a = "/assets/pulse/textures/loading_64.png";
   private static Identifier b;
   private static boolean c;

   private nX() {
   }

   public static native void a(float var0, float var1, float var2, int var3, PoseStack var4);

   private static native Identifier a();

   static {
      NativeMethodLookup.lookup(nX.class, 1463);
   }
}
