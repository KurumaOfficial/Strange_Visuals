package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class lT implements lP {
   private final String a;
   private final ItemStack b;

   public lT(String var1, Item var2, ItemStack var3, int var4) {
      this.compiled$init$5e8b4f9e$1415(var1, var2, var3, var4);
   }

   @Override
   public native String a();

   @Override
   public native String b();

   @Override
   public native ItemStack c();

   static {
      NativeMethodLookup.lookup(lT.class, 1326);
   }
}
