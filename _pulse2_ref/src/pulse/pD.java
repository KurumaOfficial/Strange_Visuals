package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

public final class pD {
   public static final Identifier a;
   public static final Identifier b;
   public static final Identifier c;
   public static final Identifier d;
   public static final Identifier e;
   public static final Identifier f;
   public static final Identifier g;
   public static final Identifier h;
   public static final Identifier i;
   public static final Identifier j;
   public static final RenderPipeline k;
   public static final RenderPipeline l;
   public static final RenderType m;
   public static final RenderType n;
   public static final RenderType o;
   public static final RenderType p;
   public static final RenderType q;
   public static final RenderType r;
   public static final RenderType s;
   public static final RenderType t;
   public static final RenderType u;
   public static final RenderType v;
   public static final RenderType w;
   public static final RenderType x;
   public static final RenderType y;
   public static final RenderType z;
   public static final RenderType A;
   public static final RenderType B;
   public static final RenderType C;
   public static final RenderType D;
   public static final RenderType E;
   public static final RenderPipeline F;
   public static final RenderType G;
   public static final RenderType[] H;
   private static final Map<Identifier, RenderType> I;
   private static final Map<Identifier, RenderType> J;

   private static native RenderPipeline a(String var0, BlendFunction var1);

   private static native RenderType a(String var0, RenderPipeline var1, Identifier var2);

   public static native RenderType a(Identifier var0, boolean var1);

   private pD() {
   }

   static {
      NativeMethodLookup.lookup(pD.class, 1571);
      compiled$clinit$5e8b500a();
   }
}
