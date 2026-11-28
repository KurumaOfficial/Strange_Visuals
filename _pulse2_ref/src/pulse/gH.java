package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

final class gH {
   native void a();

   native Identifier a(ItemStack var1, Player var2);

   native gx a(Identifier var1);

   native int a(Player var1, ItemStack var2);

   static {
      NativeMethodLookup.lookup(gH.class, 867);
   }
}
