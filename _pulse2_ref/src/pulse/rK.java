package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;

public final class rK {
   private static final EquipmentSlot[] a;
   private static final int b = 16;

   public static native float a(LivingEntity var0);

   public static native Float b(LivingEntity var0);

   public static native Vec3 a(Entity var0, float var1);

   public static native Vec3 b(Entity var0, float var1);

   public static native Vec3 a(Entity var0);

   public static native boolean c(LivingEntity var0);

   public static native boolean d(LivingEntity var0);

   @Generated
   private rK() {
      this.compiled$init$5e8b504f$1890();
   }

   static {
      NativeMethodLookup.lookup(rK.class, 1761);
      compiled$clinit$5e8b504f();
   }
}
