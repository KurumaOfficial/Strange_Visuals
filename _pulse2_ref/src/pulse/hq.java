package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;

public class hq {
   private static final hq a;
   private static final int b = 5;
   private static final float c = -18.0F;
   private static final float d = 4.0F;
   private static final float e = -0.12F;
   private static final float f = -0.02F;
   private long g;
   private HumanoidArm h;
   private float i;

   public hq() {
      this.compiled$init$5e8b4f3f$1013();
   }

   public static native hq a();

   public native void a(LocalPlayer var1);

   public native void a(HumanoidArm var1);

   public static native HumanoidArm b(LocalPlayer var0);

   public native void a(PoseStack var1, HumanoidArm var2, float var3);

   static {
      NativeMethodLookup.lookup(hq.class, 932);
      compiled$clinit$5e8b4f3f();
   }
}
