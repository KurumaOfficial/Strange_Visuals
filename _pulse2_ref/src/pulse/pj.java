package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class pj {
   public static final Identifier a;
   public static final Identifier b;
   public static final RenderPipeline c;
   public static final RenderType d;
   public static final RenderType e;

   public static native RenderType a(String var0);

   private pj() {
   }

   static {
      NativeMethodLookup.lookup(pj.class, 1537);
      compiled$clinit$5e8b5030();
   }
}
