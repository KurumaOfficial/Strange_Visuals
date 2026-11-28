package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

final class bb {
   private bb() {
   }

   static native JSONObject a(JSONObject var0, JSONObject var1, JSONObject var2);

   private static native JSONArray a(JSONArray var0, JSONArray var1, JSONArray var2);

   private static native Map<String, Object> a(JSONArray var0);

   private static native boolean a(Object var0, Object var1);

   static {
      NativeMethodLookup.lookup(bb.class, 226);
   }
}
