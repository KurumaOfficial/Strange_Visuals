package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;

public class qV {
   private qV() {
   }

   public static native Identifier a(AbstractClientPlayer var0);

   public static native Identifier b(AbstractClientPlayer var0);

   static {
      NativeMethodLookup.lookup(qV.class, 1698);
   }
}
