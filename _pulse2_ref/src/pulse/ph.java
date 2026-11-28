package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;

public final class ph {
   private static final float e = 0.85F;
   public static final RenderPipeline a;
   public static final RenderPipeline b;
   public static final RenderPipeline c;
   public static final RenderPipeline d;
   private static final oN f;
   private static final oN g;
   private static final oN h;
   private static final oN i;
   private static final oN j;
   private static final oN k;
   private static final oN l;
   private static final oN m;
   private static final oN n;
   private static final oN o;
   private static final oS p;

   private static native RenderPipeline a(String var0, String var1);

   private ph() {
   }

   private static native oN a(String var0);

   public static native void a();

   private static native void a(String var0, GpuTextureView var1, RenderPipeline var2, GpuTextureView var3, GpuSampler var4);

   private static native void a(String var0, GpuTextureView var1, GpuTextureView var2, GpuTextureView var3, GpuSampler var4);

   private static native int a(int var0, int var1);

   static {
      NativeMethodLookup.lookup(ph.class, 1535);
      compiled$clinit$5e8b502e();
   }
}
