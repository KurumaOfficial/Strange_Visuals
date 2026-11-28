package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public final class py {
   public static final float a = 0.44F;
   private static final Identifier d;
   private static final Identifier e;
   private static final Identifier f;
   private static final int g = 96;
   static final VertexFormat b;
   private static final RenderPipeline h;
   private static final RenderPipeline i;
   private static final RenderPipeline j;
   private static final RenderPipeline k;
   private static final RenderPipeline l;
   private static final RenderPipeline m;
   static final int c = 256;
   private static final oS n;
   private final Matrix4f o;
   private final Matrix4f p;
   private final pz.c q;
   private final pz.b r;
   private final float[] s;
   private final float[] t;
   private final pV u;
   private final ByteBuffer v;
   private GpuBufferSlice w;
   private py.b x;

   public py() {
      this.compiled$init$5e8b503f$1663();
   }

   static native RenderPipeline a(String var0, String var1, BlendFunction var2, boolean var3, boolean var4);

   public static native py.a a(LivingEntity var0, py.e var1, Vec3 var2);

   static native pz.d a(LivingEntity var0, List<py.b> var1);

   public static native CameraRenderState a();

   private static native float a(float var0, float var1, int var2);

   public static native void a(py.a var0, double var1, double var3, double var5, float var7, Color var8);

   public static native void a(py.a var0, double var1, double var3, double var5, Color var7);

   static native int a(Color var0, float var1);

   public native void a(Camera var1, py.a var2, double var3, double var5, double var7, float var9, float var10, Color var11);

   private native void a(py.a var1, Camera var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11);

   private native void a(
      py.a var1,
      int var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   );

   private native void b();

   private native void a(RenderPipeline var1, py.a var2);

   private native void a(RenderPipeline var1, GpuBuffer var2, int var3, int var4);

   private native void a(RenderPipeline var1, pz.c var2);

   private native void a(RenderPass var1);

   private native void a(py.a var1);

   static {
      NativeMethodLookup.lookup(py.class, 1559);
      compiled$clinit$5e8b503f();
   }

   public static final class a {
      private final py.e a;
      private final py.b[] b;
      private final int[] c;
      private final float d;
      private final float e;
      private final float f;
      private final float g;
      private final float h;
      private final float i;
      private final float j;
      private final float k;
      private final float l;
      private final float m;
      private final float n;
      private final float o;
      private final float[] p;
      private float[] q;
      private GpuBuffer r;

      private a(
         py.e var1,
         py.b[] var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float[] var9,
         float[] var10,
         float var11,
         float[] var12,
         pz.c var13
      ) {
         this.compiled$init$68f8413c$1658(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
      }

      native float[] a();

      public native void b();

      static {
         NativeMethodLookup.lookup(py.a.class, 1554);
      }
   }

   public record b() {
      private final GpuTextureView a;
      private final GpuSampler b;

      public b(GpuTextureView var1, GpuSampler var2) {
         this.compiled$init$68f8413d$1659(var1, var2);
      }

      native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native GpuTextureView b();

      public native GpuSampler c();

      static {
         NativeMethodLookup.lookup(py.b.class, 1555);
      }
   }

   static final class c {
      private static boolean a;
      private final Map<RenderType, py.d> b;

      c() {
         this.compiled$init$68f8413e$1660();
      }

      native boolean a(Consumer<SubmitNodeCollector> var1);

      native VertexConsumer a(RenderType var1);

      native pz.d a(List<py.b> var1);

      private static native boolean b(RenderType var0);

      @Nullable
      private static native py.b c(RenderType var0);

      static {
         NativeMethodLookup.lookup(py.c.class, 1556);
      }
   }

   private static final class d implements VertexConsumer {
      private final py.b a;
      private float[] b;
      private int c;
      private int d;
      private int e;

      d(py.b var1) {
         this.compiled$init$68f8413f$1661(var1);
      }

      public native VertexConsumer addVertex(float var1, float var2, float var3);

      public native VertexConsumer setUv(float var1, float var2);

      public native VertexConsumer setColor(int var1, int var2, int var3, int var4);

      public native VertexConsumer setColor(int var1);

      public native VertexConsumer setLineWidth(float var1);

      public native VertexConsumer setUv1(int var1, int var2);

      public native VertexConsumer setUv2(int var1, int var2);

      public native VertexConsumer setUv3(float var1, float var2);

      public native VertexConsumer setNormal(float var1, float var2, float var3);

      native void a();

      private native void b();

      static {
         NativeMethodLookup.lookup(py.d.class, 1557);
      }
   }

   public static enum e {
      a,
      b,
      c;

      private final String d;

      private e(String var3) {
         this.compiled$init$68f84140$1662(var1, var2, var3);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(py.e.class, 1558);
         compiled$clinit$68f84140();
      }
   }
}
