package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.item.ItemStack;
import org.json.JSONObject;

public final class B {
   static native S a(JSONObject var0, P var1);

   static native Object a(ItemStack var0);

   static native Object b(ItemStack var0);

   private B() {
   }

   static {
      NativeMethodLookup.lookup(B.class, 58);
   }
}
