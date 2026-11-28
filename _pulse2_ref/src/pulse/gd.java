package pulse;

import aethereal.NativeMethodLookup;
import com.google.gson.JsonElement;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class gd {
   private static final EnumMap<HumanoidArm, String> a;
   private static final float b = 0.0625F;
   private static final float c = 1.08F;
   private static final float d = 0.4F;
   private static final float e = 0.6F;
   private static final float f = 1.19F;
   private static final float g = 1.3F;
   private static final long h = 500000000L;
   private static final Set<String> i;
   private static final Set<String> j;
   private static final Map<gd.b, RenderType> k;
   private static volatile long l;
   private static volatile boolean m;

   private gd() {
   }

   static native boolean a(
      ga var0, ItemStack var1, LocalPlayer var2, HumanoidArm var3, PoseStack var4, SubmitNodeCollector var5, int var6, float var7, boolean var8
   );

   private static native void a(ga var0, ItemStack var1, LocalPlayer var2, HumanoidArm var3, PoseStack var4, Matrix4f var5);

   private static native void a(ItemTransform var0, PoseStack var1);

   private static native void a(ItemTransform var0, Matrix4f var1);

   private static native InteractionHand a(LocalPlayer var0, HumanoidArm var1);

   private static native ItemTransform a(ItemStack var0, ItemDisplayContext var1, LivingEntity var2);

   private static native ItemTransform a(ItemStackRenderState var0);

   private static native void a(
      gc var0,
      PoseStack var1,
      SubmitNodeCollector var2,
      int var3,
      Identifier var4,
      Map<String, Integer> var5,
      Map<String, Identifier> var6,
      Map<String, ga.g> var7,
      boolean var8,
      boolean var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      float var16,
      float var17,
      ga var18,
      HumanoidArm var19,
      InteractionHand var20,
      ItemStack var21,
      List<String> var22,
      Matrix4f var23,
      boolean var24
   );

   private static native Matrix4f a(Matrix4f var0, String var1, fX.b var2, byte var3, Matrix4f var4, Matrix4f var5);

   private static native byte a(String var0, Map<String, String> var1, Map<String, Byte> var2);

   private static native Matrix4f a(String var0, fX.b var1);

   private static native Matrix4f a(Matrix4f var0, String var1, Map<String, String> var2, Matrix4f var3, Matrix4f var4, Matrix4f var5, Matrix4f var6);

   private static native Matrix4f a(
      Matrix4f var0,
      String var1,
      Map<String, ga.b> var2,
      Matrix4f var3,
      Map<String, ModelPart> var4,
      Map<String, Matrix4f> var5,
      Map<String, String> var6,
      Map<String, Matrix4f> var7,
      gf.b var8,
      HumanoidArm var9,
      InteractionHand var10,
      float var11
   );

   private static native Matrix4f a(
      Matrix4f var0, Matrix4f var1, Matrix4f var2, ga.b var3, gf.b var4, HumanoidArm var5, InteractionHand var6, float var7, String var8
   );

   private static native float a(Matrix4f var0, Matrix4f var1);

   private static native ht.e a(ht.e var0, float var1);

   private static native List<String> a(String var0, Map<String, String> var1);

   private static native ga.b b(String var0, Map<String, ga.b> var1, Map<String, String> var2);

   private static native Map<String, ga.b> a(Map<String, ga.b> var0, JsonElement var1);

   private static native boolean a(Map<String, ga.b> var0);

   private static native Matrix4f a(gf.b var0, ga.b var1);

   private static native Matrix4f a(gf.b var0);

   private static native Matrix4f b(gf.b var0);

   private static native Matrix4f a(String var0, gf.b var1);

   private static native boolean a(String var0);

   private static native boolean b(Map<String, ModelPart> var0);

   private static native boolean a(Map<String, ModelPart> var0, Map<String, List<gc.a>> var1);

   private static native boolean a(String var0, String var1, Map<String, String> var2);

   private static native Matrix4f a(String var0, Map<String, ModelPart> var1, Map<String, Matrix4f> var2, Map<String, String> var3, Map<String, Matrix4f> var4);

   private static native Map<String, Identifier> a(ItemStack var0, ga var1, Map<String, Identifier> var2);

   private static native Identifier a(ItemStack var0, ga var1);

   private static native String a(ItemStack var0, ga.d var1, gd.a var2);

   private static native String a(ItemStack var0);

   private static native Identifier a(String var0, Map<String, Identifier> var1, Map<String, String> var2, Map<String, Identifier> var3, Identifier var4);

   private static native Identifier a(Map<String, Identifier> var0, String var1);

   private static native void a(
      Pose var0, VertexConsumer var1, gc.a var2, int var3, int var4, int var5, float var6, float var7, gd.c var8, boolean var9, boolean var10
   );

   private static native Map<Direction, Boolean> a(gc.a var0, Map<Direction, gc.b> var1);

   private static native Direction c(Map<Direction, gc.b> var0);

   private static native void a(
      Pose var0,
      VertexConsumer var1,
      Direction var2,
      gc.a var3,
      gc.b var4,
      int var5,
      int var6,
      int var7,
      float var8,
      float var9,
      gd.c var10,
      boolean var11,
      boolean var12
   );

   private static native boolean a(Pose var0, Vector3f[] var1, Vector3f var2, boolean var3);

   private static native Vector3f[] a(Direction var0, float var1, float var2, float var3, float var4, float var5, float var6, boolean var7);

   private static native float[] a(float var0, float var1, float var2, float var3, int var4);

   private static native void a(
      Pose var0,
      VertexConsumer var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   );

   private static native boolean a(String var0, Map<String, String> var1, Set<String> var2);

   private static native boolean b(String var0, Map<String, String> var1, Set<String> var2);

   private static native int b(Map<String, Integer> var0, String var1);

   private static native float a(int var0);

   private static native float b(int var0);

   private static native int a(float var0);

   private static native RenderType a(Identifier var0, boolean var1, boolean var2, boolean var3);

   private static native boolean a();

   private static native Boolean b();

   private static native gd.c a(int var0, int var1, int var2, int var3, int var4, int var5, int var6, float var7);

   private static native gd.c a(ga.g var0, int var1, int var2, int var3, ga var4, Identifier var5, int var6, int var7, float var8);

   private static native List<String> a(List<String> var0, List<String> var1);

   static {
      NativeMethodLookup.lookup(gd.class, 799);
      compiled$clinit$5e8b4f13();
   }

   private static final class a {
      private boolean a;
      private String b;
   }

   private record b() {
      private final Identifier a;
      private final boolean b;
      private final boolean c;

      private b(Identifier var1, boolean var2, boolean var3) {
         this.compiled$init$68f3db11$857(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Identifier a();

      public native boolean b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(gd.b.class, 797);
      }
   }

   private record c() {
      private final int a;
      private final float b;

      private c(int var1, float var2) {
         this.compiled$init$68f3db12$858(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native float b();

      static {
         NativeMethodLookup.lookup(gd.c.class, 798);
      }
   }
}
