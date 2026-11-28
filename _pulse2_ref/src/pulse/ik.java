package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;

public class ik {
   private boolean a;

   public native void a(Minecraft var1);

   private native void a();

   static {
      NativeMethodLookup.lookup(ik.class, 1037);
   }
}
