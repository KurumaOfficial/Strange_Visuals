package pulse.utils.game;

import java.util.Optional;
import java.util.function.Predicate;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import pulse.core.api.IMinecraft;

@Environment(EnvType.CLIENT)
public final class InvUtils implements IMinecraft {
   public static Optional<Integer> a(Predicate<ItemStack> var0, boolean var1, boolean var2) {
      PlayerInventory var3 = d.player.getInventory();
      int var4 = var1 ? 36 : 9;

      for (int var5 = 0; var5 < var4; var5++) {
         ItemStack var6 = var3.getStack(var5);
         if (var0.test(var6)) {
            if (var1 && !var2) {
               return Optional.of(var5 < 9 ? var5 + 36 : var5);
            }

            return Optional.of(var5);
         }
      }

      return Optional.empty();
   }

   @Generated
   private InvUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
