package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class nV {
   private static final VertexFormat s;
   public static final RenderPipeline a;
   public static final RenderType b;
   public static final RenderType c;
   public static final RenderPipeline d;
   public static final RenderType e;
   public static final RenderType f;
   public static final RenderPipeline g;
   public static final RenderType h;
   public static final RenderType i;
   public static final RenderPipeline j;
   public static final RenderType k;
   public static final RenderType l;
   public static final RenderPipeline m;
   public static final RenderType n;
   public static final RenderType o;
   public static final RenderPipeline p;
   public static final RenderType q;
   public static final RenderType r;

   private static native RenderPipeline a(String var0, String var1);

   private static native RenderType a(String var0, RenderPipeline var1, Identifier var2);

   private static native RenderPipeline b();

   private nV() {
   }

   public static native void a();

   public static native RenderType a(Identifier var0);

   public static native RenderType b(Identifier var0);

   public static native RenderType a(String var0, Identifier var1);

   static {
      NativeMethodLookup.lookup(nV.class, 1459);
      compiled$clinit$5e8b4fde();
   }
}
