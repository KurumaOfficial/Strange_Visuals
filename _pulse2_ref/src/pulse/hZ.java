package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;

public class hZ {
   private boolean a;
   private fQ b;
   private HumanoidArm c;
   private InteractionHand d;
   private InteractionHand e;

   public native void a(Minecraft var1);

   private native boolean b(Minecraft var1);

   private native void a(Minecraft var1, InteractionHand var2);

   private native boolean a(HumanoidArm var1);

   private native boolean a();

   private native void b();

   private native void c();

   private native void a(String var1, Minecraft var2, InteractionHand var3);

   static {
      NativeMethodLookup.lookup(hZ.class, 1018);
   }
}
