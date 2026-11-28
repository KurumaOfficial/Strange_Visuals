package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.level.Level;

public class ic {
   private static final int a = 5;
   private static final int b = 64;
   private static final float c = 0.64F;
   private static final float d = 0.6F;
   private static final float e = 0.25F;
   private boolean f;
   private boolean g;
   private boolean h;
   private fQ i;
   private long j;
   private boolean k;

   public native void a(Minecraft var1);

   private native boolean a(fQ var1, boolean var2, boolean var3, boolean var4, boolean var5);

   native void a(fO var1, fQ var2, float var3, float var4);

   native void a(fO var1, fQ var2, float var3, float var4, HumanoidArm var5);

   native void a(fO var1, fQ var2, float var3);

   native boolean a(fO var1);

   private static native HumanoidArm c(fO var0);

   native void b(fO var1);

   native void a(fO var1, HumanoidArm var2);

   private native void a(fO var1, fQ var2, boolean var3);

   private static native void a(fO var0, float var1);

   private native void a(Minecraft var1, boolean var2, boolean var3, boolean var4);

   private native void a();

   private native void b();

   private native boolean b(Minecraft var1);

   private native boolean c(Minecraft var1);

   private native int a(Level var1, BlockPos var2);

   private native void c();

   private native void d();

   private native HumanoidArm a(boolean var1, boolean var2, boolean var3, HumanoidArm var4);

   private native boolean e();

   private native boolean f();

   private native boolean g();

   private native HumanoidArm h();

   private native HumanoidArm a(HumanoidArm var1);

   private native boolean a(Minecraft var1, HumanoidArm var2);

   private native boolean d(Minecraft var1);

   private native boolean e(Minecraft var1);

   private native fQ i();

   private native boolean j();

   private native float a(fQ var1, fQ var2, float var3);

   private native boolean f(Minecraft var1);

   private native boolean g(Minecraft var1);

   private native boolean h(Minecraft var1);

   static {
      NativeMethodLookup.lookup(ic.class, 1022);
   }
}
