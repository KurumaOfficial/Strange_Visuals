package ru.pulse.mixin.optimization;

import net.minecraft.world.entity.Display.TextDisplay;
import net.minecraft.world.entity.Display.TextDisplay.CachedInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import pulse.nr;

@Mixin({TextDisplay.class})
public class TextDisplaySizeMixin implements nr.a {
   @Shadow
   private CachedInfo clientDisplayCache;

   @Override
   public int[] pulse$textSize() {
      CachedInfo var1 = this.clientDisplayCache;
      return var1 == null ? null : new int[]{var1.width(), var1.lines().size() * 10};
   }
}
