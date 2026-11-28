package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

public final class G {
   private static final int c = 12;
   static final Set<String> a;
   static final String b = "этот модуль включается и настраивается только вручную";

   public static native boolean a(kA var0);

   static native S a(JSONObject var0, P var1);

   static native S b(JSONObject var0, P var1);

   public static native kA a(String var0);

   public static native L.a a(kA var0, String var1);

   private static native kz b(String var0);

   static native String b(kA var0);

   private static native int e(kA var0);

   static native String c(kA var0);

   private static native List<String> f(kA var0);

   static native boolean d(kA var0);

   public static native p.a a(String var0, String var1);

   public static native boolean b(String var0, String var1);

   public static native p.a a(String var0, String var1, String var2);

   public static native boolean b(String var0, String var1, String var2);

   static native qK<?> c(String var0, String var1);

   static native List<String> a();

   private G() {
   }

   static {
      NativeMethodLookup.lookup(G.class, 68);
      compiled$clinit$72889f51();
   }
}
