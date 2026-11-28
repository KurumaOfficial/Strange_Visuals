package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;

final class m {
   private static final int a = 40;
   private static final ExecutorService b;

   private static native File b();

   static native List<n> a();

   static native void a(List<n> var0);

   private static synchronized native void a(File var0, String var1);

   private static native JsonObject a(n var0);

   private static native JsonObject a(h var0);

   private static native n a(JsonObject var0);

   private static native h b(JsonObject var0);

   private static native e c(JsonObject var0);

   private m() {
   }

   static {
      NativeMethodLookup.lookup(m.class, 25);
      compiled$clinit$72889f77();
   }
}
