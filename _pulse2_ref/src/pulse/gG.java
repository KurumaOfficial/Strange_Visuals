package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.server.packs.resources.ResourceManager;

final class gG {
   private gG.a a;

   gG() {
      this.compiled$init$5e8b4ef6$946();
   }

   native void a(ResourceManager var1);

   native gG.a a();

   static {
      NativeMethodLookup.lookup(gG.class, 866);
   }

   static enum a {
      a,
      b,
      c,
      d;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gG.a.class, 865);
         compiled$clinit$68f36e33();
      }
   }
}
