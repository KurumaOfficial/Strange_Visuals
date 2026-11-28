package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.awt.Color;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public final class pP {
   public static final float a = 0.45F;
   public static final float b = 1.06F;
   public static final float c = 1.15F;
   public static final float d = 0.82F;
   public static final float e = 1.6F;
   public static final float f = 2.0F;
   private static final float h = 0.16F;
   private static final float i = 0.86F;
   static final Identifier g;
   private static final Identifier j;
   private static final Identifier k;
   private static final int l = -14240;
   private static final int m = -12182;
   private static final BlendFunction n;
   private static final BlendFunction o;
   private static final Set<RenderPipeline> p;
   private static final RenderPipeline q;
   private static final RenderPipeline r;
   private static final RenderPipeline s;
   private static final RenderPipeline t;
   private static final RenderPipeline u;
   private static final RenderPipeline v;
   private static final RenderPipeline w;
   private static final RenderPipeline x;
   private static final RenderPipeline y;
   private static final RenderPipeline z;
   private final Matrix4f A;
   private final Matrix4f B;
   private final pU[] C;
   private final GpuBuffer[] D;
   private final int[][] E;
   private py.b F;
   private pU G;

   private static native RenderPipeline a(pP.b var0, String var1, BlendFunction var2, boolean var3, boolean var4, boolean var5);

   public pP() {
      this.compiled$init$5e8b5016$1706();
   }

   private native void a();

   public static native pP.a a(pP.b var0, LivingEntity var1, ItemStack var2, float[] var3);

   private static native float[] a(float[] var0, float var1, Random var2);

   private static native float a(LivingEntity var0);

   private static native void a(pP.a var0, ItemStack var1);

   private static native int a(pz.d var0, float[] var1);

   private static native pz.d a(ItemStack var0, List<py.b> var1);

   public static native void a(pP.a var0, double var1, double var3, double var5, float var7, float var8, Color var9);

   private static native double[] a(pP.a var0, double var1, double var3, double var5);

   public static native void a(pP.a var0, double var1, double var3, double var5, float var7, Color var8);

   private static native int a(ThreadLocalRandom var0, Color var1);

   private static native void a(ThreadLocalRandom var0, float var1, float var2, float[] var3);

   private static native void a(pP.a var0, float var1, float[] var2);

   private static native double[] a(float[] var0, float var1, float var2);

   private static native double[] a(double var0, double var2, double var4, float var6);

   static native void a(
      double var0,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      int var12,
      float var13,
      Identifier var14,
      int var15,
      double var16,
      ja var18
   );

   public native void b(pP.a var1, double var2, double var4, double var6, float var8, float var9, Color var10);

   private native void a(pU var1, pP.a var2, float var3, Color var4, float var5, float var6, float var7);

   private static native py.b b();

   private native void a(RenderPipeline var1, pP.a var2);

   private native void a(RenderPipeline var1, GpuBuffer var2, int var3, int var4);

   private native void a(RenderPass var1, GpuBufferSlice var2, boolean var3);

   private native void a(pP.a var1);

   private native void a(pP.b var1);

   static {
      NativeMethodLookup.lookup(pP.class, 1601);
      compiled$clinit$5e8b5016();
   }

   public static final class a {
      private final pP.b a;
      private final float b;
      private final float c;
      private final float d;
      private final float e;
      private final float f;
      private final py.b[] g;
      private final int[] h;
      private final float[] i;
      private float[] j;
      private float[] k;
      private GpuBuffer l;
      private py.b m;
      private final float[] n;
      private float o;

      private a(pP.b var1, float var2, float var3, float var4, float var5, float var6, py.b[] var7, pz.c var8, float[] var9) {
         this.compiled$init$68f7a753$1704(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      public native pP.b a();

      public native void b();

      static {
         NativeMethodLookup.lookup(pP.a.class, 1599);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e;

      private final String h;
      public final float f;
      public final float g;
      private final String[] i;

      private b(String var3, float var4, float var5, String... var6) {
         this.compiled$init$68f7a754$1705(var1, var2, var3, var4, var5, var6);
      }

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(pP.b.class, 1600);
         compiled$clinit$68f7a754();
      }
   }
}
