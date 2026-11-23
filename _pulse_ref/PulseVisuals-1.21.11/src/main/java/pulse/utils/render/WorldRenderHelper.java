package pulse.utils.render;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Box;
import org.joml.Matrix4f;

@Environment(EnvType.CLIENT)
public final class WorldRenderHelper {
   private WorldRenderHelper() {
   }

   public static Immediate a() {
      return MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
   }

   public static void b() {
      a().draw();
   }

   public static void a(RenderLayer var0) {
      a().draw(var0);
   }

   public static RenderLayer c() {
      return RenderLayers.lines();
   }

   public static RenderLayer d() {
      return RenderLayers.debugFilledBox();
   }

   public static void e() {
      a().draw(c());
   }

   public static void f() {
      a().draw(d());
   }

   public static void a(
      MatrixStack var0,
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
   ) {
      float var12 = var5 - var2;
      float var13 = var6 - var3;
      float var14 = var7 - var4;
      float var15 = (float)Math.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
      if (!(var15 < 1.0E-6F)) {
         var12 /= var15;
         var13 /= var15;
         var14 /= var15;
         Entry var16 = var0.peek();
         var1.vertex(var16, var2, var3, var4).color(var8, var9, var10, var11).normal(var16, var12, var13, var14).lineWidth(1.0F);
         var1.vertex(var16, var5, var6, var7).color(var8, var9, var10, var11).normal(var16, var12, var13, var14).lineWidth(1.0F);
      }
   }

   public static void a(MatrixStack var0, Box var1, float var2, float var3, float var4, float var5) {
      VertexConsumer var6 = a().getBuffer(RenderLayers.lines());
      float var7 = (float)var1.minX;
      float var8 = (float)var1.minY;
      float var9 = (float)var1.minZ;
      float var10 = (float)var1.maxX;
      float var11 = (float)var1.maxY;
      float var12 = (float)var1.maxZ;
      a(var0, var6, var7, var8, var9, var10, var8, var9, var2, var3, var4, var5);
      a(var0, var6, var10, var8, var9, var10, var8, var12, var2, var3, var4, var5);
      a(var0, var6, var10, var8, var12, var7, var8, var12, var2, var3, var4, var5);
      a(var0, var6, var7, var8, var12, var7, var8, var9, var2, var3, var4, var5);
      a(var0, var6, var7, var11, var9, var10, var11, var9, var2, var3, var4, var5);
      a(var0, var6, var10, var11, var9, var10, var11, var12, var2, var3, var4, var5);
      a(var0, var6, var10, var11, var12, var7, var11, var12, var2, var3, var4, var5);
      a(var0, var6, var7, var11, var12, var7, var11, var9, var2, var3, var4, var5);
      a(var0, var6, var7, var8, var9, var7, var11, var9, var2, var3, var4, var5);
      a(var0, var6, var10, var8, var9, var10, var11, var9, var2, var3, var4, var5);
      a(var0, var6, var10, var8, var12, var10, var11, var12, var2, var3, var4, var5);
      a(var0, var6, var7, var8, var12, var7, var11, var12, var2, var3, var4, var5);
   }

   public static void a(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      VertexConsumer var10 = a().getBuffer(RenderLayers.lines());
      a(var0, var10, var1, var2, var3, var4, var2, var3, var6, var7, var8, var9);
      a(var0, var10, var4, var2, var3, var4, var2, var5, var6, var7, var8, var9);
      a(var0, var10, var4, var2, var5, var1, var2, var5, var6, var7, var8, var9);
      a(var0, var10, var1, var2, var5, var1, var2, var3, var6, var7, var8, var9);
   }

   public static void b(MatrixStack var0, Box var1, float var2, float var3, float var4, float var5) {
      VertexConsumer var6 = a().getBuffer(RenderLayers.debugFilledBox());
      float var7 = (float)var1.minX;
      float var8 = (float)var1.minY;
      float var9 = (float)var1.minZ;
      float var10 = (float)var1.maxX;
      float var11 = (float)var1.maxY;
      float var12 = (float)var1.maxZ;
      Matrix4f var13 = var0.peek().getPositionMatrix();
      a(var6, var13, var7, var8, var9, var10, var8, var9, var10, var8, var12, var7, var8, var12, var2, var3, var4, var5);
      a(var6, var13, var7, var11, var9, var7, var11, var12, var10, var11, var12, var10, var11, var9, var2, var3, var4, var5);
      a(var6, var13, var7, var8, var9, var7, var11, var9, var10, var11, var9, var10, var8, var9, var2, var3, var4, var5);
      a(var6, var13, var7, var8, var12, var10, var8, var12, var10, var11, var12, var7, var11, var12, var2, var3, var4, var5);
      a(var6, var13, var7, var8, var9, var7, var8, var12, var7, var11, var12, var7, var11, var9, var2, var3, var4, var5);
      a(var6, var13, var10, var8, var9, var10, var11, var9, var10, var11, var12, var10, var8, var12, var2, var3, var4, var5);
   }

   public static void b(MatrixStack var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      VertexConsumer var10 = a().getBuffer(RenderLayers.debugFilledBox());
      Matrix4f var11 = var0.peek().getPositionMatrix();
      var10.vertex(var11, var1, var2, var3).color(var6, var7, var8, var9);
      var10.vertex(var11, var1, var2, var5).color(var6, var7, var8, var9);
      var10.vertex(var11, var4, var2, var5).color(var6, var7, var8, var9);
      var10.vertex(var11, var4, var2, var3).color(var6, var7, var8, var9);
   }

   private static void a(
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
   ) {
      var0.vertex(var1, var2, var3, var4).color(var14, var15, var16, var17);
      var0.vertex(var1, var5, var6, var7).color(var14, var15, var16, var17);
      var0.vertex(var1, var8, var9, var10).color(var14, var15, var16, var17);
      var0.vertex(var1, var2, var3, var4).color(var14, var15, var16, var17);
      var0.vertex(var1, var8, var9, var10).color(var14, var15, var16, var17);
      var0.vertex(var1, var11, var12, var13).color(var14, var15, var16, var17);
   }

   public static void a(
      MatrixStack var0,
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
   ) {
      VertexConsumer var14 = a().getBuffer(RenderLayers.debugFilledBox());
      Matrix4f var15 = var0.peek().getPositionMatrix();
      var14.vertex(var15, var1, var2, var3).color(var10, var11, var12, var13);
      var14.vertex(var15, var4, var5, var6).color(var10, var11, var12, var13);
      var14.vertex(var15, var7, var8, var9).color(var10, var11, var12, var13);
   }

   public static VertexConsumer g() {
      return a().getBuffer(RenderLayers.lines());
   }

   public static VertexConsumer h() {
      return a().getBuffer(RenderLayers.debugFilledBox());
   }

   public static int a(Color var0, float var1) {
      int var2 = (int)Math.max(0.0F, Math.min(255.0F, var0.getAlpha() * var1));
      return var2 << 24 | var0.getRed() << 16 | var0.getGreen() << 8 | var0.getBlue();
   }
}
