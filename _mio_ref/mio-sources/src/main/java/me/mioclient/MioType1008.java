package me.mioclient;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11C;

public final class MioType1008 extends MioType0276 {
   private static int protectionSeed = -1074582945;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] k;
   private static final String[] l;

   public MioType1008(TracersModule var1) {
      super(var1);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(MatrixStack var1, float var2) {
      int var13 = 1694654277;
      float[] var3 = m$$07zcPZK566Dc14EB8rrbIhDYoQQbZA62kniLJwiZbC5dsuhwDuYFT0oXjAgbc3SOMj6mM7qbNAtvSJDG1r3vZxLSM3tyOtkUR(var13);
      MinecraftClient var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Entity var4 = var14.getCameraEntity();
      float var16 = var2;
      ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var5 = ((Entity)var15).getLerpedPos(var16);
      if (var4 != null) {
         MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               DrawMode.TRIANGLES, VertexFormats.POSITION_COLOR
            );
         ClientWorld var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         List var18 = var17.getPlayers();
         Iterator var6 = var18.iterator();

         while (true) {
            Iterator var19 = var6;
            if (!var19.hasNext()) {
               short var100 = 2881;
               GL11C.glEnable(var100);
               short var108 = 5655;
               MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t()
                  .m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                     MioType0368.m$$kWZ3AdPaLkevANz90o7lFvUkzjSeLqFe0F5dxSRNz7X05mFZ0Q2hPSpcjGZ1vIRnpMJKBwudQdtpB70CMnOZH5l9OFW77iu9a()
                  );
               short var101 = 2881;
               GL11C.glDisable(var101);
               return;
            }

            Iterator var20 = var6;
            AbstractClientPlayerEntity var7 = (AbstractClientPlayerEntity)var20.next();
            float var22 = var2;
            Entity var21 = var4;
            Vec3d var10000 = var21.getLerpedPos(var22);
            float var24 = var2;
            AbstractClientPlayerEntity var23 = var7;
            Vec3d var26 = ((Entity)var23).getLerpedPos(var24);
            Vec3d var25 = var10000;
            float var8 = MioType0626.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var25, var26)[0];
            int var29 = -1687699258;
            AbstractClientPlayerEntity var28 = var7;
            MioType1008 var27 = this;
            if (!var27.m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB((PlayerEntity)var28, var29)
               && !var7.equals(var4)) {
               float var31 = var2;
               AbstractClientPlayerEntity var30 = var7;
               Box var9 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var30, var31);
               int var32 = 1065353216;
               float var10 = 1.0F;
               MioType0042 var33 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$g3pLn3TT6I0ZfPKz5zedtRcbRBxC5QfgSCvHXtxMJkJek6nlnZQoz69h2eIa1pYdi0qY7rbDQU902srr49BJFfaHfJZx98hav;
               Boolean var34 = (Boolean)var33.getValue();
               if (var34) {
                  float var36 = var3[0];
                  float var35 = var8;
                  float var11 = MathHelper.angleBetween(var35, var36);
                  Box var38 = var9;
                  Vec3d var37 = var5;
                  var10000 = MioType0725.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var37, var38);
                  Vec3d var40 = var5;
                  Vec3d var39 = var10000;
                  float var12 = (float)var39.distanceTo(var40);
                  GameOptions var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
                  SimpleOption var42 = var41.getFov();
                  Integer var43 = (Integer)var42.getValue();
                  float var10002 = var43.intValue();
                  GameOptions var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
                  SimpleOption var45 = var44.getFov();
                  Integer var46 = (Integer)var45.getValue();
                  float var49 = var46 + 20;
                  float var48 = var10002;
                  float var47 = var11;
                  var10 *= MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var47, var48, var49);
                  int var50 = 1036831949;
                  float var53 = 0.1F;
                  float var52 = 0.0F;
                  float var51 = var12;
                  var10 *= MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var51, var52, var53);
               }

               double var106 = var10;
               long var54 = 4591870180066957722L;
               if (!(var106 < 0.1)) {
                  AbstractClientPlayerEntity var56 = var7;
                  Vec3d var59 = ((Entity)var56).getEntityPos();
                  AbstractClientPlayerEntity var58 = var7;
                  MioType1008 var57 = this;
                  Color var103 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     var57.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((PlayerEntity)var58, var59),
                     var10
                  );
                  int var61 = -1955929507;
                  MioType0042 var60 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$jBJGvfTSiiwy5j5y1DeSqfKCdLGh6fgpjE6PaGaQhV4sJACNDavABJv9sdetg0T0GtF7FiYWRNw8v60wGA7e3XZ5pTjWKArXb;
                  if (!var60.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var61)) {
                     MatrixStack var62 = var1;
                     var62.push();
                     MioType0042 var63 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$jBJGvfTSiiwy5j5y1DeSqfKCdLGh6fgpjE6PaGaQhV4sJACNDavABJv9sdetg0T0GtF7FiYWRNw8v60wGA7e3XZ5pTjWKArXb;
                     Integer var64 = (Integer)var63.getValue();
                     float var107 = var64.intValue();
                     int var65 = 1056964608;
                     float var104 = var107 * 0.5F;
                     float var69 = 0.0F;
                     float var68 = var104;
                     float var67 = var104;
                     MatrixStack var66 = var1;
                     var66.translate(var67, var68, var69);
                     MioType0042 var70 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$NLbfCCawFvwlXFGJnBs2p0sgiYVzlZ1l3iV06NIflCNaEzhfoKDFwPcdk0EotOtfF27BnYytboyvpOEKDr0ozOnEvdqW3u7XQ;
                     Float var71 = (Float)var70.getValue();
                     float var10003 = var71;
                     MinecraftClient var72 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                     Window var73 = var72.getWindow();
                     float var10004 = var73.getScaledHeight();
                     MinecraftClient var74 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                     Window var75 = var74.getWindow();
                     float var10005 = var75.getScaledWidth();
                     int var76 = 1048576000;
                     Color var84 = MioType1030.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                        var103, 0.25F
                     );
                     float[] var83 = var3;
                     float var82 = var10005;
                     float var81 = var10004;
                     float var80 = var10003;
                     float var79 = var8;
                     MatrixStack var78 = var1;
                     MioType1008 var77 = this;
                     var77.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var78, var79, var80, var81, var82, var83, var84
                     );
                     MatrixStack var85 = var1;
                     var85.pop();
                  }

                  MioType0042 var86 = this.m$$S3bpbtWYRScSZpCTuEvZRmJDvOB6YcIXXmDAYto8pJMWaILgbD6Cp7HkseiaanZyVjmuISZy4U3KozyW1nKCurkZElxet29XH.m$$NLbfCCawFvwlXFGJnBs2p0sgiYVzlZ1l3iV06NIflCNaEzhfoKDFwPcdk0EotOtfF27BnYytboyvpOEKDr0ozOnEvdqW3u7XQ;
                  Float var87 = (Float)var86.getValue();
                  float var109 = var87;
                  MinecraftClient var88 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  Window var89 = var88.getWindow();
                  float var110 = var89.getScaledHeight();
                  MinecraftClient var90 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
                  Window var91 = var90.getWindow();
                  float var111 = var91.getScaledWidth();
                  Color var99 = var103;
                  float[] var98 = var3;
                  float var97 = var111;
                  float var96 = var110;
                  float var95 = var109;
                  float var94 = var8;
                  MatrixStack var93 = var1;
                  MioType1008 var92 = this;
                  var92.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var93, var94, var95, var96, var97, var98, var99
                  );
               }
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, float var2, float var3, float var4, float var5, float[] var6, Color var7
   ) {
      float var14 = var2 - var6[0];
      float var8 = MathHelper.wrapDegrees(var14);
      double var15 = var8;
      double var9 = Math.toRadians(var15);
      float var10000 = var6[1];
      float var10001 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var19 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var18 = var10001;
      float var17 = var10000;
      float var20 = MathHelper.clamp(var17, var18, var19);
      float var11 = Math.abs(var20) / MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      double var48 = var5 * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var21 = var9;
      float var12 = (float)(var48 + Math.sin(var21) * var3);
      double var49 = var4 * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var23 = var9;
      double var50 = Math.cos(var23);
      int var25 = 1053609165;
      float var27 = 0.4F;
      float var26 = var11;
      float var13 = (float)(var49 - var50 * (var3 * Math.max(var26, var27)));
      MatrixStack var28 = var1;
      var28.push();
      float var32 = 0.0F;
      float var31 = var13;
      float var30 = var12;
      MatrixStack var29 = var1;
      var29.translate(var30, var31, var32);
      float var34 = var8 - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      RotationAxis var33 = RotationAxis.POSITIVE_Z;
      Quaternionf var36 = var33.rotationDegrees(var34);
      MatrixStack var35 = var1;
      var35.multiply(var36);
      int var37 = -1065353216;
      int var38 = -1065353216;
      int var39 = 1090519040;
      Color var40 = var7;
      int var46 = var40.hashCode();
      float var45 = 8.0F;
      float var44 = -4.0F;
      float var43 = -4.0F;
      MatrixStack var42 = var1;
      MioType1008 var41 = this;
      var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43, var44, var45, var46);
      MatrixStack var47 = var1;
      var47.pop();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, float var2, float var3, float var4, int var5
   ) {
      MatrixStack var19 = var1;
      Entry var20 = var19.peek();
      Matrix4f var6 = var20.getPositionMatrix();
      int var21 = 1036831949;
      float var7 = var2 + 0.1F * var4;
      int var22 = 1036831949;
      float var8 = var3 + 0.1F * var4;
      int var23 = 1036831949;
      float var9 = var2 + 0.1F * var4;
      int var24 = 1050253722;
      float var10 = var3 + 0.3F * var4;
      int var25 = 1036831949;
      float var11 = var2 + 0.1F * var4;
      int var26 = 1060320051;
      float var12 = var3 + 0.7F * var4;
      int var27 = 1036831949;
      float var13 = var2 + 0.1F * var4;
      int var28 = 1063675494;
      float var14 = var3 + 0.9F * var4;
      int var29 = 1053609165;
      float var15 = var2 + 0.4F * var4;
      int var30 = 1056964608;
      float var16 = var3 + 0.5F * var4;
      int var31 = 1048576000;
      float var17 = var2 + 0.25F * var4;
      int var32 = 1056964608;
      float var18 = var3 + 0.5F * var4;
      int var36 = var5;
      float var35 = var8;
      float var34 = var7;
      Matrix4f var33 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34, var35, var36);
      int var40 = var5;
      float var39 = var10;
      float var38 = var9;
      Matrix4f var37 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var38, var39, var40);
      int var44 = var5;
      float var43 = var18;
      float var42 = var17;
      Matrix4f var41 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42, var43, var44);
      int var48 = var5;
      float var47 = var18;
      float var46 = var17;
      Matrix4f var45 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46, var47, var48);
      int var52 = var5;
      float var51 = var16;
      float var50 = var15;
      Matrix4f var49 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var49, var50, var51, var52);
      int var56 = var5;
      float var55 = var8;
      float var54 = var7;
      Matrix4f var53 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54, var55, var56);
      int var60 = var5;
      float var59 = var12;
      float var58 = var11;
      Matrix4f var57 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var57, var58, var59, var60);
      int var64 = var5;
      float var63 = var14;
      float var62 = var13;
      Matrix4f var61 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var61, var62, var63, var64);
      int var68 = var5;
      float var67 = var16;
      float var66 = var15;
      Matrix4f var65 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var65, var66, var67, var68);
      int var72 = var5;
      float var71 = var16;
      float var70 = var15;
      Matrix4f var69 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var69, var70, var71, var72);
      int var76 = var5;
      float var75 = var18;
      float var74 = var17;
      Matrix4f var73 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var73, var74, var75, var76);
      int var80 = var5;
      float var79 = var12;
      float var78 = var11;
      Matrix4f var77 = var6;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var77, var78, var79, var80);
   }

   private static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Matrix4f var0, float var1, float var2, int var3
   ) {
      MioType0138 var10000 = MioType1201.m$$G1CwcLNx8YqSziincbC0Y3RO7pCMVWWWpmCk3g8YvwesJ6U87X9ehJuqPkVTd4IlyyHmemr04oyYdy0PHiMK4a8AD0asKK06t();
      float var8 = 0.0F;
      float var7 = var2;
      float var6 = var1;
      Matrix4f var5 = var0;
      MioType0138 var4 = var10000;
      net.minecraft.client.render.VertexConsumer var10000Result9 = var4.vertex(var5, var6, var7, var8);
      int var10 = var3;
      VertexConsumer var9 = var10000Result9;
      var9.color(var10);
   }

   private static float[] m$$07zcPZK566Dc14EB8rrbIhDYoQQbZA62kniLJwiZbC5dsuhwDuYFT0oXjAgbc3SOMj6mM7qbNAtvSJDG1r3vZxLSM3tyOtkUR(int var0) {
      MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Entity var1 = var2.getCameraEntity();
      if (!var1.equals(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player)) {
         float[] var13 = new float[(593839411 ^ var0 >>> 4) - 3364480 ^ protectionSeed & var0];
         float var4 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         Entity var3 = var1;
         var13[0] = var3.getLerpedYaw(var4);
         float var6 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         Entity var5 = var1;
         var13[1] = var5.getLerpedPitch(var6);
         return var13;
      } else {
         float[] var10000 = new float[(-1638862 ^ protectionSeed & var0) - (protectionSeed ^ var0) ^ (protectionSeed | var0)];
         float var10003 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         float var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderYaw;
         float var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderYaw;
         float var7 = var10003;
         var10000[0] = MathHelper.lerp(var7, var8, var9);
         var10003 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         float var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.renderPitch;
         float var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderPitch;
         float var10 = var10003;
         var10000[1] = MathHelper.lerp(var10, var11, var12);
         return var10000;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         6808009640801877077L,
         7734268457451062971L,
         2212192714220871489L,
         -2178198830995664316L,
         -8578395276674228090L,
         -1373728455669572751L,
         -1292904530132480732L,
         -4588159612768453245L,
         208220218677256745L,
         -3234705094051987056L,
         4796572598585889086L,
         -6065464790772070248L,
         309182206241583132L,
         6120892729539025540L,
         -1321967884515074353L,
         -7983285211470522978L,
         6458925918123988061L,
         -2923156685049981269L,
         7424973633730571028L,
         -8137355533921278190L,
         -2134377031211507410L,
         3104172495391320050L,
         3697957952112248380L,
         4769145613845721402L,
         -6320115786128715616L,
         -4142410376668718238L,
         -4260620029402369665L,
         -7522927727654055506L,
         7481323834381528888L,
         5872399203859309231L,
         2110378861352449715L,
         -2382295843727210152L,
         -4241974093053989732L,
         -8074390867644708045L,
         3131039022709754921L,
         2441653793932030124L,
         6269513992109803038L,
         -4517199855383646763L,
         8484009714359332724L,
         -5022135822457646040L,
         -2608745018471795603L,
         5726325073844425634L,
         -1332125798834680012L,
         -1890069825979962906L,
         4632898946995823766L,
         -6250009332450010570L,
         -988983505241052454L,
         -8135740669600986492L,
         -1695077106875766820L,
         1466148937502705519L,
         -8704797881178362761L,
         -8367674307754000048L,
         4809113472944611711L,
         6979434128615131951L,
         -8458212183296168655L,
         -263897576673255567L,
         -3118278357989979221L,
         2802072929572219010L,
         -6524699636720464719L,
         -8796841984879108836L,
         5970372341869488665L,
         100334637573408467L,
         -5381902934570706325L,
         6476690529236052893L,
         167624935825609657L,
         -3615389773522743638L,
         8414961151306702369L,
         -8869454044949649763L,
         -5697295472130206138L,
         -6947778808083380171L
      };
      e = var0;
      Integer[] var1 = new Integer[70];
      f = var1;
      long[] var2 = new long[]{
         3350360098388127367L,
         5808255979876239401L,
         5608630646090711001L,
         1385563082717958958L,
         1274547207102119601L,
         3831711358091173321L,
         3935664573403614721L,
         2007064192308016826L,
         398650533361888213L,
         4150469292258509358L,
         6534887173284898672L,
         156309720588270941L
      };
      g = var2;
      Long[] var3 = new Long[12];
      h = var3;
      Object[] var4 = new Object[]{
         "K-N\u0007\u0019#K-Y[\u0015,QfYE\u00159V\u0017\u000e\u001cL}",
         float.class,
         void.class,
         "0\u001da\u0002U6;\u0012pM6;.\u0014",
         "Eu,I94Eu;\u00155;_>;\u000b5.XOo_gn",
         "\u001c.!\u0016X*\u001e0hiG$\u000794V[*\u001d:",
         "\b?K\u000edH\b?\\RhG\u0012t\\LhR\u0015\u0005\f\u0015:\u0013",
         double.class,
         "\u0017\u0010\u001cz\u001a*\u001c\u001f\r5r*\u0012\u0010\u001e",
         int.class,
         "\u0019\\6\u0005G|\u0004In'\u0006q\u001cO",
         "\u007f\u0007L\u0003^eq\u000e\u000b\u000bY~<\u000fFJm`^Q#-mcP*P\u0016pea7(\nCs[\u0017;!f>_R$#\u000eS~PR[|P^+4\u0005q\\$&\u0003\u0017\u0001;^1:\u0014X\u007fE3Z\nck!\r\u000e+em*[\u0016-eGJ8\u0015([}K-\u0012_B>B\u0016#\u001czKz\u0005\u0006\u0004a",
         "\u0006\u0019E[:G\u0004\u0007\f$%I\u001d\u000eP\u001b9G\u0007\rA",
         "i7\u007f>-?b8nqJ=w3n:q",
         "\u000e\u00056Q\u007fk\u000e\u0005!\rsd\u0014N!\u0013sq\u0013?sO&3",
         "<n\u001eoC\b\"f\u0004 $\t3}\tz\u0002\u000f",
         " hk(63+gzgW= l~=",
         "\u001d\u000b\u0018W\u0000N\u0013\u0002__\u0007U^\u0003\u0012\u001ePFEW\u0005S\u0003\u0018C(@TZjA\u000f|W\u001es4[SJ\u000bv\u00139xY:d\u001c$b\u000e\u001bQ\u0018%\u0006\u000b,m%\"nu\\L _yc\u000by27s\\\u000eU'8X\\YF\u0011\u0017G\u000b\u0010TD<pi8L\u0000\u000bx\u00028@\u0005?\u007fJXq\"\u0005_x-",
         "\u0018\u001d>=NT\u0018\u001d)aB[\u0002V)\u007fBN\u0005'{%\u0016\n",
         boolean.class,
         "V \u000f[\u001a1V \u0018\u0007\u0016>Lk\u0018\u0019\u0016+K\u001aJGNo",
         "g\u001ey]\tEg\u001en\u0001\u0005J}Un\u001f\u0005_z$?GW",
         "\u001fj|\r\u0017}\u001fjkQ\u001br\u0005!kO\u001bg\u0002P;\u0012J",
         "r5",
         "=,\u007f\n\u0006J89t\n\u0005M70\u007fHDz\u001em*g",
         ",u\u0005)\u0012\"2}\u001ffp>5`",
         "9\u000ev\u000e%z9\u000eaR)u#EaL)`$45\u0014z",
         "*M)p\u000eC$Dnx\tXiE#9W{\trsGTM\u0002B>jT\u0015u\u001aov+V-XSS1CtmOZ/\\5OtS\u0014E>eK~\u000ea\u001dXlh=B\u007f@7nSD\u0003D5L\u0006y3|A)&G\bKcm!\u001e\u001d{_X?|\u000ep>[.g\b\u00101z\u0016T*G`T\u0003",
         "fJGo\u0012pfJP3\u001e\u007f|\u0001P-\u001ej{p\u0004pH+",
         "\u0000\u000bf\u0001\u001bI\u000e\u0002!\t\u001cRC\u0003lH?\u0013\u0017(\u0000;Bt:!?\n6j\u0003[q\u0005=a\"Z\n5\ns.Y&\b=\u0015\u0015[8\u000b\u0016AT\u0003\f$?b\u0005\r\n\u001d\"\u0014%\u0000;\u001d\b@\b;|\u0004El/\u0019\u001f\n\u001a|^\u000f\u0007^&eX\r)/7K \u001b\f/<\u001f\u0007\u0000\u0000\u0000\u0004o<&\u001e\u00077",
         "z.",
         "&\u0015Ly!\u000f(\u001c\u000bq&\u0014e\u001dF0?Q\u00035\f{\u001e\u0007-)6Vy\t3\u00198w\u00030%'[S R\f\u0019+\\p\u0001\u001b8),$6\f\u0013+c$\f1\u001d4]\u0007\r9H\u0013&+Y\u0019\b\u000eN.33\u0011\u0001Z{\b|I3v\u0018\b\f!\u0003B2\u0016\u0002(\u001a]*0\u0000:\u000en\u000b\"=8Pl/",
         "I\u0017`[\\\u0013B\u0018q\u00140\u0010L\u001as[\u001c",
         "\tkXg\u0014\u0001\u0007b\u001fo\u0013\u001aJcR.-*SL'\\2\u001c+fGg\b\u0007\"v\u001c;\u001b?\fCG~\b\u0017\f>\u0014D.\u001659\u000fy\u0005:\u001dB%f1\\>fE[1\u001d\u0010G=@\u0010\u0017\"o3D%\u001c\u0014wER\u001c*#m&L7(\u001clCR\u00179=?#k\u0016\n\u0007Y$Y? \u00179\u0010G\u0013",
         "q*>@p7q*)\u001c|8ka)\u0002|-l\u0010x]%",
         "/\u0011",
         "4\u001eST,j4\u001eD\b e.UD\u0016 p)$\u0014Kt",
         "\u0013@C\fV&\u0013@TPZ)\t\u000bTNZ<\u000ez\u0001\u0011\u0003",
         ")e<q\u001f+\"j->u(6f&u",
         long.class,
         "*\b!%s.*\b6y\u007f!0C6g\u007f472b?(",
         "6M7N\t\"8DpF\u000e9uE=\u0007%\u000e,m|O+{\u0014E\\\u0010\f\n4LHE.umo}H\u0019\u001c)\u001fnWU#9[qu)\b\u0015N\u007fd\"\u0002\u0019\u001flI\"\u0002\u0003l~I\u0001\u001e(IMd!\u001a\u001e_p\u001b-\u0004\nJrb*ziOquV\u0014/xSO\u0007+o}.n,(\u000f\u0011\\n!",
         "!k~\u0006C*!kiZO%; iDO0<Q>\u001d\u0016tkmfI]0\u0010:<\u001e\u001b",
         "?Vx_c:=H1<h!\"MgEo",
         ">)\u0016p~->)\u0001,r\"$b\u00012r7#\u0013Vk+|",
         "\u001bh{Q2\u0017\u0015a<Y5\fX`q\u0018o>Do\u0002\u0005b\r#9`l\u000e2FT\u0003S\b0Ck\u001c\bo>==c^!7\u001eY`Xl\u001c\u001ah\u0019m5+\u0014B\u0018Ji\f$u\u0019u)\f\u0003lenhL!4\u0004p>!\u0013I:T\f(!@\u0004Ni(\u001dn<Q8\r7<fQ3:\u0000Z%~.",
         " B\u0018(nO\"\\QKeT=Y\u00072bC",
         "_<&%)\u007f\u0010?m*K}\b/Bs/a\u0003S\"ewb\u0016/gd:&n",
         "^Jv$p\u000e\u0007\u00163r\u0017\u0001Z[r\u0015}Y\r\u001a0u+V\tT\u000e",
         "!!>\u0017I=yp(\u0012(fp1'LDT$p|\u001a\u0013\u0003$'.TKhz#vQ(:w$8HCds|=+",
         "!T\rT{`4F\u0002H\u0007of\u0016L]VW\u000e\u0002PIC31t\u0003Sye.jSG\\p\u0001\u0007pE7Q\bH|~az{\u0007G\u0011W1 QA@^P\bUP}ic'C\u007fR;m.VFpwG\u0004\u0006\u0006qh:\fTPVJN\u000bGqqz[\u000f[\u0007jma5t`a>@\u0016Aw,k76J\u0007I|x1G=\u0012x64BAWy{p:Q\u001d?t2^\\\u0011?fJ",
         "\u000ea)T7\u0004V0?QV__q0\u000f:m\u000b3lSg:\u000bg9\u00175QUca\u0012V\u0003Xd/\u000b=]\\<*hoP[r3\u00031T\u0003wPQ<SMn;\u000f8\u000bH\r",
         "uV7!\n-i]6 1,vDi\"]\u001e\"\u00057}1%jB2;\n2y\u0004tE",
         "Q+f\u001b\u001du\twy\u001e'j\n5T\u001a[p0.P\u001f@b\u0010I \u0004\u001bu\u00145e\u0005V1lpt\u0012Xh\u0007.pJ]\u000b",
         "`Pe\u0016d?zR<\u0017\u0003V_VV;botM:0>=enX.<]BIc\u0011f<&n`\u0018r<Bn=\nJ_jpWW|]Rcn\u0001~`Y\u0010mVMiUIH\u0010O~BAZ6[\u007fD~6 Ga[\u0011e\u0010qj'm`7SBu\u0017V1CoQiwSCt{bGjyf%\u0013w\u001128bO\u0007T|8eV{\u0011}u!.",
         "\\K\u0013`\u00149@@\u0012a/8_YMcC\n\b\u001f\u00134\u0014]\u0003U\u0012m\u00110O]\u001d>/",
         ">:v\u0002=`jj4\u0004^w\"*s@,yVT\bB`,BmrC\u0013X>|1\u0015\u001frBW,&\u0007x\\OuE=toB\t\u0000?@dMv\u0013%ony\u0007\u0002\u000f\\R>,/<[al D\u0005UKdu\u001a\u001b-wl\r6\"lUD\u00070gh5x\u0019\u000f\u001aIK=7\u000e\u0019nm[\u0011\u007f`m2x3\u0003%l\u007f<K\u0018.*r}1\u00122\u007f2\u0006",
         "I\r*3\u0018N\u0015J9&$NMz*:MKM[K\u007f[\u001dWN7:ZP\u00136r,\u001fN\u0013P$}ZX)",
         "\n\u0001qf\u0018C\u0003D2~s\u0018\u0016\u00167l\u000f\u001e\u0010{$d\u000bH\r\u0012}8N\u001ej",
         "cB=6\u001c6sH2<}+oS0a\u0011\u0019=\u0014i6LNl\u0014<|Cud\u0016oz}",
         "G\b~1AS\u0001O/Z\u001fG\u0004Us6-\u0010B\u0004,kz\u0013\u0015\u000e{`\u001cEDKmZ",
         "5TWS}|*M\u0016UBo9Zu\u0005&}9&ARx1jF\u0017]|\u007fT",
         "\u0003Z\u0013k#u\nH\u001b&N}\fK\u000b|\"O]\u000eT&u\u0018\u000b\tQ*px]\u0006UdN",
         "TWy\r\u007fECD?K\u0001\u001bUZcQm)\u0006\u001f?\u000f<~\u0001LjIb\u0015_H2L\u0001GRO|Uj\u0019V\u0017y6",
         "N\u0015?[^=D\u001e?K/$\u0001^ArO\u0003B\u0010NV\u0015!|B]\u0003L\u0013I5fB\u0013'\u0017No~c\u0006w-HdS\r\u001d?8\u0005Lx\u001d\u0015KyH\u0002QJYRP.RJ^]h;i99Ce \u0013\u0017h\u0005Q\u0005u\fb[U\u001aaOi`C\u0004\u001c\u0016V`o\u001dw)@bh\u0005k\u0019@9AzA\b:\u0002Ix\u0012\u000e\u0004W\u0014-WL?_\u0016~QrcI\u0017=V\biUB}-",
         "\u0012EJ:8?IO[)A0[Sv\u0013\u0010>%BL\u000f'4\u0017\u001cC3 (9.s6\r/+\u0011\u0016><o;4s/\r3\u000f\u0016R,\b\u001e\u0018:Sh )\n-\u0012.x*\u001c-\u001b\f$\u0010<.hk\u001a)H\u0002K\f+80$[\n\u0011\f-\u001al8\"\u0007\f:M\n=\u000e\u0019\u0001Ql~\u0013=\u001eoSx?\u001e\u0000I8&;F\u0005*j+<\b\u001cA4/d\r\u007f\u00139(*\u0014\u0014M=p/wF@:>6\u001c\u0018Db;U",
         "\u0005\u0000x=;V\r\u0002+;\u0005\b\u0006Gt i:R\u0003.}\u0005\u0003PWny>\u000bR\u0004hG8\u000f\n\nz|t\\SK\u0014",
         "o\u007fg* \u0006<u#-\u0010\u00034t_)r\u0019d|de!@%\u0012bvqI;).%(\bU",
         "Uv\u0015\u0000K\"\u0006|Q\u0007{ \bADR\u001a5\t`-\u0003\u0019=^u\u0016OJd\u001f\u001b\u0010\\\u001am\u0001 \\\u000fC,o",
         "\u0016x>YKKErz^{^Kn\u0006Z\u0019T\u001d{=\u0016J\r\\\u0015;\u0005\u001a\u0004B.wVCE,",
         "\u000fd\u001e^t9W8\u0001[N)Va\u000fB\u0010.V{\u000b>w-[y\u0005U))\u0003|f",
         "\u0019dR\u001a\u001eS\\3R\u001a~U\b~BD\u0012g_9\u001d\u001dG0\u0019r\u001b\\\u0015\\_xM\u001f~",
         "9x4\u007fArm(vy\"e%hUBsk[yo^Dai'`bC}G\u0015PgnzU*5o_:E\u000fP~nfq-q}kKf\u0001p9C|t\u00161\u007f\u001b\u007fb\u00168]GEB\u0015K:y|69h]HmN\u001fx[rYS!OiARr\u0001n[^[g:r=\u001dFC%L\u0002\u001d=c/2{[z2D0hK\u007fj/nl\u0013z\t}ck]cb#g3X\u00000.`}Akn*8x\"9c-vaIggus\u0002Ep18rxOldx\t=Moy fhC~9D0o\u0019o3\"f>\\y\t",
         "\u001cL\u00040>-\u000bW\u0001=\u0000%\tY\r=l\u0017X\u001c]b0@\u0006H\u0015*m-\u000fZ\u001dg\u0000",
         "251\u00143\"jd'\u0011Ryc%(O>K7ds\u0016i\u001c73!W1wi7yRR%d07K9{`h2(kvg&+C5r?#H\u00118uq:#O<-tY",
         ";,\u000f\u0007z=o|M\u0001\u0019*'<n:H$Y-T&\u007f.ks[\u001ax2EAk\u001fU5W~\u000e\u0017duG[k\u0006U)syJ\u0005P\u0004dUKAx3vB\n\u0007 0`B\u0003%|\n@ApBB34mS%s\"LKC#I\u0016Qut\u0011z\u001dpUU#e\u0014enIE&\tAqwz&ra{\t\u0003`50\u0010\u000b\u0010p0h{U\u0014(5\u000b)X\u0013f,`w\\KcO2z[\u0005z$l~\u0003\u0000\u0019qt,L\u0002e4ua\bz \"0\u007f\b\u001cvsui2",
         "tA4+b\u001bq\u0001.s\u0010\u0012aG3-| 5\u000bow.wlAo){Me\u0004,1\u0010",
         "YR.3nm\u0000\u000eke\tdYH\u0010oyx0_g:w|TRk:e\u0004",
         "\u0011I~\u0017q|]AqDOtME!\u0019#F\u001c\u0005q@O/_\u0005?\u00063j^H{~",
         "KJUy1\u001f\u0013\u001bC|PD\u001aZL\"<vN\u001b\u0017xn!NLE:3J\u0010H\u001d?P\u0018\u001dOS&;F\u0019\u0017VEiK\u001eYO.7OF\\,",
         "%I1,b^#\u0015;/Y\u0003;O0\u001c8\u001b'u8\u001a>\u001a6M2V#\u0005b\u0014/-h[%H_k;\u0006mGd'h_,)",
         "\u0011\u0011ng^CWV?\f\u0000WRLc`2\u0000\u0015\u0013:4eFH\\=l\u0006\u0003\u001f\\=\f",
         "pc\u0001#EF<k\u000ep{N,o^-\u0017|}.\u0006p{\u0015>/@2\u0007P?b\u0004J",
         "\fcYM5f@)KE\tj\u001cmFReXJ \u001a\f4\u000fOn\u001aKqs\noW\u000f\tr\u0003n^\t`>I|V5",
         "`sK99Lw`\r\u007fG\u0012a~Qe+ 7:\u0000?\u007fw5hX}$\u001ckl\u0000xG\u00197nK<|\u00115=M\u0002",
         "!4?\bgD6'yN\u0019\u001a 9%Tu(s|y\n%\u007ft/,Lz\u0014*+tI\u0019F',:Pr\u0018#t?3",
         "\u0000\u0011RTvaU\u001fC\u0014\u0012nV\u0005]oubR~\u0003[.pG\u0002FZc4?",
         "I\u0004\u001byVYY\u000e\u0014s7DE\u0015\u0016.[v\u0013QGt\u000f!\u0011\u0003\u001f6TJO\u0007G37O\u0013\u0005\fw\fG\u0011V\nI",
         "|\u001f\f)s&:X]B-2?B\u0001.\u001fc}\u001e_|Hf)K\u0019!#8-\u0013\u001cBq5*]\u0005)/1rXf{\"6<A\r%&n9\"_/s0yD\t~6&C",
         "xR!]{++XeZK0+O\u0019Z!<=\\r\u0004%d8? \t\"*!T~\rz/B\u0006s\n46)XwR1U",
         "dl|pd4`0efTt8)na5i9\u0019jr.c2.\u0007$>g 6lz:?%U<~;2`1lz0a_",
         "4QO>\u000el+H\u000e81uy\u000fx[Tj9\u0012B_{{\u0004HbNN\u007f\u0011aMpS~>rY\u007fXbnCpMvZ\u001fRVFNY;HBkWl'E\u000b`z~\u000bC\tNZ~\rrY^\u0000)\u0010\\\u000f;Cs\u001e`\u0002ow*\u001fJWpJN7Rb]}k\naw9vhhxp\u0001\u000foi]K}Jn$\u00193m\u0000(+[W`\f(9#",
         "=dPJi$*2\u000fB\u000e~?d\r\u001fgr\u0006j\r\u000fc\u001442Q\fvp9>Q\u001e\u000e",
         "&\u0014 }}3;\u001d*\"\u0005/lV\u0006YT!\u0012G<Ec+ \u00193yd7\u000e+\u0003|I0\u001c\u0014ftxp\f1\u0003eI,8\u0013\"fL\u0001/?#\"d6=(bd<5+(kF`\u000f\u000b+\u0018!^6\u007f\u0007;Fo'\u0007!+@U\u0013\u001a\u001f\u001crf\u0018;?=@y\u0011.\u0004!&:\f\n\u001b\u001f\u0019i;:A$\"~(|\u0007Z o#?\u00191~k{:z<}<,*\u0018`t|w@",
         "ehi\u001d%=6b-\u001a\u0015*5~Q\u001a\u007f* f:D{r%\u0005hI|<<n6M$9_",
         "V[tY&\u0006WQ7\u0001\u0019_EM)\u0003um\u0012\u000bx]):W\u000e5\u001eg\u0002X_'\\\u0019\u0003BX6\u0007r]F\u00003d PAN*\u000f~T\u0019KI]sSWR\"\u0003w\u000bR14\u0016fB\u0014Xx\\tJ(",
         "> \u001d,O\u000f+2\u001203\u0000ybW%T\u0019\u0019\u0016h&q=/\u0013k\n\tX\f\u0014R=m\u0014\f\"R\u0015l\n?\"q\u0016MY9\u0004L\u001dy5..\u0016\u0005K\u000e:\u0000B0O\u001b\u0017.H-\u000e\u001f\u00132\u0010oN_)\u0016\u0017\u000bK(-5\u0017\u001bw\u001e?2H9]/\u0011'pnv4hq@/^\u000b$\u0003\u007fT_X)>\u00171H\u0017.3-:\b\t/p\u00162\nZ)N\u0012;\\\u00151!G5MUU",
         "Jj*Fj\b\f-{-4\u001c\t7'A\u0006KOfx\u0012QA\u0010f-H;@Eh}-h\u001cN8zK>M\u000b.@",
         ".\u0000Ybcs3\tS=\u001bodBYw|v\u00046ftYR23eX!7\u00114\\oE{\u0011\u0002\\GDe\"\u0002\u007fDe6$$BOQZ3\u000e\u0018Wca' Lbgt\n\u000eF\u007f&p\u000e\u0012\u001e=f046\u0019YcG0\u0015\u0019I_q\"\u0012Fku@\f\u0007~<^[uQN}vd9#q\u0006u1$\u0014\u001d=}3w\u0012#`\u007f3.\u0004A<vsunM=wpvUE?$vH",
         "T\u001a:+.%\u0012]k@p1\u0017G7,BfQ\u0016h{\u0015e\u0006\u001c?zs3WY)@",
         "wP@#+Sl\u0018\\!\u0016\\`]P&zn6\u0019\u0001|.94KY>uRjO\u0001;\u0016W6MJ\u007f-_4\u001eLA",
         "\u0017*^\u0000r^KmM\u0015N^\u0013\\Y\u001b$U\u001a\u0011\u0001\rrO\u000fmD\f?\u000bw(RI!\u000b\u0011~\u0003\f71",
         "LQp\"y\u0006\u0018\u00012$\u001a\u0011PA\u0011\u001fK\u001f.P+\u0003|\u0015\u001c\u000e$?{\t2<\u0014:V\u000e \u0003q2gN0&\u0014#V\u0012\u0004\u00045 S?\u0013(4d{\b\u0001?u\"#\u000b\u0017?|\u0000\u007f17<\u000fgA\bC\u0010,\u0000p\u0019;6<\u0006J-&\b\u000b4y&\u0007(*\u0006f/\u0012\u00136`%26\f\b_f\u0004E\u0012&3 \u000e\u0013QMfp\u001d\u0003\u000e&8tE\u0006mt5s\u000b\u001f\u0006*1+\u000e|S2cd\f\u0000\u00163. tE\u0000v0 \u0012\u0013Q3&\u001a"
      };
      k = var4;
      String[] var5 = new String[103];
      var5[1] = "java/lang/Float";
      var5[2] = "java/lang/Void";
      var5[7] = "java/lang/Double";
      var5[9] = "java/lang/Integer";
      var5[19] = "java/lang/Boolean";
      var5[39] = "java/lang/Long";
      l = var5;
   }
}
