package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

public final class pL {
   public static final RenderPipeline a;
   private static final oS b;
   private static long c;

   private pL() {
   }

   public static native boolean a();

   public static native boolean a(int var0, float var1);

   static {
      NativeMethodLookup.lookup(pL.class, 1591);
      compiled$clinit$5e8b5012();
   }
}
