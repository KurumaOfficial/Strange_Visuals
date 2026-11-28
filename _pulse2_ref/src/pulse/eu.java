package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import net.minecraft.resources.Identifier;

public final class eu extends df {
   private static final String a = "/assets/pulse/textures/ui/agent_logo.png";
   private static final Map<Integer, Identifier> b;
   private final int c;
   private float d;

   public eu(int var1) {
      super(var1 / 2.0F, var1 / 2.0F);
      this.compiled$init$5e8b4ee6$583(var1);
   }

   public native eu a(float var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   public static native void a(PoseStack var0, ob var1, float var2, float var3, int var4);

   public static native void a(PoseStack var0, ob var1, float var2, float var3, int var4, float var5);

   private static native Identifier a(int var0);

   private static native NativeImage a(NativeImage var0, int var1);

   static {
      NativeMethodLookup.lookup(eu.class, 536);
      compiled$clinit$5e8b4ee6();
   }
}
