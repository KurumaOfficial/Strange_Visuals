package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import net.minecraft.client.KeyMapping;
import org.json.JSONObject;

public final class D {
   private static final String a = "pulse:";
   private static final Set<String> b;

   static native S a(JSONObject var0, P var1);

   private static native String a(KeyMapping var0);

   private static native KeyMapping b(String var0);

   private static native kA c(String var0);

   public static native p.a a(String var0, String var1);

   public static native boolean b(String var0, String var1);

   public static native String a(String var0);

   public static native boolean c(String var0, String var1);

   private D() {
   }

   static {
      NativeMethodLookup.lookup(D.class, 61);
      compiled$clinit$72889f4e();
   }
}
