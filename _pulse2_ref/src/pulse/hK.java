package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public final class hK {
   private static final int a = 40;
   private static final float b = 3.4F;
   private static final float c = 0.2F;
   private static final String d = "start_here_if_off_hand_item";
   private static final String e = "start_if_offhand_item";
   private static final String f = "stop_if_offhand_item";
   private int g;
   private boolean h;
   private boolean i;
   private fQ j;

   public native void a(Minecraft var1);

   private native void a(Minecraft var1, fO var2, fQ var3);

   private native HumanoidArm a(Minecraft var1, fQ var2, float var3);

   private native boolean b(Minecraft var1);

   private native HumanoidArm c(Minecraft var1);

   private native void a(String var1, Minecraft var2, HumanoidArm var3);

   private native HumanoidArm a(LocalPlayer var1, InteractionHand var2);

   private native float a(Minecraft var1, fQ var2);

   private native boolean a(fO var1);

   private native Float a(fQ var1, String var2);

   private native boolean d(Minecraft var1);

   private native boolean e(Minecraft var1);

   private native boolean f(Minecraft var1);

   private native void b(fO var1);

   private native void c(fO var1);

   private native void a();

   static {
      NativeMethodLookup.lookup(hK.class, 980);
   }
}
