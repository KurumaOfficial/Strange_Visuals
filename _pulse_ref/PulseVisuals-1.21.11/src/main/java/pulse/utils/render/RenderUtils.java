package pulse.utils.render;

import java.util.HashSet;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import pulse.core.api.IMinecraft;
import pulse.utils.render.world.BillboardLayers;
import pulse.utils.render.world.BlockOverlayLayers;

@Environment(EnvType.CLIENT)
public final class RenderUtils implements IMinecraft {
   private static final Identifier a = Identifier.of("pulse", "textures/bloom.png");

   public static void a(MatrixStack var0, Vec3d var1, float var2, int var3, Identifier var4, float var5, boolean var6) {
      int var7 = var3 >> 16 & 0xFF;
      int var8 = var3 >> 8 & 0xFF;
      int var9 = var3 & 0xFF;
      int var10 = var3 >> 24 & 0xFF;
      if (var10 != 0) {
         Vec3d var11 = d.gameRenderer.getCamera().getCameraPos();
         var0.push();
         var0.translate(var1.x - var11.x, var1.y - var11.y, var1.z - var11.z);
         var0.multiply(d.gameRenderer.getCamera().getRotation());
         var0.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var5));
         var0.scale(var2, var2, var2);
         Matrix4f var12 = var0.peek().getPositionMatrix();
         RenderLayer var13 = BillboardLayers.a(var4, false, var6);
         Immediate var14 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
         VertexConsumer var15 = var14.getBuffer(var13);
         var15.vertex(var12, -0.5F, -0.5F, 0.0F).texture(0.0F, 0.0F).color(var7, var8, var9, var10);
         var15.vertex(var12, 0.5F, -0.5F, 0.0F).texture(1.0F, 0.0F).color(var7, var8, var9, var10);
         var15.vertex(var12, 0.5F, 0.5F, 0.0F).texture(1.0F, 1.0F).color(var7, var8, var9, var10);
         var15.vertex(var12, -0.5F, 0.5F, 0.0F).texture(0.0F, 1.0F).color(var7, var8, var9, var10);
         var14.draw(var13);
         var0.pop();
      }
   }

   public static void a(MatrixStack var0, Vec3d var1, float var2, int var3) {
      int var4 = var3 >> 16 & 0xFF;
      int var5 = var3 >> 8 & 0xFF;
      int var6 = var3 & 0xFF;
      int var7 = var3 >> 24 & 0xFF;
      if (var7 != 0) {
         float var8 = (var4 + var5 + var6) / 765.0F;
         Vec3d var9 = d.gameRenderer.getCamera().getCameraPos();
         Immediate var10 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
         var0.push();
         var0.translate(var1.x - var9.x, var1.y - var9.y, var1.z - var9.z);
         var0.multiply(d.gameRenderer.getCamera().getRotation());
         if (var8 < 0.2F) {
            RenderLayer var11 = BillboardLayers.a(a, false, false);
            VertexConsumer var12 = var10.getBuffer(var11);
            var0.scale(var2 * 1.2F, var2 * 1.2F, var2 * 1.2F);
            int var13 = Math.round(var7 * 0.3F);
            Matrix4f var14 = var0.peek().getPositionMatrix();
            var12.vertex(var14, -0.5F, -0.5F, 0.0F).texture(0.0F, 0.0F).color(255, 255, 255, var13);
            var12.vertex(var14, 0.5F, -0.5F, 0.0F).texture(1.0F, 0.0F).color(255, 255, 255, var13);
            var12.vertex(var14, 0.5F, 0.5F, 0.0F).texture(1.0F, 1.0F).color(255, 255, 255, var13);
            var12.vertex(var14, -0.5F, 0.5F, 0.0F).texture(0.0F, 1.0F).color(255, 255, 255, var13);
            var0.scale(0.8333333F, 0.8333333F, 0.8333333F);
            Matrix4f var15 = var0.peek().getPositionMatrix();
            var12.vertex(var15, -0.5F, -0.5F, 0.0F).texture(0.0F, 0.0F).color(var4, var5, var6, var7);
            var12.vertex(var15, 0.5F, -0.5F, 0.0F).texture(1.0F, 0.0F).color(var4, var5, var6, var7);
            var12.vertex(var15, 0.5F, 0.5F, 0.0F).texture(1.0F, 1.0F).color(var4, var5, var6, var7);
            var12.vertex(var15, -0.5F, 0.5F, 0.0F).texture(0.0F, 1.0F).color(var4, var5, var6, var7);
            var10.draw(var11);
         } else {
            RenderLayer var16 = BillboardLayers.a(a, true, false);
            VertexConsumer var17 = var10.getBuffer(var16);
            var0.scale(var2, var2, var2);
            Matrix4f var18 = var0.peek().getPositionMatrix();
            var17.vertex(var18, -0.5F, -0.5F, 0.0F).texture(0.0F, 0.0F).color(var4, var5, var6, var7);
            var17.vertex(var18, 0.5F, -0.5F, 0.0F).texture(1.0F, 0.0F).color(var4, var5, var6, var7);
            var17.vertex(var18, 0.5F, 0.5F, 0.0F).texture(1.0F, 1.0F).color(var4, var5, var6, var7);
            var17.vertex(var18, -0.5F, 0.5F, 0.0F).texture(0.0F, 1.0F).color(var4, var5, var6, var7);
            var10.draw(var16);
         }

         var0.pop();
      }
   }

   public static void a(MatrixStack var0, Box var1, int var2) {
      Camera var3 = MinecraftClient.getInstance().gameRenderer.getCamera();
      if (var3 != null) {
         Vec3d var4 = var3.getCameraPos();
         Immediate var5 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
         Matrix4f var6 = var0.peek().getPositionMatrix();
         Entry var7 = var0.peek();
         float var8 = (float)(var1.minX - var4.x);
         float var9 = (float)(var1.minY - var4.y);
         float var10 = (float)(var1.minZ - var4.z);
         float var11 = (float)(var1.maxX - var4.x);
         float var12 = (float)(var1.maxY - var4.y);
         float var13 = (float)(var1.maxZ - var4.z);
         int var14 = var2 >> 24 & 0xFF;
         if (var14 == 0) {
            var14 = 255;
         }

         float var15 = (var2 >> 16 & 0xFF) / 255.0F;
         float var16 = (var2 >> 8 & 0xFF) / 255.0F;
         float var17 = (var2 & 0xFF) / 255.0F;
         float var18 = var14 / 255.0F;
         float var19 = var18 * 0.11F;
         VertexConsumer var20 = var5.getBuffer(BlockOverlayLayers.f);
         a(var20, var6, var8, var9, var10, var11, var12, var13, var15, var16, var17, var19);
         var5.draw(BlockOverlayLayers.f);
         VertexConsumer var21 = var5.getBuffer(BlockOverlayLayers.h);
         a(var21, var7, var8, var9, var10, var11, var12, var13, var15, var16, var17, var18);
         var5.draw(BlockOverlayLayers.h);
      }
   }

   public static void a(MatrixStack var0, Vec3d var1, float var2, int var3, int var4, float var5) {
      Camera var6 = MinecraftClient.getInstance().gameRenderer.getCamera();
      if (var6 != null) {
         Vec3d var7 = var6.getCameraPos();
         Immediate var8 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
         VertexConsumer var9 = var8.getBuffer(BlockOverlayLayers.h);
         Entry var10 = var0.peek();
         int var11 = var4 >> 24 & 0xFF;
         if (var11 == 0) {
            var11 = 255;
         }

         int var12 = var4 >> 16 & 0xFF;
         int var13 = var4 >> 8 & 0xFF;
         int var14 = var4 & 0xFF;
         float var15 = var12 / 255.0F;
         float var16 = var13 / 255.0F;
         float var17 = var14 / 255.0F;
         float var18 = var11 / 255.0F;
         float var19 = (float)(var1.y - var7.y + var5);
         float var20 = (float)(var1.x - var7.x);
         float var21 = (float)(var1.z - var7.z);

         for (int var22 = 0; var22 < var3; var22++) {
            double var23 = (double)var22 / var3 * 3.141593670598855 * 2.0;
            double var25 = (double)(var22 + 1) / var3 * 3.141593670598855 * 2.0;
            float var27 = var20 + var2 * (float)Math.cos(var23);
            float var28 = var21 + var2 * (float)Math.sin(var23);
            float var29 = var20 + var2 * (float)Math.cos(var25);
            float var30 = var21 + var2 * (float)Math.sin(var25);
            float var31 = var29 - var27;
            float var32 = var30 - var28;
            float var33 = (float)Math.sqrt(var31 * var31 + var32 * var32);
            float var34 = var33 > 1.0E-6F ? var31 / var33 : 1.0F;
            float var35 = var33 > 1.0E-6F ? var32 / var33 : 0.0F;
            var9.vertex(var10, var27, var19, var28).color(var15, var16, var17, var18).normal(var10, var34, 0.0F, var35).lineWidth(2.0F);
            var9.vertex(var10, var29, var19, var30).color(var15, var16, var17, var18).normal(var10, var34, 0.0F, var35).lineWidth(2.0F);
         }

         var8.draw(BlockOverlayLayers.h);
      }
   }

   public static void a(MatrixStack var0, Iterable<BlockPos> var1, int var2) {
      Camera var3 = MinecraftClient.getInstance().gameRenderer.getCamera();
      if (var3 != null) {
         HashSet<BlockPos> var4 = new HashSet<>();
         int var5 = Integer.MAX_VALUE;
         int var6 = Integer.MAX_VALUE;
         int var7 = Integer.MAX_VALUE;
         int var8 = Integer.MIN_VALUE;
         int var9 = Integer.MIN_VALUE;
         int var10 = Integer.MIN_VALUE;

         for (BlockPos var12 : var1) {
            var4.add(var12);
            if (var12.getX() < var5) {
               var5 = var12.getX();
            }

            if (var12.getY() < var6) {
               var6 = var12.getY();
            }

            if (var12.getZ() < var7) {
               var7 = var12.getZ();
            }

            if (var12.getX() > var8) {
               var8 = var12.getX();
            }

            if (var12.getY() > var9) {
               var9 = var12.getY();
            }

            if (var12.getZ() > var10) {
               var10 = var12.getZ();
            }
         }

         if (!var4.isEmpty()) {
            Vec3d var40 = var3.getCameraPos();
            float var41 = (float)var40.x;
            float var13 = (float)var40.y;
            float var14 = (float)var40.z;
            int var15 = var2 >> 24 & 0xFF;
            if (var15 == 0) {
               var15 = 255;
            }

            float var16 = (var2 >> 16 & 0xFF) / 255.0F;
            float var17 = (var2 >> 8 & 0xFF) / 255.0F;
            float var18 = (var2 & 0xFF) / 255.0F;
            float var19 = var15 / 255.0F;
            float var20 = var19 * 0.2F;
            Immediate var21 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
            VertexConsumer var22 = var21.getBuffer(BlockOverlayLayers.f);
            Matrix4f var23 = var0.peek().getPositionMatrix();
            Entry var24 = var0.peek();

            for (BlockPos var26 : var4) {
               float var27 = var26.getX() == var5 ? 0.01F : 0.0F;
               float var28 = var26.getY() == var6 ? 0.01F : 0.0F;
               float var29 = var26.getZ() == var7 ? 0.01F : 0.0F;
               float var30 = var26.getX() == var8 ? 0.01F : 0.0F;
               float var31 = var26.getY() == var9 ? 0.01F : 0.0F;
               float var32 = var26.getZ() == var10 ? 0.01F : 0.0F;
               float var33 = var26.getX() - var41 + var27;
               float var34 = var26.getY() - var13 + var28;
               float var35 = var26.getZ() - var14 + var29;
               float var36 = var33 + 1.0F - var27 - var30;
               float var37 = var34 + 1.0F - var28 - var31;
               float var38 = var35 + 1.0F - var29 - var32;
               if (!var4.contains(var26.down())) {
                  a(var22, var23, var33, var34, var35, var36, var34, var35, var36, var34, var38, var33, var34, var38, var16, var17, var18, var20);
               }

               if (!var4.contains(var26.up())) {
                  a(var22, var23, var33, var37, var35, var33, var37, var38, var36, var37, var38, var36, var37, var35, var16, var17, var18, var20);
               }

               if (!var4.contains(var26.north())) {
                  a(var22, var23, var33, var34, var35, var33, var37, var35, var36, var37, var35, var36, var34, var35, var16, var17, var18, var20);
               }

               if (!var4.contains(var26.south())) {
                  a(var22, var23, var33, var34, var38, var36, var34, var38, var36, var37, var38, var33, var37, var38, var16, var17, var18, var20);
               }

               if (!var4.contains(var26.west())) {
                  a(var22, var23, var33, var34, var35, var33, var34, var38, var33, var37, var38, var33, var37, var35, var16, var17, var18, var20);
               }

               if (!var4.contains(var26.east())) {
                  a(var22, var23, var36, var34, var35, var36, var37, var35, var36, var37, var38, var36, var34, var38, var16, var17, var18, var20);
               }
            }

            var21.draw(BlockOverlayLayers.f);
            VertexConsumer var42 = var21.getBuffer(BlockOverlayLayers.h);

            for (BlockPos var44 : var4) {
               float var45 = var44.getX() == var5 ? 0.01F : 0.0F;
               float var46 = var44.getY() == var6 ? 0.01F : 0.0F;
               float var47 = var44.getZ() == var7 ? 0.01F : 0.0F;
               float var48 = var44.getX() == var8 ? 0.01F : 0.0F;
               float var49 = var44.getY() == var9 ? 0.01F : 0.0F;
               float var50 = var44.getZ() == var10 ? 0.01F : 0.0F;
               float var51 = var44.getX() - var41 + var45;
               float var52 = var44.getY() - var13 + var46;
               float var53 = var44.getZ() - var14 + var47;
               float var54 = var51 + 1.0F - var45 - var48;
               float var55 = var52 + 1.0F - var46 - var49;
               float var39 = var53 + 1.0F - var47 - var50;
               if (!var4.contains(var44.down())) {
                  if (!var4.contains(var44.west())) {
                     b(var42, var24, var51, var52, var53, var51, var52, var39, var16, var17, var18, var19);
                  }

                  if (!var4.contains(var44.east())) {
                     b(var42, var24, var54, var52, var53, var54, var52, var39, var16, var17, var18, var19);
                  }

                  if (!var4.contains(var44.north())) {
                     b(var42, var24, var51, var52, var53, var54, var52, var53, var16, var17, var18, var19);
                  }

                  if (!var4.contains(var44.south())) {
                     b(var42, var24, var51, var52, var39, var54, var52, var39, var16, var17, var18, var19);
                  }
               }

               if (!var4.contains(var44.up())) {
                  if (!var4.contains(var44.west())) {
                     b(var42, var24, var51, var55, var53, var51, var55, var39, var16, var17, var18, var19);
                  }

                  if (!var4.contains(var44.east())) {
                     b(var42, var24, var54, var55, var53, var54, var55, var39, var16, var17, var18, var19);
                  }

                  if (!var4.contains(var44.north())) {
                     b(var42, var24, var51, var55, var53, var54, var55, var53, var16, var17, var18, var19);
                  }

                  if (!var4.contains(var44.south())) {
                     b(var42, var24, var51, var55, var39, var54, var55, var39, var16, var17, var18, var19);
                  }
               }

               if (!var4.contains(var44.west()) && !var4.contains(var44.north())) {
                  b(var42, var24, var51, var52, var53, var51, var55, var53, var16, var17, var18, var19);
               }

               if (!var4.contains(var44.east()) && !var4.contains(var44.north())) {
                  b(var42, var24, var54, var52, var53, var54, var55, var53, var16, var17, var18, var19);
               }

               if (!var4.contains(var44.east()) && !var4.contains(var44.south())) {
                  b(var42, var24, var54, var52, var39, var54, var55, var39, var16, var17, var18, var19);
               }

               if (!var4.contains(var44.west()) && !var4.contains(var44.south())) {
                  b(var42, var24, var51, var52, var39, var51, var55, var39, var16, var17, var18, var19);
               }
            }

            var21.draw(BlockOverlayLayers.h);
         }
      }
   }

   public static void b(MatrixStack var0, Box var1, int var2) {
      Camera var3 = MinecraftClient.getInstance().gameRenderer.getCamera();
      if (var3 != null) {
         Vec3d var4 = var3.getCameraPos();
         Immediate var5 = MinecraftClient.getInstance().getBufferBuilders().getEntityVertexConsumers();
         Entry var6 = var0.peek();
         float var7 = (float)(var1.minX - var4.x);
         float var8 = (float)(var1.minY - var4.y);
         float var9 = (float)(var1.minZ - var4.z);
         float var10 = (float)(var1.maxX - var4.x);
         float var11 = (float)(var1.maxY - var4.y);
         float var12 = (float)(var1.maxZ - var4.z);
         int var13 = var2 >> 24 & 0xFF;
         if (var13 == 0) {
            var13 = 255;
         }

         float var14 = (var2 >> 16 & 0xFF) / 255.0F;
         float var15 = (var2 >> 8 & 0xFF) / 255.0F;
         float var16 = (var2 & 0xFF) / 255.0F;
         float var17 = var13 / 255.0F;
         VertexConsumer var18 = var5.getBuffer(BlockOverlayLayers.h);
         a(var18, var6, var7, var8, var9, var10, var11, var12, var14, var15, var16, var17);
         var5.draw(BlockOverlayLayers.h);
      }
   }

   public static void a(MatrixStack var0, Vec3d var1, float var2, int var3, int var4) {
   }

   public static void a(MatrixStack var0, Vec3d var1, float var2, float var3, int var4, int var5) {
   }

   public static void b(MatrixStack var0, Iterable<BlockPos> var1, int var2) {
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
      float var11
   ) {
      a(var0, var1, var2, var3, var4, var5, var3, var4, var5, var3, var7, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var4, var5, var3, var7, var2, var3, var7, var8, var9, var10, var11);
      a(var0, var1, var2, var6, var4, var2, var6, var7, var5, var6, var7, var8, var9, var10, var11);
      a(var0, var1, var2, var6, var4, var5, var6, var7, var5, var6, var4, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var4, var2, var6, var4, var5, var6, var4, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var4, var5, var6, var4, var5, var3, var4, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var7, var5, var3, var7, var5, var6, var7, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var7, var5, var6, var7, var2, var6, var7, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var4, var2, var3, var7, var2, var6, var7, var8, var9, var10, var11);
      a(var0, var1, var2, var3, var4, var2, var6, var7, var2, var6, var4, var8, var9, var10, var11);
      a(var0, var1, var5, var3, var4, var5, var6, var4, var5, var6, var7, var8, var9, var10, var11);
      a(var0, var1, var5, var3, var4, var5, var6, var7, var5, var3, var7, var8, var9, var10, var11);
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
      a(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var14, var15, var16, var17);
      a(var0, var1, var2, var3, var4, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17);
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
      float var14
   ) {
      var0.vertex(var1, var2, var3, var4).color(var11, var12, var13, var14);
      var0.vertex(var1, var5, var6, var7).color(var11, var12, var13, var14);
      var0.vertex(var1, var8, var9, var10).color(var11, var12, var13, var14);
   }

   private static void a(
      VertexConsumer var0, Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      b(var0, var1, var2, var3, var4, var5, var3, var4, var8, var9, var10, var11);
      b(var0, var1, var5, var3, var4, var5, var3, var7, var8, var9, var10, var11);
      b(var0, var1, var5, var3, var7, var2, var3, var7, var8, var9, var10, var11);
      b(var0, var1, var2, var3, var7, var2, var3, var4, var8, var9, var10, var11);
      b(var0, var1, var2, var6, var4, var5, var6, var4, var8, var9, var10, var11);
      b(var0, var1, var5, var6, var4, var5, var6, var7, var8, var9, var10, var11);
      b(var0, var1, var5, var6, var7, var2, var6, var7, var8, var9, var10, var11);
      b(var0, var1, var2, var6, var7, var2, var6, var4, var8, var9, var10, var11);
      b(var0, var1, var2, var3, var4, var2, var6, var4, var8, var9, var10, var11);
      b(var0, var1, var5, var3, var4, var5, var6, var4, var8, var9, var10, var11);
      b(var0, var1, var5, var3, var7, var5, var6, var7, var8, var9, var10, var11);
      b(var0, var1, var2, var3, var7, var2, var6, var7, var8, var9, var10, var11);
   }

   private static void b(
      VertexConsumer var0, Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var12 = var5 - var2;
      float var13 = var6 - var3;
      float var14 = var7 - var4;
      float var15 = (float)Math.sqrt(var12 * var12 + var13 * var13 + var14 * var14);
      if (!(var15 < 1.0E-6F)) {
         float var16 = var12 / var15;
         float var17 = var13 / var15;
         float var18 = var14 / var15;
         var0.vertex(var1, var2, var3, var4).color(var8, var9, var10, var11).normal(var1, var16, var17, var18).lineWidth(2.0F);
         var0.vertex(var1, var5, var6, var7).color(var8, var9, var10, var11).normal(var1, var16, var17, var18).lineWidth(2.0F);
      }
   }

   @Generated
   private RenderUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
