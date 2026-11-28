package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.network.chat.Component;
import org.json.JSONObject;

public final class K {
   private static final int a = 200;
   private static final int b = 300;
   private static final int c = 15;

   static native S a(JSONObject var0, P var1);

   static native S b(JSONObject var0, P var1);

   static native S c(JSONObject var0, P var1);

   private static native String a(Component var0);

   private K() {
   }

   static {
      NativeMethodLookup.lookup(K.class, 76);
   }
}
