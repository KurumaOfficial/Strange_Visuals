package ru.pulse.mixin.optimization.sign;

import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.level.block.entity.SignText;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pulse.nE;

@Mixin({SignText.class})
public class SignTextWidthsMixin implements nE {
   @Unique
   private final FormattedCharSequence[] pulse$measured = new FormattedCharSequence[4];
   @Unique
   private final int[] pulse$widths = new int[4];
   @Unique
   private int pulse$next;

   @Override
   public int pulse$width(FormattedCharSequence var1) {
      for (int var2 = 0; var2 < 4; var2++) {
         if (this.pulse$measured[var2] == var1) {
            return this.pulse$widths[var2];
         }
      }

      return -1;
   }

   @Override
   public void pulse$width(FormattedCharSequence var1, int var2) {
      this.pulse$measured[this.pulse$next] = var1;
      this.pulse$widths[this.pulse$next] = var2;
      this.pulse$next = this.pulse$next + 1 & 3;
   }
}
