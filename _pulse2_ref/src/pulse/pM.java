package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Direction.Axis;
import net.minecraft.core.Direction.AxisDirection;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class pM {
   private static final int[] a;
   private static final int[] b;
   private static final int c = 15;
   private static final int d = 12;
   private static final int e = 64;
   private static final float f = 1.2F;
   private static final float g = 0.5F;
   private static final int h = 0;
   private static final int i = 1;
   private static final int[] j;
   private static final VertexFormat k;
   private static final VertexFormat l;
   private static final RenderPipeline m;
   private static final RenderPipeline n;
   private static final RenderPipeline o;
   private static final RenderPipeline p;
   private static final RenderPipeline q;
   private static final pV r;
   private static final pV s;
   private static final pV t;
   private static final int u = 64;
   private static final oS v;
   private static GpuBufferSlice w;
   private static double x;
   private static double y;
   private static double z;
   private static final double[] A;
   private static double B;
   private static double C;
   private static final int[] D;
   private static final int[] E;
   private static final double[] F;
   private static final float G = 1.8F;

   private static native RenderPipeline a(String var0, VertexFormat var1, boolean var2);

   private pM() {
   }

   public static native void a(PoseStack var0, AABB var1, int var2, boolean var3, qe var4);

   public static native void a(PoseStack var0, Iterable<BlockPos> var1, int var2, qe var3);

   public static native void a(PoseStack var0, Vec3 var1, float var2, int var3, float var4, qe var5);

   public static native void a(PoseStack var0, List<Vec3> var1, int var2, qe var3);

   private static native void a(PoseStack var0, List<Vec3> var1, int var2);

   private static native Vec3 a();

   private static native void a(double var0, double var2, double var4, double var6, double var8);

   private static native void a(int var0, int var1, double var2, double var4, double var6, double var8, double var10, int var12);

   private static native void a(Vec3 var0, float var1);

   private static native void a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9);

   private static native void a(double var0, double var2, double var4, double var6, double var8, double var10, int var12);

   private static native void a(
      double var0, double var2, double var4, int var6, double var7, double var9, double var11, int var13, float var14, float var15, float var16, float var17
   );

   private static native float a(double var0);

   private static native boolean a(Set<BlockPos> var0, BlockPos var1, Direction var2, Axis var3, AxisDirection var4);

   private static native void a(Map<pM.a, List<Integer>> var0, int var1, int var2, int var3, int var4, int var5, int var6);

   private static native double a(int var0, int var1);

   private static native int a(int var0);

   private static native void a(PoseStack var0, qe var1, int var2, boolean var3);

   private static native void a(Matrix4f var0, qe var1, int var2, float var3, int var4, boolean var5);

   private static native void a(Matrix4f var0, qe var1, int var2, float var3, float var4, float var5, int var6, boolean var7);

   private static native void a(Matrix4f var0, qe var1, int var2, float var3, Vec3 var4, float var5, double var6);

   private static native void a(qe var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8);

   private static native float b();

   private static native float c();

   static {
      NativeMethodLookup.lookup(pM.class, 1593);
      compiled$clinit$5e8b5013();
   }

   private record a() {
      private final int a;
      private final int b;
      private final int c;
      private final int d;

      private a(int var1, int var2, int var3, int var4) {
         this.compiled$init$68f79c10$1696(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      public native int d();

      static {
         NativeMethodLookup.lookup(pM.a.class, 1592);
      }
   }
}
