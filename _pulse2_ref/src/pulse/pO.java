package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public final class pO {
   public static final float a = 0.5F;
   private static final float b = 0.02F;
   private static final float c = 65.0F;
   private static final float d = 1.5F;
   private static final float e = 12.0F;
   private static final float f = 0.6F;
   private static final float g = 0.9975F;
   private static final int h = 120000;
   private static final RenderPipeline i;
   private static final RenderPipeline j;
   private static final RenderPipeline k;
   private final pV l;
   private int m;
   private float n;
   private float o;
   private float p;
   private float q;
   private float r;
   private float s;
   @Nullable
   private oN t;
   private RenderTarget u;
   private final oN[] v;
   private final RenderTarget[] w;
   private final pw x;
   @Nullable
   private oS y;
   @Nullable
   private oS z;
   @Nullable
   private oS A;
   @Nullable
   private GpuBufferSlice B;
   private final pO.b C;
   private boolean D;

   public pO() {
      this.compiled$init$5e8b5015$1703();
   }

   private static native RenderPipeline a(String var0, @Nullable BlendFunction var1);

   public native void a(PoseStack var1, LivingEntity var2, pO.d var3);

   public native void a();

   private native boolean a(LivingEntity var1, Vec3 var2);

   private static native boolean a(RenderType var0);

   private native void a(float var1, float var2, float var3);

   private native void a(float[] var1, int var2, int var3, int var4);

   private native void a(String var1, RenderPipeline var2, Matrix4f var3, GpuTextureView var4, GpuTextureView var5, GpuTextureView var6, GpuSampler var7);

   private native void a(RenderPass var1, GpuTextureView var2, GpuSampler var3);

   private native void a(float var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, int var10);

   private native void a(RenderTarget var1, int[] var2, float var3, float var4, float var5, float var6, Color var7, float var8, GpuSampler var9);

   private static native Color a(Color var0);

   static {
      NativeMethodLookup.lookup(pO.class, 1598);
      compiled$clinit$5e8b5015();
   }

   private final class a implements VertexConsumer {
      private final int b;
      private final float[] c;
      private int d;

      a(PrimitiveTopology var2) {
         Objects.requireNonNull(pO.this);
         super();
         this.compiled$init$68f7a392$1699(pO.this, var2);
      }

      public native VertexConsumer addVertex(float var1, float var2, float var3);

      public native void addVertex(
         float var1, float var2, float var3, int var4, float var5, float var6, int var7, int var8, float var9, float var10, float var11
      );

      public native VertexConsumer setColor(int var1, int var2, int var3, int var4);

      public native VertexConsumer setColor(int var1);

      public native VertexConsumer setUv(float var1, float var2);

      public native VertexConsumer setUv1(int var1, int var2);

      public native VertexConsumer setUv2(int var1, int var2);

      public native VertexConsumer setNormal(float var1, float var2, float var3);

      public native VertexConsumer setLineWidth(float var1);

      public native VertexConsumer setUv3(float var1, float var2);

      static {
         NativeMethodLookup.lookup(pO.a.class, 1595);
      }
   }

   private final class b implements oR.a {
      private final VertexConsumer b;

      private b() {
         Objects.requireNonNull(pO.this);
         super();
         this.compiled$init$68f7a393$1700(pO.this);
      }

      @Override
      public native VertexConsumer buffer(RenderType var1, @Nullable Identifier var2);

      static {
         NativeMethodLookup.lookup(pO.b.class, 1596);
      }
   }

   private static final class c implements VertexConsumer {
      public native VertexConsumer addVertex(float var1, float var2, float var3);

      public native VertexConsumer setColor(int var1, int var2, int var3, int var4);

      public native VertexConsumer setColor(int var1);

      public native VertexConsumer setUv(float var1, float var2);

      public native VertexConsumer setUv1(int var1, int var2);

      public native VertexConsumer setUv2(int var1, int var2);

      public native VertexConsumer setNormal(float var1, float var2, float var3);

      public native VertexConsumer setLineWidth(float var1);

      public native VertexConsumer setUv3(float var1, float var2);

      static {
         NativeMethodLookup.lookup(pO.c.class, 1597);
      }
   }

   public static final class d {
      public float a;
      public Color b;
      public double c;
   }
}
