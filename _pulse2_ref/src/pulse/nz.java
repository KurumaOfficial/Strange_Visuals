package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer.Submit;

public final class nz {
   private static final List<nA.c> a;
   private static boolean b;

   private nz() {
   }

   public static native boolean a(ModelFeatureRenderer var0, List<Submit<?>> var1);

   private static native nA.c a(Submit<?> var0);

   static {
      NativeMethodLookup.lookup(nz.class, 1428);
      compiled$clinit$5e8b5002();
   }
}
