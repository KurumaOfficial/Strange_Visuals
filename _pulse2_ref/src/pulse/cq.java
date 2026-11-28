package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class cq extends bN {
   private final LivingEntity a;
   private final ItemStack b;

   public cq(LivingEntity var1, ItemStack var2) {
      this.compiled$init$5e8b4ea4$367(var1, var2);
   }

   public native LivingEntity a();

   public native ItemStack b();

   static {
      NativeMethodLookup.lookup(cq.class, 324);
   }
}
