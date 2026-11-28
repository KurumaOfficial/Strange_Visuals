package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.HumanoidArm;

public final class hX {
   private static final float a = 0.02F;
   private static float b;
   private static HumanoidArm c;

   public native void a(Minecraft var1);

   public static native int a(HumanoidArm var0);

   public static native boolean a();

   public static native float b();

   static {
      NativeMethodLookup.lookup(hX.class, 1013);
      compiled$clinit$5e8b4f26();
   }
}
