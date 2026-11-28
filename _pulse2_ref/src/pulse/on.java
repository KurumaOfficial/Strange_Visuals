package pulse;

import aethereal.NativeMethodLookup;
import java.nio.ByteBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class on {
   private on() {
   }

   public static native String a(String var0);

   public static native ByteBuffer b(String var0);

   static {
      NativeMethodLookup.lookup(on.class, 1479);
   }
}
