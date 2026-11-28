package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public final class hb {
   private hb() {
   }

   public static native void a(HumanoidArm var0);

   public static native void a();

   public static native void a(LocalPlayer var0, HumanoidArm var1, ItemStack var2);

   public static native void b();

   public static native Vec3 a(LocalPlayer var0, HumanoidArm var1);

   static {
      NativeMethodLookup.lookup(hb.class, 898);
   }
}
