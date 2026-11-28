package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import org.joml.Vector4fc;
import org.jspecify.annotations.Nullable;

public final class oO {
   private oO() {
   }

   @Nullable
   public static native RenderPass a(String var0, GpuTextureView var1, @Nullable GpuTextureView var2, @Nullable Vector4fc var3, boolean var4);

   @Nullable
   public static native RenderPass a(String var0, boolean var1);

   public static native void a(RenderPass var0, RenderPipeline var1, GpuTextureView var2, GpuSampler var3);

   public static native void a(RenderTarget var0);

   static {
      NativeMethodLookup.lookup(oO.class, 1513);
   }
}
