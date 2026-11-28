package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import lombok.Generated;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class sb implements jY {
   private static final Identifier a;
   private static int b;
   private static RenderType c;

   public static native void a(PoseStack var0, Vec3 var1, float var2, int var3, Identifier var4, float var5, boolean var6);

   public static native void a(PoseStack var0, Vec3 var1, float var2, int var3);

   public static native void a();

   public static native void b();

   private static native void a(RenderType var0);

   private static native void a(oK var0, RenderType var1, int var2);

   private static native void c();

   public static native void a(PoseStack var0, AABB var1, int var2);

   public static native void a(PoseStack var0, Vec3 var1, float var2, int var3, int var4, float var5);

   public static native void a(PoseStack var0, Iterable<BlockPos> var1, int var2);

   public static native void b(PoseStack var0, AABB var1, int var2);

   private static native void a(
      VertexConsumer var0,
      Matrix4f var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11
   );

   private static native void a(
      VertexConsumer var0,
      Matrix4f var1,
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
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17
   );

   private static native void a(
      VertexConsumer var0,
      Matrix4f var1,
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
      float var12,
      float var13,
      float var14
   );

   private static native void a(
      VertexConsumer var0, Pose var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   );

   private static native void b(
      VertexConsumer var0, Pose var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   );

   @Generated
   private sb() {
      this.compiled$init$5e8b5085$1913();
   }

   static {
      NativeMethodLookup.lookup(sb.class, 1784);
      compiled$clinit$5e8b5085();
   }
}
