package pulse;

import aethereal.NativeMethodLookup;
import java.util.Optional;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.world.item.ItemStack;

public final class rR implements jY {
   public static native Optional<Integer> a(Predicate<ItemStack> var0, boolean var1, boolean var2);

   @Generated
   private rR() {
      this.compiled$init$5e8b5056$1900();
   }

   static {
      NativeMethodLookup.lookup(rR.class, 1771);
   }
}
