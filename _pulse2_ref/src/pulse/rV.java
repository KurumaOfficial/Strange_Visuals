package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;

public final class rV {
   private final Item a;
   private ItemStack b;
   private DataComponentMap c;

   public rV(ItemLike var1) {
      this.compiled$init$5e8b505a$1906(var1);
   }

   public static native boolean a();

   public native ItemStack b();

   static {
      NativeMethodLookup.lookup(rV.class, 1777);
   }
}
