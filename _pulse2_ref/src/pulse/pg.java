package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import java.util.Map;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class pg {
   private static final RenderPipeline a;
   private static final RenderPipeline b;
   private static final RenderPipeline c;
   private static final RenderPipeline d;
   private static final OitPipelineSet e;
   private static final OitPipelineSet f;
   private static final OitPipelineSet g;
   private static final OitPipelineSet h;
   private static final Map<Identifier, RenderType> i;
   private static final Map<Identifier, RenderType> j;
   private static final Map<Identifier, RenderType> k;
   private static final Map<Identifier, RenderType> l;

   private static native Builder a();

   private static native RenderPipeline a(String var0, BlendFunction var1, boolean var2);

   private static native OitPipelineSet a(String var0, boolean var1, boolean var2);

   public static native RenderType a(Identifier var0, boolean var1, boolean var2);

   private pg() {
   }

   static {
      NativeMethodLookup.lookup(pg.class, 1534);
      compiled$clinit$5e8b502d();
   }
}
