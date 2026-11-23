package me.mioclient.mixin;

import me.mioclient.MioContract0481;
import me.mioclient.MioContract0781;
import net.minecraft.world.chunk.PalettedContainer;
import net.minecraft.world.chunk.PalettedContainer.Data;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(PalettedContainer.class)
public class MioType1913 implements MioContract0781 {
   @Shadow
   private volatile Data data;
   private static int protectionSeed;

   @Override
   public MioContract0481 mio$data() {
      return (MioContract0481)(java.lang.Object)(this.data);
   }
}
