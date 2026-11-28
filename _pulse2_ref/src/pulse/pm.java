package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;

public final class pm {
   private static final float e = 0.52F;
   private static final int f = 2;
   private static final float g = 32.0F;
   public static final RenderPipeline a;
   public static final RenderPipeline b;
   public static final RenderPipeline c;
   public static final RenderPipeline d;
   private static final oN[] h;
   private static final oN[] i;
   private static final oN j;
   private static final oS k;
   private static final oS l;
   private static long m;

   private static native RenderPipeline a(String var0, boolean var1);

   private static native RenderPipeline a(String var0);

   private pm() {
   }

   public static native void a(float var0, float var1, int var2, float var3);

   private static native int a(float var0);

   private static native void a(RenderPipeline var0, GpuBufferSlice var1, RenderTarget var2, RenderTarget var3, GpuSampler var4);

   static {
      NativeMethodLookup.lookup(pm.class, 1540);
      compiled$clinit$5e8b5033();
   }
}
