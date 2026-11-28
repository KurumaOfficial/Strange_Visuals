package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.List;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Camera;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

@io
public class iH extends in implements jY {
   public static final long a = 5000L;
   private static final double g = 200.0;
   private static final long h = 200L;
   public static volatile boolean b;
   public static volatile double c;
   public static volatile double d;
   private static final int i = 7558143;
   private static final float j = 26.5F;
   private static final float k = 8.0F;
   private static final int l = 16;
   private static final float m = 10.0F;
   private static final float n = 8.5F;
   private static final float o = 20.5F;
   private static final float p = 6.0F;
   private static final int q = 14;
   private static final int r = 11;
   private static final float s = 174.0F;
   private static final float t = 11.0F;
   private static final float u = 3.0F;
   private static final float v = 4.5F;
   private static final float w = 8.0F;
   private static final int x = 11;
   private static final String y = "Ваш цвет";
   private final eX z;
   private final eX.a A;
   private boolean B;
   private long C;
   private boolean D;
   private static final float E = 0.32F;
   private static final float F = 0.85F;
   private static final float G = 0.94F;
   private static final float H = 1.0F;
   private static final float I = 10.0F;
   private static final int J = 20;
   private static final float K = 7.0F;
   private static final float L = 4.5F;
   private static final int M = 13;
   private static final float N = 2.05F;
   private static final float O = 1.5F;
   private static final float P = 0.37F;
   private static final float Q = 0.64F;
   private static final long R = 250L;
   private static final float S = 4.0F;
   private static final float T = 1.5F;
   private static final float U = 2.4F;
   private static final long V = 400L;
   private static final float W = 0.25F;
   private static final float X = 0.12F;
   private static final double Y = 0.025;
   private static final float Z = 36.0F;
   private static final float aa = 22.0F;
   private static final int ab = 16;
   private final List<iH.a> ac;
   private static final int ad = 10;
   private static final long ae = 30000L;
   private final ArrayDeque<Long> af;
   private static final Pattern ag;
   private static int ah;
   private static RenderType ai;
   private static Identifier aj;

   public iH() {
      this.compiled$init$5e8b4f35$1169();
   }

   public native boolean d();

   @Override
   public native void a();

   @Override
   public native void e();

   private native void g();

   private native void h();

   private static native boolean i();

   private native void j();

   private native void k();

   @EventHandler
   public native void a(cs var1);

   public native void a(PoseStack var1);

   private native void a(PoseStack var1, float var2);

   static native String a(int var0);

   private static native void a(PoseStack var0, String var1, int var2, float var3, float var4, float var5, Color var6, float var7, float var8);

   private static native boolean a(LivingEntity var0);

   private native boolean l();

   private native String m();

   private native Integer n();

   private native int o();

   private native void a(iG var1);

   public native void a(String var1, double var2, double var4, double var6, String var8);

   public native void a(String var1, double var2, double var4, double var6, String var8, Integer var9);

   public native void a(int var1, String var2, double var3, double var5, double var7, String var9, Integer var10, iG var11);

   @EventHandler
   public native void a(cf var1);

   private static native double a(String var0);

   public native void f();

   public native void a(Vec3 var1, String var2, boolean var3);

   private native void a(iF var1, String var2, boolean var3);

   private native void a(iF var1, Vec3 var2, String var3, boolean var4);

   private native LivingEntityRenderState b(LivingEntity var1);

   public native void a(Vec3 var1, String var2, boolean var3, LivingEntity var4, float var5, float var6, boolean var7, LivingEntityRenderState var8);

   private native void a(Vec3 var1, boolean var2);

   @EventHandler
   public native void a(ci var1);

   private native void a(PoseStack var1, Camera var2);

   private native void a(PoseStack var1, Camera var2, float var3);

   private native void a(PoseStack var1, VertexConsumer var2, EntityModel var3, LivingEntity var4, float var5, float var6, float var7, float var8, float var9);

   private static native boolean b(String var0);

   private static native void a(Pose var0, VertexConsumer var1, Cube var2, float var3, float var4, float var5, float var6, float var7);

   private static native void a(Pose var0, VertexConsumer var1, AABB var2, float var3, float var4, float var5, float var6, float var7);

   private static native void a(
      Pose var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   );

   private native RenderType a(Identifier var1);

   private native void a(PoseStack var1, Vec3 var2, Vec3 var3, float var4, LivingEntity var5, float var6);

   private static native boolean[] a(EntityModel<?> var0);

   private static native void a(EntityModel<?> var0, boolean[] var1);

   private static native Identifier p();

   @EventHandler(
      priority = -100
   )
   public native void a(cl var1);

   private static native float a(long var0, float var2);

   private native void a(PoseStack var1, ob var2, iH.a var3, float var4, float var5, float var6);

   private native float[] a(iH.a var1);

   private native void q();

   static {
      NativeMethodLookup.lookup(iH.class, 1083);
      compiled$clinit$5e8b4f35();
   }

   public static class a {
      public final Vec3 a;
      public final String b;
      public final long c;
      public final boolean d;
      public Integer e;
      public iG f;
      public Direction g;
      public float h;
      public final LivingEntity i;
      public final float j;
      public final float k;
      public final boolean l;
      public final LivingEntityRenderState m;

      public a(Vec3 var1, String var2, long var3, boolean var5) {
         this(var1, var2, var3, var5, null, 0.0F, 0.0F, false, null);
      }

      public a(Vec3 var1, String var2, long var3, boolean var5, LivingEntity var6, float var7, float var8, boolean var9, LivingEntityRenderState var10) {
         this.compiled$init$68f45ab2$1168(var1, var2, var3, var5, var6, var7, var8, var9, var10);
      }

      public native boolean a();

      public native long b();

      static {
         NativeMethodLookup.lookup(iH.a.class, 1082);
      }
   }
}
