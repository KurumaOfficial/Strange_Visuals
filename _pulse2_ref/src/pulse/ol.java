package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.awt.Color;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4f;

public final class ol {
   private ol() {
   }

   public static native oK a();

   public static native void b();

   public static native void a(RenderType var0);

   public static native RenderType c();

   public static native RenderType d();

   public static native void e();

   public static native void f();

   public static native void a(
      PoseStack var0,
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
      float var11
   );

   public static native void a(PoseStack var0, AABB var1, float var2, float var3, float var4, float var5);

   public static native void a(PoseStack var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

   public static native void b(PoseStack var0, AABB var1, float var2, float var3, float var4, float var5);

   public static native void b(PoseStack var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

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

   public static native void a(
      PoseStack var0,
      float var1,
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
      float var13
   );

   public static native VertexConsumer g();

   public static native VertexConsumer h();

   public static native int a(Color var0, float var1);

   static {
      NativeMethodLookup.lookup(ol.class, 1477);
   }
}
