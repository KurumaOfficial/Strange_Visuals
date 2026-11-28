package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.item.ItemStack;

public final class sn {
   private static final Map<UUID, ItemStack> a;

   private sn() {
   }

   public static native void a();

   public static native ItemStack a(UUID var0);

   public static native void b();

   static {
      NativeMethodLookup.lookup(sn.class, 1800);
      compiled$clinit$5e8b5091();
   }
}
