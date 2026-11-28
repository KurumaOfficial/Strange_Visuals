package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

public final class ma implements jY {
   private static final int a = 0;
   private static final int b = 1;
   private static final int c = 2;
   private ItemStack d;
   private int g;
   private int h;
   private int i;

   public ma() {
      this.compiled$init$5e8b4fca$1426();
   }

   public native boolean a();

   public native void b();

   public native void a(boolean var1);

   private native boolean d();

   private native int a(Inventory var1);

   private native boolean a(ItemStack var1);

   static {
      NativeMethodLookup.lookup(ma.class, 1337);
   }
}
