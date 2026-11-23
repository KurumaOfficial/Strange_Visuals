package pulse.utils.game;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public final class EntityUtils {
   private static final EquipmentSlot[] a = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

   public static Vec3d a(Entity var0, float var1) {
      return var0.getLerpedPos(var1);
   }

   public static Vec3d b(Entity var0, float var1) {
      return var0.getLerpedPos(var1);
   }

   public static Vec3d a(Entity var0) {
      return new Vec3d(var0.lastRenderX, var0.lastRenderY, var0.lastRenderZ);
   }

   public static boolean a(LivingEntity var0) {
      if (var0 instanceof PlayerEntity var1) {
         if (!var1.isInvisible()) {
            return false;
         } else {
            for (EquipmentSlot var5 : a) {
               if (!var1.getEquippedStack(var5).isEmpty()) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean b(LivingEntity var0) {
      if (var0 instanceof PlayerEntity var1) {
         if (!var1.isInvisible()) {
            return false;
         } else {
            for (EquipmentSlot var5 : a) {
               if (var1.getEquippedStack(var5).isEmpty()) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   @Generated
   private EntityUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
