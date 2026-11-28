package init;

import aethereal.NativeMethodLookup;
import net.fabricmc.api.ModInitializer;

public class AntiPidor implements ModInitializer {
   public native void onInitialize();

   static {
      NativeMethodLookup.lookup(AntiPidor.class, 6);
   }
}
