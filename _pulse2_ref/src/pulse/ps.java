package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class ps {
   public static final Identifier a;
   public static final RenderPipeline b;
   public static final RenderType c;
   public static final RenderPipeline d;
   public static final RenderPipeline e;
   public static final RenderPipeline f;
   public static final RenderPipeline g;
   public static final RenderType h;
   public static final RenderType i;
   public static final RenderType j;
   public static final RenderType k;
   public static final RenderType[] l;
   public static final RenderPipeline m;

   private static native RenderPipeline a(String var0, String var1);

   private static native RenderType a(String var0, RenderPipeline var1);

   private ps() {
   }

   static {
      NativeMethodLookup.lookup(ps.class, 1547);
      compiled$clinit$5e8b5039();
   }
}
