package me.mioclient.mixin;

import me.mioclient.MioContract0481;
import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer.Data;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Data.class)
public class MioType1956 implements MioContract0481 {
   @Shadow
   @Final
   PaletteStorage storage;
   @Shadow
   @Final
   Palette palette;
   private static int protectionSeed;

   @Override
   public PaletteStorage mio$storage() {
      return this.storage;
   }

   @Override
   public Palette mio$palette() {
      return this.palette;
   }
}
