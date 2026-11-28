package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import net.minecraft.client.resources.model.geometry.BakedQuad;

public final class ns {
   private static final float a = 0.0626F;
   private static final Map<BakedQuad, ns.a> b;

   private ns() {
   }

   public static native List<BakedQuad> a(List<BakedQuad> var0);

   private static native List<BakedQuad> b(List<BakedQuad> var0);

   private static native boolean a(BakedQuad var0);

   static {
      NativeMethodLookup.lookup(ns.class, 1421);
      compiled$clinit$5e8b4ffb();
   }

   private record a() {
      private final int a;
      private final List<BakedQuad> b;

      private a(int var1, List<BakedQuad> var2) {
         this.compiled$init$68f741f8$1514(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native List<BakedQuad> b();

      static {
         NativeMethodLookup.lookup(ns.a.class, 1420);
      }
   }
}
