package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.Map;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class hg {
   private static final RenderPipeline a;
   private static final OitPipelineSet b;
   private static final Map<hg.a, RenderType> c;

   private hg() {
   }

   public static native void a();

   public static native RenderType a(Identifier var0, boolean var1);

   private static native RenderType a(hg.a var0);

   static {
      NativeMethodLookup.lookup(hg.class, 914);
      compiled$clinit$5e8b4f35();
   }

   private record a() {
      private final Identifier a;
      private final boolean b;

      private a(Identifier var1, boolean var2) {
         this.compiled$init$68f45ab2$992(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier a();

      public native boolean b();

      static {
         NativeMethodLookup.lookup(hg.a.class, 913);
      }
   }
}
