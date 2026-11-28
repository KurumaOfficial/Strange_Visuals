package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class pF {
   public static final RenderPipeline a;
   public static final RenderType b;
   public static final RenderPipeline c;

   public static native RenderType a(Identifier var0);

   private pF() {
   }

   static {
      NativeMethodLookup.lookup(pF.class, 1576);
      compiled$clinit$5e8b500c();
   }
}
