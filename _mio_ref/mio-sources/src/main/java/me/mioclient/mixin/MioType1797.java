package me.mioclient.mixin;

import java.util.function.Supplier;
import me.mioclient.MioContract0153;
import me.mioclient.MioContract1746;
import net.minecraft.text.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Style.class)
public class MioType1797 implements MioContract0153 {
   private static int protectionSeed;

   @Unique
   @Override
   public Style mio$withColor(Supplier var1) {
      Style var2 = (Style)(java.lang.Object)(this);
      if (var2.getColor() != null) {
         ((MioContract1746)(java.lang.Object)(var2.getColor())).setSupplier(var1);
      }

      return var2;
   }
}
