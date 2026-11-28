package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import org.json.JSONObject;

public final class O {
   public static final int a = 40000;
   public static final int b = 80000;
   public static final int c = 88000;
   public static final int d = 2000;
   public static final int e = 32;
   public static final String f = "{\"error\":\"result too large - ask for a narrower query\"}";

   public static native int a(String var0);

   public static native int b(String var0);

   static native int a(String var0, boolean var1, String var2);

   public static native List<S> a(List<String> var0, List<S> var1, int var2);

   public static native JSONObject a(JSONObject var0, List<String> var1, List<S> var2);

   private O() {
   }

   static {
      NativeMethodLookup.lookup(O.class, 82);
   }
}
