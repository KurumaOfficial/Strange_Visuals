package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.nio.file.Path;
import java.util.List;

final class X {
   private static final Gson a;
   private static final Path b;
   private static Path c;

   private X() {
   }

   static native Path a();

   static native JsonObject b();

   static native List<U> a(JsonObject var0);

   static native void a(List<U> var0, int var1);

   private static native String a(JsonObject var0, String var1);

   private static native String a(String var0);

   static {
      NativeMethodLookup.lookup(X.class, 91);
      compiled$clinit$72889f62();
   }
}
