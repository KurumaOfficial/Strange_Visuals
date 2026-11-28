package pulse;

import aethereal.NativeMethodLookup;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class oQ implements PreLaunchEntrypoint {
   public native void onPreLaunch();

   static {
      NativeMethodLookup.lookup(oQ.class, 1515);
   }
}
