package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.PipelineCache;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import java.util.Set;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public final class oP {
   private static final Logger e;
   public static final DepthStencilState a;
   public static final DepthStencilState b;
   public static final DepthStencilState c;
   public static final ColorTargetState d;
   private static final Set<RenderPipeline> f;
   @Nullable
   private static PipelineCache g;
   private static boolean h;

   private oP() {
   }

   public static native Identifier a(String var0);

   public static native RenderPipeline a(RenderPipeline var0);

   @Nullable
   public static native CompiledRenderPipeline b(RenderPipeline var0);

   public static native DepthStencilState a(CompareOp var0, boolean var1, float var2, float var3);

   public static native ColorTargetState a(BlendFunction var0);

   public static native ColorTargetState a(BlendFunction var0, GpuFormat var1);

   public static native Builder a(Identifier var0, Identifier var1);

   public static native OitPipelineSet a(String var0, Builder var1);

   static {
      NativeMethodLookup.lookup(oP.class, 1514);
      compiled$clinit$5e8b4ff7();
   }
}
