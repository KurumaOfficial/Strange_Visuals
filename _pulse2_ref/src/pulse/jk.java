package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.ItemStack;

public final class jk {
   private jk() {
   }

   public static native void a(ItemStack var0, float var1, float var2, float var3);

   public static native void b(ItemStack var0, float var1, float var2, float var3);

   public static native void a(ItemStack var0, float var1, float var2, float var3, float var4);

   public static native void c(ItemStack var0, float var1, float var2, float var3);

   public static native void d(ItemStack var0, float var1, float var2, float var3);

   static {
      NativeMethodLookup.lookup(jk.class, 1126);
   }
}
