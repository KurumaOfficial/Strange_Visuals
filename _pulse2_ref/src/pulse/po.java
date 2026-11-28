package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.RenderPipeline.Builder;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jspecify.annotations.Nullable;

public final class po {
   private static final int d = 64;
   public static final RenderPipeline a;
   public static final RenderPipeline b;
   public static final RenderPipeline c;
   private static final RenderPipeline e;
   private static final RenderPipeline f;
   private static final Map<RenderPipeline, po.a> g;
   private static final int h = 1024;
   private static final oS i;
   private static final Map<po.a, GpuBufferSlice> j;
   private static long k;

   private static native Builder a(String var0, VertexFormat var1);

   private po() {
   }

   public static native void a();

   @Nullable
   public static native po.a a(RenderPipeline var0, String var1);

   public static native boolean a(RenderPipeline var0);

   @Nullable
   public static native RenderPipeline b(RenderPipeline var0);

   public static native RenderPipeline c(RenderPipeline var0);

   public static native GpuBufferSlice a(po.a var0, float[] var1);

   public static native GpuBufferSlice a(po.a var0, Supplier<float[]> var1);

   public static native int a(po.a var0);

   public static native int b(po.a var0);

   private static native TextureAtlasSprite b();

   static {
      NativeMethodLookup.lookup(po.class, 1543);
      compiled$clinit$5e8b5035();
   }

   public static enum a {
      a,
      b,
      c;

      public final int d;
      public final int e;

      private a(int var3, int var4) {
         this.compiled$init$68f81bb2$1645(var1, var2, var3, var4);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(po.a.class, 1542);
         compiled$clinit$68f81bb2();
      }
   }
}
