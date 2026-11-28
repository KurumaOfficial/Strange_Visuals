package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompiledRenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public final class pZ {
   private static final int a = 2;
   private static final int b = 4;
   private static final Matrix4f c;
   private static final Vector4f d;
   private static final ColorTargetState e;
   private static final RenderPipeline f;
   private static final RenderPipeline g;
   private static final RenderPipeline h;
   private static final RenderPipeline i;
   private static final RenderPipeline j;
   private static final oN k;
   private static final oN l;
   private static final oN m;
   private static float[] n;
   private static int o;
   private static final pV p;
   @Nullable
   private static GpuTexture q;
   @Nullable
   private static GpuTexture r;
   @Nullable
   private static GpuTextureView s;
   @Nullable
   private static GpuTextureView t;
   @Nullable
   private static ByteBuffer u;
   private static final qb.b v;
   private static final String[] w;
   private static final String[] x;
   private static pU y;
   private static pU z;
   private static pU A;
   private static pU B;
   private static pU C;
   private static pU D;

   private pZ() {
   }

   public static native void a();

   private static native RenderPipeline a(String var0, String var1, boolean var2, ColorTargetState var3, String... var4);

   private static native void d();

   public static native void b();

   public static native void a(qa var0, pY var1, qb var2);

   private static native void a(
      CompiledRenderPipeline var0,
      RenderTarget var1,
      GpuBufferSlice var2,
      GpuTextureView var3,
      GpuTextureView var4,
      GpuTextureView var5,
      GpuSampler var6,
      GpuSampler var7
   );

   public static native void a(qa var0);

   public static native void c();

   private static native void a(qb var0);

   private static native ByteBuffer a(int var0);

   private static native void a(float var0, float var1, float var2, float var3, float var4);

   private static native qa.a a(pU var0);

   static {
      NativeMethodLookup.lookup(pZ.class, 1617);
      compiled$clinit$5e8b5020();
   }
}
