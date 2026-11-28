package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.client.CameraType;

final class rw {
   private final Map<kA, Boolean> a;
   private final Map<qG, String> b;
   private final Map<String, Boolean> c;
   private CameraType d;

   rw() {
      this.compiled$init$5e8b507b$1865();
   }

   native void a(kA... var1);

   native void a(kA var1);

   static native qG a(kA var0, String var1);

   native String b(kA var1, String var2);

   native void a(CameraType var1);

   native void a(dl var1, String var2, boolean var3);

   native void a(dl var1);

   static {
      NativeMethodLookup.lookup(rw.class, 1736);
   }
}
