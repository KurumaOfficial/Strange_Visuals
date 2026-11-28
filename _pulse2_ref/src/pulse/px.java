package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class px {
   public static final RenderPipeline a;
   public static final RenderType b;
   public static final RenderPipeline c;
   public static final RenderType d;
   public static final RenderPipeline e;
   public static final RenderType f;
   public static final RenderType[] g;

   private static native RenderPipeline a(String var0, String var1);

   private static native RenderType a(String var0, RenderPipeline var1);

   private px() {
   }

   static {
      NativeMethodLookup.lookup(px.class, 1553);
      compiled$clinit$5e8b503e();
   }
}
