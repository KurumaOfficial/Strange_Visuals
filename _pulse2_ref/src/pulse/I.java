package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.Minecraft;
import org.json.JSONObject;

public final class I {
   private static final int a = 8000;

   static native S a(JSONObject var0, P var1);

   private static native String a(String var0);

   private static native String b(String var0);

   private static native Object a();

   private static native Object a(g var0);

   public static native JSONObject a(Minecraft var0, g var1);

   private static native String b();

   static native int a(JSONObject var0);

   private I() {
   }

   static {
      NativeMethodLookup.lookup(I.class, 74);
   }
}
