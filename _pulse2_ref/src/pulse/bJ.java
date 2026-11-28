package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.player.PlayerModel;

public final class bJ {
   private static final bJ.a a;
   private static final bJ.a b;
   private static final float c = 0.1F;
   private static final bJ.a d;
   private static final bJ.a e;
   private static final ModelPart[] f;
   private static boolean g;
   private static boolean h;
   private static boolean i;
   private static final PoseStack j;

   private bJ() {
   }

   public static native boolean a();

   public static native void b();

   public static native void a(boolean var0, boolean var1);

   public static native boolean c();

   public static native void a(PlayerModel var0, bF var1, float[][] var2);

   private static native boolean a(
      ModelPart var0,
      bF var1,
      float[][] var2,
      String var3,
      String var4,
      ModelPart var5,
      ModelPart var6,
      ModelPart var7,
      ModelPart var8,
      ModelPart var9,
      ModelPart var10,
      ModelPart var11,
      ModelPart var12
   );

   private static native void a(float[] var0, float[] var1, ModelPart... var2);

   public static native void a(Pose var0, VertexConsumer var1, int var2, int var3, int var4, boolean var5, boolean var6);

   public static native boolean d();

   public static native float[] e();

   public static native void a(float[] var0);

   public static native void a(PoseStack var0, VertexConsumer var1, int var2, int var3, int var4, boolean var5, boolean var6);

   private static native void a(PoseStack var0, VertexConsumer var1, int var2, int var3, int var4, boolean var5, boolean var6, boolean var7, boolean var8);

   private static native bJ.a a(CubeDeformation var0);

   private static native ModelPart[] a(bJ.a... var0);

   static {
      NativeMethodLookup.lookup(bJ.class, 293);
      compiled$clinit$5e8b4e5e();
   }

   private record a() {
      private final ModelPart a;
      private final ModelPart b;
      private final ModelPart c;
      private final ModelPart d;

      private a(ModelPart var1, ModelPart var2, ModelPart var3, ModelPart var4) {
         this.compiled$init$68f1339b$330(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native ModelPart a();

      public native ModelPart b();

      public native ModelPart c();

      public native ModelPart d();

      static {
         NativeMethodLookup.lookup(bJ.a.class, 292);
      }
   }
}
