package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

final class qU {
   private static final Set<String> a;
   private static final double b = 2.0;
   private static final double c = 0.5;
   private static final double d = 30.0;
   private static final double e = 1.0;
   private static final long f = 1200L;
   private static final long g = 2400L;
   private static final long h = 50L;

   private qU() {
   }

   static native List<JSONObject> a(JSONObject var0, int var1);

   static native JSONObject a(JSONObject var0);

   private static native Object a(Object var0, int var1);

   static native JSONObject b(JSONObject var0);

   static native JSONObject a(JSONObject var0, JSONObject var1, boolean var2);

   private static native boolean a(String var0, Object var1, Object var2);

   private static native double a(Object var0);

   private static native double a(Object var0, Object var1);

   private static native boolean a(JSONArray var0, JSONArray var1);

   private static native boolean b(Object var0, Object var1);

   static {
      NativeMethodLookup.lookup(qU.class, 1697);
      compiled$clinit$5e8b503a();
   }
}
