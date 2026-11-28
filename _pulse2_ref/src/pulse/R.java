package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class R {
   private static final Map<String, R.a> a;
   private static final Set<String> b;

   public static native boolean a(String var0);

   public static native List<String> a();

   public static native S a(String var0, JSONObject var1, P var2);

   private R() {
   }

   static {
      NativeMethodLookup.lookup(R.class, 84);
      compiled$clinit$72889f5c();
   }

   @FunctionalInterface
   interface a {
      S run(JSONObject var1, P var2);
   }
}
