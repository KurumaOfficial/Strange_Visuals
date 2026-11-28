package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.mojang.renderpearl.api.vertex.VertexFormat.Builder;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

public final class pV {
   private static oJ a;
   private final VertexFormat b;
   private ByteBuffer c;
   private int d;

   public pV(VertexFormat var1) {
      this.compiled$init$5e8b501c$1715(var1);
   }

   public static native GpuBuffer a(String var0, int var1);

   public static native void a(GpuBuffer var0, ByteBuffer var1);

   public native void a();

   public native boolean b();

   public native int c();

   public native void a(int var1);

   public native pV a(float var1);

   public native pV a(float[] var1, int var2, int var3);

   public native pV b(int var1);

   public native void a(String var1, RenderPipeline var2, Matrix4fc var3, Consumer<RenderPass> var4);

   public native void a(String var1, RenderPipeline var2, Matrix4fc var3, GpuTextureView var4, @Nullable GpuTextureView var5, Consumer<RenderPass> var6);

   public native void b(String var1, RenderPipeline var2, Matrix4fc var3, Consumer<RenderPass> var4);

   public static native void a(String var0, RenderPipeline var1, Matrix4fc var2, GpuBuffer var3, int var4, int var5, Consumer<RenderPass> var6);

   public static native GpuBuffer a(String var0, float[] var1, int var2);

   public native void b(String var1, RenderPipeline var2, Matrix4fc var3, GpuTextureView var4, @Nullable GpuTextureView var5, Consumer<RenderPass> var6);

   private static native void a(
      String var0,
      RenderPipeline var1,
      Matrix4fc var2,
      GpuBufferSlice var3,
      int var4,
      GpuTextureView var5,
      @Nullable GpuTextureView var6,
      @Nullable Consumer<RenderPass> var7
   );

   static {
      NativeMethodLookup.lookup(pV.class, 1610);
   }

   public static final class a {
      private a() {
      }

      public static native Builder a(Builder var0, String var1, GpuFormat var2);

      static {
         NativeMethodLookup.lookup(pV.a.class, 1609);
      }
   }
}
