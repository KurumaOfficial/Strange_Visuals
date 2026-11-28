package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public class hl {
   private static final hl a;
   private static final float b = -0.15F;
   private static final float c = -50.0F;
   private static final float d = 0.25F;
   private static final double e = 5.0;
   private float f;
   private float g;
   private float h;
   private double i;

   public hl() {
      this.compiled$init$5e8b4f3a$1001();
   }

   public static native hl a();

   public native void a(LocalPlayer var1);

   private native double b(LocalPlayer var1);

   public native void a(PoseStack var1, LocalPlayer var2, HumanoidArm var3, float var4);

   public native void a(Matrix4f var1, LocalPlayer var2, HumanoidArm var3, float var4);

   private native boolean c(LocalPlayer var1);

   private native boolean a(LocalPlayer var1, HumanoidArm var2);

   private native ItemStack b(LocalPlayer var1, HumanoidArm var2);

   static {
      NativeMethodLookup.lookup(hl.class, 922);
      compiled$clinit$5e8b4f3a();
   }
}
