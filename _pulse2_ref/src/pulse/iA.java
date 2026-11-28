package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.PotionContents;

public record iA() {
   private final Item a;
   private final PotionContents b;
   private final String c;

   public iA(Item var1, PotionContents var2, String var3) {
      this.compiled$init$5e8b4f2e$1154(var1, var2, var3);
   }

   public static native iA a(ItemStack var0);

   @Override
   public final native String toString();

   @Override
   public final native int hashCode();

   @Override
   public final native boolean equals(Object var1);

   public native Item a();

   public native PotionContents b();

   public native String c();

   static {
      NativeMethodLookup.lookup(iA.class, 1067);
   }
}
