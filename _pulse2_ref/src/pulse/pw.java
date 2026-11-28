package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import org.jspecify.annotations.Nullable;

public final class pw {
   private static final String d = "pulse";
   private static final int e = 6;
   private static final int f;
   public static final RenderPipeline a;
   public static final RenderPipeline b;
   public static final RenderPipeline c;
   private final String g;
   private final int h;
   @Nullable
   private oN i;
   private final oN[] j;
   private final RenderTarget[] k;
   @Nullable
   private oS l;
   @Nullable
   private oK m;
   private boolean n;

   private static native RenderPipeline a(String var0, @Nullable BlendFunction var1);

   public pw(int var1) {
      this("glow", var1);
   }

   public pw(String var1, int var2) {
      this.compiled$init$5e8b503d$1656(var1, var2);
   }

   public native boolean a();

   public native oK b();

   @Nullable
   public native GpuTextureView c();

   @Nullable
   public native GpuTextureView d();

   public native void a(float var1, float var2);

   private native void a(RenderPipeline var1, GpuBufferSlice var2, @Nullable GpuTextureView var3, @Nullable GpuTextureView var4, GpuSampler var5);

   public native void e();

   static {
      NativeMethodLookup.lookup(pw.class, 1552);
      compiled$clinit$5e8b503d();
   }
}
