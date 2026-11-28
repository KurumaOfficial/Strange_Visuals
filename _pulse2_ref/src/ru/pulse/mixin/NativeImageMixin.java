package ru.pulse.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import pulse.jZ;

@Mixin({NativeImage.class})
public class NativeImageMixin implements jZ {
   @Shadow
   private long pixels;

   @Override
   public long pointer() {
      return this.pixels;
   }
}
