package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class ca extends bM {
   private final ItemStack a;
   private final Level b;
   private final LivingEntity c;

   @Generated
   public native ItemStack d();

   @Generated
   public native Level e();

   @Generated
   public native LivingEntity f();

   @Generated
   public ca(ItemStack var1, Level var2, LivingEntity var3) {
      this.compiled$init$5e8b4e94$349(var1, var2, var3);
   }

   static {
      NativeMethodLookup.lookup(ca.class, 308);
   }
}
