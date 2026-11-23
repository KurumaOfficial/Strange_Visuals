package me.mioclient;

import net.minecraft.util.collection.PaletteStorage;
import net.minecraft.world.chunk.Palette;
import net.minecraft.world.chunk.PalettedContainer;

public interface MioContract0481 {
   PaletteStorage mio$storage();

   Palette mio$palette();

   static PaletteStorage m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PalettedContainer var0) {
      MioContract0781 var1 = (MioContract0781)var0;
      MioContract0481 var2 = var1.mio$data();
      return var2.mio$storage();
   }

   static Palette m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(PalettedContainer var0) {
      MioContract0781 var1 = (MioContract0781)var0;
      MioContract0481 var2 = var1.mio$data();
      return var2.mio$palette();
   }
}
