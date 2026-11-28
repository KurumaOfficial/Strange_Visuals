package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class rE {
   private static final EquipmentSlot[] a;

   private rE() {
   }

   public static native List<ItemStack> a(LivingEntity var0);

   static {
      NativeMethodLookup.lookup(rE.class, 1752);
      compiled$clinit$5e8b5049();
   }
}
