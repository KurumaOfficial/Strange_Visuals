package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.HumanoidArm;

public class hC {
   private boolean a;
   private boolean b;
   private HumanoidArm c;

   public native void a(Minecraft var1);

   private native boolean a(fQ var1, boolean var2, boolean var3, boolean var4, boolean var5);

   private native void a();

   private native void b();

   private native HumanoidArm a(boolean var1, boolean var2, boolean var3, HumanoidArm var4);

   private native boolean c();

   private native boolean d();

   private native HumanoidArm e();

   private native void f();

   private native HumanoidArm a(HumanoidArm var1);

   private native void g();

   static {
      NativeMethodLookup.lookup(hC.class, 963);
   }
}
