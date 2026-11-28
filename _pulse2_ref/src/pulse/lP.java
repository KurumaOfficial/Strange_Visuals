package pulse;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public interface lP {
   String a();

   String b();

   ItemStack c();

   default Item d() {
      return this.c().getItem();
   }
}
