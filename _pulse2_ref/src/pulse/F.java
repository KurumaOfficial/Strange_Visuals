package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.ModContainer;
import org.json.JSONObject;

public final class F {
   private static final Set<String> a;
   private static final String[] b;

   static native List<ModContainer> a();

   static native S a(JSONObject var0, P var1);

   static native JSONObject a(boolean var0);

   private F() {
   }

   static {
      NativeMethodLookup.lookup(F.class, 67);
      compiled$clinit$72889f50();
   }
}
