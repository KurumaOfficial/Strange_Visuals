package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public class lU {
   public static native ItemStack a();

   public static native ItemStack b();

   public static native ItemStack c();

   public static native ItemStack d();

   public static native ItemStack e();

   public static native ItemStack f();

   public static native ItemStack g();

   public static native ItemStack h();

   public static native ItemStack i();

   private static native void a(ItemStack var0, Object... var1);

   private static native void a(ItemStack var0, Component var1, List<Component> var2);

   private static native Component a(String var0);

   static {
      NativeMethodLookup.lookup(lU.class, 1327);
   }
}
