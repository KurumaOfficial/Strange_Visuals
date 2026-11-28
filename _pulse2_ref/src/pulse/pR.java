package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.awt.Color;
import java.util.Deque;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class pR {
   private static final int a = 16;
   private static final int b = 7;
   private static final float c = 1.8F;
   private static final Identifier d;
   private static final float e = 0.28F;
   private static final float f = -0.16F;
   private static final float g = 1.16F;
   private static final VertexFormat h;
   private static final RenderPipeline i;
   private static final int j = 96;
   private final Deque<pR.a> k;
   private final Matrix4f l;
   private final Matrix4f m;
   private final pV n;
   private final oS o;

   public pR() {
      this.compiled$init$5e8b5018$1710();
   }

   public native void a(AbstractClientPlayer var1);

   public native void a(float var1, int var2);

   public native void a(PoseStack var1, Vec3 var2, float var3, Color var4, float var5);

   public native void a();

   private static native float a(float var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(pR.class, 1605);
      compiled$clinit$5e8b5018();
   }

   private record a() {
      private final Vec3 a;
      private final float[] b;
      private final int c;
      private final Identifier d;
      private final float e;
      private final long f;

      private a(Vec3 var1, float[] var2, int var3, Identifier var4, float var5, long var6) {
         this.compiled$init$68f7aed5$1708(var1, var2, var3, var4, var5, var6);
      }

      native float a(long var1, float var3);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vec3 a();

      public native float[] b();

      public native int c();

      public native Identifier d();

      public native float e();

      public native long f();

      static {
         NativeMethodLookup.lookup(pR.a.class, 1603);
      }
   }

   private static final class b implements VertexConsumer {
      private static final float[][] a;
      private static final int[] b;
      private final float[] c;
      private int d;
      private float[] e;
      private int f;
      private int g;

      private b() {
         this.compiled$init$68f7aed6$1709();
      }

      public native VertexConsumer addVertex(float var1, float var2, float var3);

      public native VertexConsumer setUv(float var1, float var2);

      public native VertexConsumer setColor(int var1, int var2, int var3, int var4);

      public native VertexConsumer setUv1(int var1, int var2);

      public native VertexConsumer setUv2(int var1, int var2);

      public native VertexConsumer setNormal(float var1, float var2, float var3);

      public native VertexConsumer setLineWidth(float var1);

      public native VertexConsumer setColor(int var1);

      public native VertexConsumer setUv3(float var1, float var2);

      native void a();

      private native void b();

      static {
         NativeMethodLookup.lookup(pR.b.class, 1604);
         compiled$clinit$68f7aed6();
      }
   }
}
