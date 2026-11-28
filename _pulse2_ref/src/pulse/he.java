package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ArmorModelSet;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class he {
   private static PlayerModel a;
   private static PlayerModel b;
   private static final rV c;
   private static final rV d;
   private static final Vector3f e;
   private static final float f = -0.14F;
   private static final float g = 0.11F;
   private static final float h = 0.14F;
   private static final float i = -0.17F;
   private static final float j = -0.02F;
   private static final float k = -0.04F;
   private static final float l = 0.04F;
   private static final float m = -0.04F;
   private static final float n = 0.04F;
   private static final Identifier o;
   private static final Identifier p;
   private static final Identifier q;
   private static final Identifier r;
   private static final Identifier s;
   private static final Identifier t;
   private static final Identifier u;
   private static final Identifier v;
   private static final Identifier w;
   private static final Identifier x;
   private static final Identifier y;
   private static final Identifier z;
   private static final int A = 40;
   private static final int B = 28;
   private static final int C = 32;
   private static final int D = 60;
   private static final int E = 16;
   private static final int F = 4;
   private static final int G = 40;
   private static final int H = 40;
   private static final int I = 28;
   private static final int J = 16;
   private static final int K = 16;
   private static final float L = 0.45F;
   private static final float M = 0.09F;
   private static final float N = 0.65F;
   private static final float O = 0.15F;
   private static final float P = 30.0F;
   private static final float Q = 60.0F;
   private static final Map<String, he.d> R;
   private static final float S = 7.65E-4F;
   private static final float T = 0.1275F;
   private static final Map<Identifier, Integer> U;
   private static final Map<Identifier, Boolean> V;
   private static boolean W;
   private static boolean X;
   private static final float Y = 0.55F;
   private static final EnumMap<HumanoidArm, Matrix4f> Z;
   private static final EnumMap<HumanoidArm, Float> aa;
   private static final EnumMap<HumanoidArm, he.c> ab;
   private static final EnumMap<HumanoidArm, Float> ac;
   private static final EnumMap<HumanoidArm, he.b> ad;
   private static long ae;
   private static final ThreadLocal<Boolean> af;
   private static final ThreadLocal<Boolean> ag;
   private static volatile boolean ah;
   private static final float ai = 0.0F;
   private static final float aj = 0.0F;
   private static final float ak = 0.0F;
   private static final float al = 0.0F;
   private static final float am = 0.1F;
   private static final float an = 0.16F;
   private static final float ao = 0.08F;
   private static final float ap = 0.13F;
   private static final float aq = 0.45F;
   private static final float ar = 0.12F;
   private static final float as = 0.35F;
   private static final TagKey<Item> at;
   private static final Map<Item, EnumMap<ItemDisplayContext, ItemTransform>> au;
   private static AvatarRenderer av;
   private static HumanoidArmorLayer<?, ?, ?> aw;
   private static HumanoidModel<?> ax;
   private static HumanoidModel<?> ay;
   private static EquipmentLayerRenderer az;
   private static final float aA = 0.56F;
   private static final float aB = -0.52F;
   private static final float aC = -0.72F;

   public static native void a();

   private static native void a(PoseStack var0, Matrix4f var1, HumanoidArm var2, boolean var3);

   public static native boolean a(InteractionHand var0);

   public static native void a(FirstPersonHandsAndItemsRenderer var0, LocalPlayer var1, float var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   private static native boolean a(LocalPlayer var0);

   private static native void a(PoseStack var0);

   public static native boolean a(AbstractClientPlayer var0, InteractionHand var1);

   private static native void c(AbstractClientPlayer var0, InteractionHand var1);

   public static native boolean b(AbstractClientPlayer var0, InteractionHand var1);

   public static native boolean b();

   private static native void b(boolean var0);

   public static native boolean c();

   private static native void c(boolean var0);

   private static native float a(HumanoidArm var0, float var1);

   private static native float a(LocalPlayer var0, HumanoidArm var1, float var2);

   private static native float b(HumanoidArm var0, float var1);

   private static native boolean d();

   private static native float e();

   private static native float a(float var0, HumanoidArm var1);

   private static native boolean b(LocalPlayer var0);

   private static native boolean c(LocalPlayer var0);

   private static native void f();

   private static native boolean a(fQ var0, boolean var1);

   public static native ItemTransform a(ItemStack var0, ItemDisplayContext var1);

   public static native void a(ItemStack var0, ItemDisplayContext var1, ItemTransform var2);

   private static native ItemTransform a(ItemTransform var0);

   public static native Matrix4f a(LocalPlayer var0, HumanoidArm var1);

   public static native void b(FirstPersonHandsAndItemsRenderer var0, LocalPlayer var1, float var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   public static native void a(AbstractClientPlayer var0, float var1, PoseStack var2, SubmitNodeCollector var3, int var4, HumanoidArm var5);

   public static native void b(AbstractClientPlayer var0, float var1, PoseStack var2, SubmitNodeCollector var3, int var4, HumanoidArm var5);

   private static native void a(ModelPart var0, ModelPart var1);

   private static native void a(AbstractClientPlayer var0, ModelPart var1, ModelPart var2, HumanoidArm var3);

   private static native void b(ModelPart var0);

   private static native void a(PlayerModel var0, PoseStack var1);

   private static native boolean g();

   private static native boolean a(fQ var0);

   private static native void a(
      AvatarRenderer var0,
      AvatarRenderState var1,
      PlayerModel var2,
      AbstractClientPlayer var3,
      HumanoidArm var4,
      PoseStack var5,
      SubmitNodeCollector var6,
      int var7
   );

   private static native void a(
      ModelPart var0, LayerType var1, ResourceKey<EquipmentAsset> var2, ItemStack var3, Identifier var4, PoseStack var5, SubmitNodeCollector var6, int var7
   );

   private static native boolean a(AvatarRenderer var0);

   private static native HumanoidModel<?> a(ArmorModelSet<?> var0);

   private static native ModelPart c(ModelPart var0);

   private static native List<Cube> d(ModelPart var0);

   private static native Map<String, ModelPart> e(ModelPart var0);

   private static native void a(ModelPart var0, ModelPart var1, Matrix4f var2, LocalPlayer var3, HumanoidArm var4, float var5);

   private static native void a(LocalPlayer var0, HumanoidArm var1, Matrix4f var2);

   private static native void a(Matrix4f var0, LocalPlayer var1, HumanoidArm var2, float var3);

   private static native boolean a(LocalPlayer var0, HumanoidArm var1, ItemStack var2);

   private static native boolean b(LocalPlayer var0, HumanoidArm var1);

   private static native hw.a a(hw.a var0);

   private static native hw.a a(hw.a var0, float var1);

   private static native ht.f a(ht.f var0);

   private static native void a(Matrix4f var0, LocalPlayer var1);

   private static native void b(Matrix4f var0, LocalPlayer var1);

   private static native void a(Matrix4f var0, float var1);

   static native Matrix4f a(ModelPart var0);

   private static native Matrix4f f(ModelPart var0);

   private static native Vector3f g(ModelPart var0);

   private static native Vector3f h(ModelPart var0);

   private static native void a(PoseStack var0, ModelPart var1, Vector3f var2);

   private static native void a(PoseStack var0, Vector3f var1);

   private static native void a(PoseStack var0, Vector3f var1, ht.f var2, boolean var3);

   private static native void a(PoseStack var0, ht.f var1, boolean var2);

   private static native Vector3f b(ModelPart var0, ModelPart var1);

   private static native void a(PoseStack var0, ModelPart var1, ModelPart var2);

   private static native Vector3f a(Matrix4f var0);

   private static native float a(AbstractClientPlayer var0, float var1);

   private static native float a(float var0, float var1, float var2);

   private static native void a(
      ModelPart var0, boolean var1, boolean var2, PoseStack var3, SubmitNodeCollector var4, int var5, AbstractClientPlayer var6, float var7
   );

   private static native void a(ModelPart var0, boolean var1, boolean var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   private static native void b(ModelPart var0, boolean var1, boolean var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   private static native void a(ModelPart var0, PoseStack var1, SubmitNodeCollector var2, int var3, AbstractClientPlayer var4, HumanoidArm var5, float var6);

   private static native boolean a(Identifier var0);

   private static native Identifier a(AbstractClientPlayer var0);

   private static native Integer b(Identifier var0);

   private static native void a(ModelPart var0, PoseStack var1, SubmitNodeCollector var2, int var3, Identifier var4, boolean var5, boolean var6);

   private static native void a(
      ModelPart var0,
      PoseStack var1,
      SubmitNodeCollector var2,
      int var3,
      Identifier var4,
      he.d var5,
      boolean var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      float var12
   );

   private static native void a(
      ModelPart var0,
      PoseStack var1,
      SubmitNodeCollector var2,
      int var3,
      Identifier var4,
      he.d var5,
      boolean var6,
      boolean var7,
      float var8,
      float var9,
      float var10,
      boolean var11,
      float var12,
      float var13
   );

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
      int var12
   );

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
      int var12,
      float var13
   );

   private static native void a(
      Pose var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10
   );

   private static native void a(
      Pose var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10, float var11
   );

   private static native he.d a(Identifier var0, boolean var1);

   private static native he.d b(Identifier var0, boolean var1);

   private static native he.d a(Identifier var0, boolean var1, String var2, int var3, int var4, int var5, int var6, int var7, int var8);

   private static native void a(PoseStack var0, AbstractClientPlayer var1, float var2);

   private static native void a(
      PlayerModel var0,
      AbstractClientPlayer var1,
      HumanoidArm var2,
      PoseStack var3,
      SubmitNodeCollector var4,
      int var5,
      Identifier var6,
      boolean var7,
      float var8
   );

   private static native void i(ModelPart var0);

   private static native void j(ModelPart var0);

   private static native void a(
      FirstPersonHandsAndItemsRenderer var0,
      PlayerModel var1,
      AvatarRenderState var2,
      LocalPlayer var3,
      HumanoidArm var4,
      PoseStack var5,
      SubmitNodeCollector var6,
      int var7,
      Matrix4f var8,
      ModelPart var9,
      ModelPart var10,
      ModelPart var11,
      float var12
   );

   private static native boolean a(ItemStack var0);

   private static native Matrix4f a(LocalPlayer var0, ItemStack var1, ItemDisplayContext var2, Matrix4f var3, boolean var4);

   private static native ItemTransform a(LocalPlayer var0, ItemStack var1, ItemDisplayContext var2);

   private static native ItemTransform a(ItemStackRenderState var0);

   public static native boolean a(ItemDisplayContext var0);

   private static native boolean a(LocalPlayer var0, ItemStack var1);

   private static native boolean c(LocalPlayer var0, HumanoidArm var1);

   public static native void a(boolean var0);

   private static native boolean b(AbstractClientPlayer var0);

   private static native boolean b(ItemStack var0);

   private static native void a(PoseStack var0, SubmitNodeCollector var1);

   private static native Vector3f a(ModelPart var0, ModelPart var1, boolean var2);

   private static native Vector3f a(Vector3f var0);

   private static native Vector3f a(ht.f var0, boolean var1);

   private static native void b(PoseStack var0, ht.f var1, boolean var2);

   private static native InteractionHand d(LocalPlayer var0, HumanoidArm var1);

   private static native ItemStack a(AbstractClientPlayer var0, HumanoidArm var1);

   private static native boolean c(ItemStack var0);

   private static native float a(AbstractClientPlayer var0, HumanoidArm var1, ItemStack var2, float var3);

   private static native void a(PoseStack var0, boolean var1);

   private static native void a(SubmitNodeCollector var0, PoseStack var1);

   private static native void a(
      Matrix4f var0,
      VertexConsumer var1,
      Direction var2,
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

   private static native Identifier c(AbstractClientPlayer var0);

   private static native PlayerModel a(PlayerModelType var0);

   private static native void b(PoseStack var0);

   static {
      NativeMethodLookup.lookup(he.class, 911);
      compiled$clinit$5e8b4f33();
   }

   private static final class a extends Model<Object> {
      a(ModelPart var1) {
         super(var1, RenderTypes::armorCutoutNoCull);
      }

      public native void setupAnim(Object var1);

      static {
         NativeMethodLookup.lookup(he.a.class, 906);
      }
   }

   private static final class b {
      private float a;
      private float b;

      private b() {
         this.compiled$init$68f45331$986();
      }

      static {
         NativeMethodLookup.lookup(he.b.class, 907);
      }
   }

   private static final class c {
      private float a;
      private float b;
      private int c;

      private c() {
         this.compiled$init$68f45332$987();
      }

      static {
         NativeMethodLookup.lookup(he.c.class, 908);
      }
   }

   private record d() {
      private final List<he.d.a> a;

      private d(List<he.d.a> var1) {
         this.compiled$init$68f45333$989(var1);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native List<he.d.a> a();

      static {
         NativeMethodLookup.lookup(he.d.class, 910);
      }

      private record a() {
         private final int a;
         private final int b;
         private final float c;
         private final float d;
         private final float e;
         private final float f;

         private a(int var1, int var2, float var3, float var4, float var5, float var6) {
            this.compiled$init$7d2c5730$988(var1, var2, var3, var4, var5, var6);
         }

         @Override
         public final native String toString();

         @Override
         public final native int hashCode();

         @Override
         public final native boolean equals(Object var1);

         public native int a();

         public native int b();

         public native float c();

         public native float d();

         public native float e();

         public native float f();

         static {
            NativeMethodLookup.lookup(he.d.a.class, 909);
         }
      }
   }
}
