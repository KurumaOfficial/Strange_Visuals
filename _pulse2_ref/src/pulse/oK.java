package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.ByteBufferBuilder.Result;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.IndexType;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

public final class oK implements AutoCloseable {
   private static final Logger a;
   private static final int b = 600;
   @Nullable
   private static oK c;
   private static final List<oK> d;
   private static boolean e;
   private final String f;
   private final String g;
   private final String h;
   private final Map<RenderType, oK.a> i;
   @Nullable
   private oJ j;
   @Nullable
   private oJ k;
   @Nullable
   private ByteBufferBuilder l;
   private boolean m;
   private boolean n;

   public oK(String var1) {
      this.compiled$init$5e8b4ff2$1611(var1);
   }

   public static native oK a();

   public native VertexConsumer a(RenderType var1);

   public native void a(RenderType var1, int var2);

   public native void b();

   public native void b(RenderType var1);

   public native void a(GpuTextureView var1, @Nullable GpuTextureView var2);

   private native void a(@Nullable RenderType var1, GpuTextureView var2, @Nullable GpuTextureView var3);

   private native void a(List<oK.b> var1, oF var2, GpuBufferSlice var3, GpuTextureView var4, @Nullable GpuTextureView var5);

   @Nullable
   private static native Result a(MeshData var0, int[] var1, ByteBufferBuilder var2);

   private static native long a(long var0, int var2, IndexType var3);

   private native void a(
      List<oK.b> var1,
      @Nullable Result[] var2,
      Map<PrimitiveTopology, Integer> var3,
      oF var4,
      GpuBufferSlice var5,
      GpuTextureView var6,
      @Nullable GpuTextureView var7
   );

   private native void c(@Nullable RenderType var1);

   private native void c();

   @Override
   public native void close();

   private static native void a(oK var0);

   private static native void d();

   static {
      NativeMethodLookup.lookup(oK.class, 1509);
      compiled$clinit$5e8b4ff2();
   }

   private static final class a {
      final ByteBufferBuilder a;
      @Nullable
      BufferBuilder b;
      long c;
      int[] d;
      int e;

      private a() {
         this.compiled$init$68f7202f$1609();
      }

      static {
         NativeMethodLookup.lookup(oK.a.class, 1507);
      }
   }

   private record b() {
      private final RenderType a;
      private final MeshData b;
      @Nullable
      private final int[] c;

      private b(RenderType var1, MeshData var2, @Nullable int[] var3) {
         this.compiled$init$68f72030$1610(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native RenderType a();

      public native MeshData b();

      @Nullable
      public native int[] c();

      static {
         NativeMethodLookup.lookup(oK.b.class, 1508);
      }
   }
}
