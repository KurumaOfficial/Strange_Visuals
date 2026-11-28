package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

public final class s {
   private static Map<Path, r.h> a;
   private static int b;

   private static native Path a();

   static native S a(JSONObject var0, P var1);

   static native S b(JSONObject var0, P var1);

   private static native String a(Path var0, Path var1);

   public static native void a(Runnable var0);

   private static native r.h a(Path var0) throws IOException;

   public static native p.a a(String var0, String var1, String var2);

   public static native String a(String var0, String var1);

   public static native boolean b(String var0, String var1, String var2);

   public static native boolean c(String var0, String var1, String var2);

   private static native boolean a(String var0, Function<r.h, String> var1);

   private s() {
   }

   static {
      NativeMethodLookup.lookup(s.class, 43);
   }
}
