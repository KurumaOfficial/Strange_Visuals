package me.mioclient;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class MioType1022 implements MioContract1416 {
   private static final Vector3f m$$p2Q3gWftn9i5X0OsVVqEaTDnzP8Rf61MLNyeKIT3hZvlFAPg4gYQs6V7jJcASg1LQxDW4YxV7v8qvkFaXLhMUgO29ZCZuipmr = new Vector3f();
   private static final Vector3f m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA = new Vector3f();
   private static int protectionSeed;

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VertexConsumer var0, Matrix4f var1, Box var2, int var3
   ) {
      if (ColorHelper.getAlpha(var3) != 0) {
         Vec3d var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
            .camera
            .getCameraPos();
         float var5 = (float)(var2.minX - var4.getX());
         float var6 = (float)(var2.minY - var4.getY());
         float var7 = (float)(var2.minZ - var4.getZ());
         float var8 = (float)(var2.maxX - var4.getX());
         float var9 = (float)(var2.maxY - var4.getY());
         float var10 = (float)(var2.maxZ - var4.getZ());
         var0.vertex(var1, var5, var6, var7).color(var3);
         var0.vertex(var1, var8, var6, var7).color(var3);
         var0.vertex(var1, var8, var6, var10).color(var3);
         var0.vertex(var1, var5, var6, var10).color(var3);
         var0.vertex(var1, var5, var9, var7).color(var3);
         var0.vertex(var1, var8, var9, var7).color(var3);
         var0.vertex(var1, var8, var9, var10).color(var3);
         var0.vertex(var1, var5, var9, var10).color(var3);
         var0.vertex(var1, var5, var6, var7).color(var3);
         var0.vertex(var1, var5, var9, var7).color(var3);
         var0.vertex(var1, var8, var9, var7).color(var3);
         var0.vertex(var1, var8, var6, var7).color(var3);
         var0.vertex(var1, var8, var6, var7).color(var3);
         var0.vertex(var1, var8, var9, var7).color(var3);
         var0.vertex(var1, var8, var9, var10).color(var3);
         var0.vertex(var1, var8, var6, var10).color(var3);
         var0.vertex(var1, var5, var6, var10).color(var3);
         var0.vertex(var1, var8, var6, var10).color(var3);
         var0.vertex(var1, var8, var9, var10).color(var3);
         var0.vertex(var1, var5, var9, var10).color(var3);
         var0.vertex(var1, var5, var6, var7).color(var3);
         var0.vertex(var1, var5, var6, var10).color(var3);
         var0.vertex(var1, var5, var9, var10).color(var3);
         var0.vertex(var1, var5, var9, var7).color(var3);
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      VertexConsumer var0, Matrix4f var1, Box var2, int var3
   ) {
      if (ColorHelper.getAlpha(var3) != 0) {
         Vec3d var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
            .camera
            .getCameraPos();
         float var5 = (float)(var2.minX - var4.getX());
         float var6 = (float)(var2.minY - var4.getY());
         float var7 = (float)(var2.minZ - var4.getZ());
         float var8 = (float)(var2.maxX - var4.getX());
         float var9 = (float)(var2.maxY - var4.getY());
         float var10 = (float)(var2.maxZ - var4.getZ());
         boolean var11 = var5 < 0.0F && var8 > 0.0F && var6 < 0.0F && var9 > 0.0F && var7 < 0.0F && var10 > 0.0F;
         if (var11 || var6 > 0.0F) {
            var0.vertex(var1, var5, var6, var7).color(var3);
            var0.vertex(var1, var8, var6, var7).color(var3);
            var0.vertex(var1, var8, var6, var10).color(var3);
            var0.vertex(var1, var5, var6, var10).color(var3);
         }

         if (var11 || var9 < 0.0F) {
            var0.vertex(var1, var5, var9, var7).color(var3);
            var0.vertex(var1, var8, var9, var7).color(var3);
            var0.vertex(var1, var8, var9, var10).color(var3);
            var0.vertex(var1, var5, var9, var10).color(var3);
         }

         if (var11 || var7 > 0.0F) {
            var0.vertex(var1, var5, var6, var7).color(var3);
            var0.vertex(var1, var5, var9, var7).color(var3);
            var0.vertex(var1, var8, var9, var7).color(var3);
            var0.vertex(var1, var8, var6, var7).color(var3);
         }

         if (var11 || var8 < 0.0F) {
            var0.vertex(var1, var8, var6, var7).color(var3);
            var0.vertex(var1, var8, var9, var7).color(var3);
            var0.vertex(var1, var8, var9, var10).color(var3);
            var0.vertex(var1, var8, var6, var10).color(var3);
         }

         if (var11 || var10 < 0.0F) {
            var0.vertex(var1, var5, var6, var10).color(var3);
            var0.vertex(var1, var8, var6, var10).color(var3);
            var0.vertex(var1, var8, var9, var10).color(var3);
            var0.vertex(var1, var5, var9, var10).color(var3);
         }

         if (var11 || var5 > 0.0F) {
            var0.vertex(var1, var5, var6, var7).color(var3);
            var0.vertex(var1, var5, var6, var10).color(var3);
            var0.vertex(var1, var5, var9, var10).color(var3);
            var0.vertex(var1, var5, var9, var7).color(var3);
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VertexConsumer var0, Entry var1, Box var2, float var3, int var4
   ) {
      Vec3d var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
         .camera
         .getCameraPos();
      float var6 = (float)(var2.minX - var5.getX());
      float var7 = (float)(var2.minY - var5.getY());
      float var8 = (float)(var2.minZ - var5.getZ());
      float var9 = (float)(var2.maxX - var5.getX());
      float var10 = (float)(var2.maxY - var5.getY());
      float var11 = (float)(var2.maxZ - var5.getZ());
      if (Math.abs(var10 - var7) < 0.001) {
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var9, var7, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var6, var7, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var11, var9, var7, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var9, var7, var11, var9, var7, var8, var3, var4
         );
      } else {
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var9, var7, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var6, var7, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var11, var9, var7, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var9, var7, var11, var9, var7, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var6, var10, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var9, var7, var8, var9, var10, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var11, var6, var10, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var9, var7, var11, var9, var10, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var10, var8, var9, var10, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var10, var8, var6, var10, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var10, var11, var9, var10, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var9, var10, var11, var9, var10, var8, var3, var4
         );
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      VertexConsumer var0, Entry var1, Box var2, float var3, int var4
   ) {
      Vec3d var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getEntityRenderDispatcher()
         .camera
         .getCameraPos();
      float var6 = (float)(var2.minX - var5.getX());
      float var7 = (float)(var2.minY - var5.getY());
      float var8 = (float)(var2.minZ - var5.getZ());
      float var9 = (float)(var2.maxX - var5.getX());
      float var10 = (float)(var2.maxY - var5.getY());
      float var11 = (float)(var2.maxZ - var5.getZ());
      if (Math.abs(var10 - var7) < 0.001) {
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var9, var7, var8, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var8, var6, var7, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var6, var7, var11, var9, var7, var11, var3, var4
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var0, var1, var9, var7, var11, var9, var7, var8, var3, var4
         );
      } else {
         boolean var12 = var6 < 0.0F && var9 > 0.0F && var7 < 0.0F && var10 > 0.0F && var8 < 0.0F && var11 > 0.0F;
         boolean var13 = var12 || var7 > 0.0F;
         boolean var14 = var12 || var10 < 0.0F;
         boolean var15 = var12 || var8 > 0.0F;
         boolean var16 = var12 || var11 < 0.0F;
         boolean var17 = var12 || var6 > 0.0F;
         boolean var18 = var12 || var9 < 0.0F;
         if (var13 || var15) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var7, var8, var9, var7, var8, var3, var4
            );
         }

         if (var13 || var17) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var7, var8, var6, var7, var11, var3, var4
            );
         }

         if (var13 || var16) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var7, var11, var9, var7, var11, var3, var4
            );
         }

         if (var13 || var18) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var9, var7, var11, var9, var7, var8, var3, var4
            );
         }

         if (var17 || var15) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var7, var8, var6, var10, var8, var3, var4
            );
         }

         if (var18 || var15) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var9, var7, var8, var9, var10, var8, var3, var4
            );
         }

         if (var17 || var16) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var7, var11, var6, var10, var11, var3, var4
            );
         }

         if (var18 || var16) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var9, var7, var11, var9, var10, var11, var3, var4
            );
         }

         if (var14 || var15) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var10, var8, var9, var10, var8, var3, var4
            );
         }

         if (var14 || var17) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var10, var8, var6, var10, var11, var3, var4
            );
         }

         if (var14 || var16) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var6, var10, var11, var9, var10, var11, var3, var4
            );
         }

         if (var14 || var18) {
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var0, var1, var9, var10, var11, var9, var10, var8, var3, var4
            );
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VertexConsumer var0, Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var9
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VertexConsumer var0, Entry var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10
   ) {
      float var11 = var5 - var2;
      float var12 = var6 - var3;
      float var13 = var7 - var4;
      float var14 = MathHelper.sqrt(var11 * var11 + var12 * var12 + var13 * var13);
      if (!(var14 < 1.0E-6F)) {
         float var15 = var11 / var14;
         float var16 = var12 / var14;
         float var17 = var13 / var14;
         var0.vertex(var1, var2, var3, var4).color(var9).normal(var1, var15, var16, var17).lineWidth(var8);
         var0.vertex(var1, var5, var6, var7).color(var10).normal(var1, var15, var16, var17).lineWidth(var8);
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, int var6
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var0, var1, var2, var3, var4, var5, var6, var6, var6, var6
      );
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9
   ) {
      var0.vertex(var1, var2, var5, 0.0F).color(var9);
      var0.vertex(var1, var4, var5, 0.0F).color(var8);
      var0.vertex(var1, var4, var3, 0.0F).color(var7);
      var0.vertex(var1, var2, var3, 0.0F).color(var6);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      float var0, int var1, MioType1022.MioContract1024 var2
   ) {
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Axis.Y, var0, var1, var2);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Axis var0, float var1, int var2, MioType1022.MioContract1024 var3
   ) {
      if (var2 < 2) {
         throw new IllegalArgumentException("You need at least 2 segments to iterate circle");
      }

      double var4 = var1;
      double var6 = 0.0;

      for (int var8 = 1; var8 <= var2; var8++) {
         double var9 = 2.0 * MioType0353.m$$g1oQ6qW4rOlsdwRBWQZv40tLElD3TLhwJArP9XtfzcwMgeQNEPLuBJwJR5RMURbqsAJ9EOm19L2Nz06hx710EXBoA3Jco4J1q * var8 / var2;
         double var11 = var1 * Math.cos(var9);
         double var13 = var1 * Math.sin(var9);
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$p2Q3gWftn9i5X0OsVVqEaTDnzP8Rf61MLNyeKIT3hZvlFAPg4gYQs6V7jJcASg1LQxDW4YxV7v8qvkFaXLhMUgO29ZCZuipmr, var0, var4, var6
         );
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA, var0, var11, var13
         );
         var3.accept(
            m$$p2Q3gWftn9i5X0OsVVqEaTDnzP8Rf61MLNyeKIT3hZvlFAPg4gYQs6V7jJcASg1LQxDW4YxV7v8qvkFaXLhMUgO29ZCZuipmr,
            m$$RyAE38BOrINSpo9iQupvmTAu1xJetZHiEbrlztw9cnztLUV7RgjmTgHpsUTH1fVQ7qsacqaGK9lljFNsPH7a0YN2m4AhdeBEA
         );
         var4 = var11;
         var6 = var13;
      }
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vector3f var0, Axis var1, double var2, double var4
   ) {
      switch (MioTypeEnumSwitches8.m$$aXBfwLUjWAUB5wI5tXCXZTjcFWTz77TfNUn5aNgWSlg7mbeEu4b55KYYmntrpHUJHkwJi5TidrLNa3XXOBMLvtZjk1DAzCWDR[var1.ordinal()]) {
         case 1:
            var0.set(0.0, var2, var4);
            break;
         case 2:
            var0.set(var2, 0.0, var4);
            break;
         case 3:
            var0.set(var2, var4, 0.0);
      }
   }

   public interface MioContract1024 {
      void accept(Vector3f var1, Vector3f var2);
   }
}
