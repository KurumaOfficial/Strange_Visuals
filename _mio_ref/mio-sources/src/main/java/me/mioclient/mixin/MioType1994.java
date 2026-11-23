package me.mioclient.mixin;

import me.mioclient.MioContract1472;
import net.minecraft.client.option.SimpleOption;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SimpleOption.class)
public class MioType1994 implements MioContract1472 {
   @Shadow
   Object value;
   private static int protectionSeed;

   @Override
   public void forceSetValue(Object var1) {
      this.value = var1;
   }
}
