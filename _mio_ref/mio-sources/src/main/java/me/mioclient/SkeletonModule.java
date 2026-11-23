package me.mioclient;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;

public class SkeletonModule extends Module {
   private static FreecamModule m$$rtzn8QcT0oFyb4xHHbhFiX0t61iRNKOjsKTMfCemadJ4AdaUnNjKl7JHQGG8WMAKoRo3pkIrFrO0Q4crJzdbN5ymK8s63zp2z;
   private MioType0042 m$$UOLqkV6S0pwcnIfhHswThFjVfB591dclUukg843pKuzjDGtpcrQ7LpQV0ivVQAA1ZfnC4fXibvLFyg2cGgUaQPrV0ZfkfiFoa;
   private MioType0042 m$$utnaRRLrcvQNcUKrw6wFP28qFSoOEa59DDNxrBEZ3BgSFTSVzTqR2d297Rq5GtF5XQ5iz4IN4sJbwX7CE7q7XG1cKaw2xQ5Rq;
   private MioType0042 m$$Rx92Q1gnvVVs0MclVD39M6ov8kQpqiFgaCyTdQwdSbbHF8O7NXtKvMqyu0n4ZBtK9DbTBI5dLGtRg3sZi9u6o0HfNwHSpaL7f;
   private MioType0042 m$$urohCHYNZxfR6wloc36FqnOrBdJisfqMUb7JbaH7MpHuKGuyNRWwo18Cj3LZmYJ5BefF36juTC1dIIT0j2o6miNc1c4nhQTdl;

   public SkeletonModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      SkeletonModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      SkeletonModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      MioType1208.MioType1212 var23 = var1;
      MatrixStack var2 = var23.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
      MioType1208.MioType1212 var24 = var1;
      float var3 = var24.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
      MioType0042 var25 = this.m$$Rx92Q1gnvVVs0MclVD39M6ov8kQpqiFgaCyTdQwdSbbHF8O7NXtKvMqyu0n4ZBtK9DbTBI5dLGtRg3sZi9u6o0HfNwHSpaL7f;
      Float var26 = (Float)var25.getValue();
      MioType0192.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var26);
      ClientWorld var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var28 = var27.getPlayers();
      Iterator var4 = var28.iterator();

      while (true) {
         Iterator var29 = var4;
         if (!var29.hasNext()) {
            MinecraftClient var213 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Framebuffer var223 = var213.getFramebuffer();
            MioType0042 var214 = this.m$$urohCHYNZxfR6wloc36FqnOrBdJisfqMUb7JbaH7MpHuKGuyNRWwo18Cj3LZmYJ5BefF36juTC1dIIT0j2o6miNc1c4nhQTdl;
            MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r, (Color)var214.getValue()
            );
            MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
            );
            MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
            );
            MioType0192.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
            MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var223);
            MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
            );
            MioType0042 var215 = this.m$$UOLqkV6S0pwcnIfhHswThFjVfB591dclUukg843pKuzjDGtpcrQ7LpQV0ivVQAA1ZfnC4fXibvLFyg2cGgUaQPrV0ZfkfiFoa;
            Boolean var216 = (Boolean)var215.getValue();
            if (!var216) {
               return;
            }

            int var217 = 1086324736;
            MioType0042 var218 = this.m$$Rx92Q1gnvVVs0MclVD39M6ov8kQpqiFgaCyTdQwdSbbHF8O7NXtKvMqyu0n4ZBtK9DbTBI5dLGtRg3sZi9u6o0HfNwHSpaL7f;
            Float var219 = (Float)var218.getValue();
            float var227 = 6.0F + var219;
            int var220 = 1069547520;
            int var221 = 1065353216;
            int var222 = 1073741824;
            MioType1010.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var227, 1.5F, 1.0F, 2.0F);
            MioType1010.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(recoveredText$2());
            return;
         }

         AbstractClientPlayerEntity var5;
         boolean var10000;
         label136: {
            Iterator var30 = var4;
            var5 = (AbstractClientPlayerEntity)var30.next();
            FreecamModule var31 = (FreecamModule)NativeBridge.module(FreecamModule.class);
            if (!var31.isToggled()) {
               GameOptions var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
               if (var32.getPerspective() == Perspective.FIRST_PERSON) {
                  var10000 = false;
                  break label136;
               }
            }

            var10000 = true;
         }

         boolean var6 = var10000;
         if (var5 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            if (!var6) {
               continue;
            }

            MioType0042 var33 = this.m$$utnaRRLrcvQNcUKrw6wFP28qFSoOEa59DDNxrBEZ3BgSFTSVzTqR2d297Rq5GtF5XQ5iz4IN4sJbwX7CE7q7XG1cKaw2xQ5Rq;
            Boolean var34 = (Boolean)var33.getValue();
            if (!var34) {
               continue;
            }
         }

         AbstractClientPlayerEntity var35 = var5;
         if (!((LivingEntity)var35).isDead()) {
            MioType0042 var36 = this.m$$urohCHYNZxfR6wloc36FqnOrBdJisfqMUb7JbaH7MpHuKGuyNRWwo18Cj3LZmYJ5BefF36juTC1dIIT0j2o6miNc1c4nhQTdl;
            Color var7 = (Color)var36.getValue();
            int var40 = 536839425;
            float var39 = var3;
            AbstractClientPlayerEntity var38 = var5;
            SkeletonModule var37 = this;
            Vec3d var8 = var37.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var38, var39, var40);
            MinecraftClient var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            EntityRenderManager var225 = var41.getEntityRenderDispatcher();
            AbstractClientPlayerEntity var43 = var5;
            EntityRenderManager var42 = var225;
            PlayerEntityRenderer var9 = (PlayerEntityRenderer)var42.getRenderer((Entity)var43);
            PlayerEntityRenderer var44 = var9;
            PlayerEntityModel var10 = (PlayerEntityModel)((LivingEntityRenderer)var44).getModel();
            MioType1208.MioType1212 var45 = var1;
            float var48 = var45.m$$uQl6C9cOXoq4faCklD5MBDxRwe2uJjm3uuRR9s0t0dUIjWmf95OhIuqDaLW6rfbTPHF7GHjXEQG9Wd8kPvh7Aic0ZqK7bce6o();
            AbstractClientPlayerEntity var47 = var5;
            PlayerEntityRenderer var46 = var9;
            PlayerEntityRenderState var11 = (PlayerEntityRenderState)((EntityRenderer)var46).getAndUpdateRenderState((Entity)var47, var48);
            PlayerEntityRenderState var50 = var11;
            PlayerEntityModel var49 = var10;
            var49.setAngles(var50);
            float var12 = var11.bodyYaw;
            float var226;
            if (var11.touchingWater) {
               int var51 = -1028390912;
               var226 = -90.0F - var11.pitch;
            } else {
               int var52 = -1028390912;
               var226 = -90.0F;
            }

            float var13 = var226;
            float var55 = var13;
            float var54 = 0.0F;
            float var53 = var11.leaningPitch;
            float var14 = MathHelper.lerp(var53, var54, var55);
            AbstractClientPlayerEntity var56 = var5;
            boolean var15 = ((LivingEntity)var56).isInSwimmingPose();
            AbstractClientPlayerEntity var57 = var5;
            boolean var16 = ((Entity)var57).isSneaking();
            AbstractClientPlayerEntity var58 = var5;
            boolean var17 = ((LivingEntity)var58).isGliding();
            ModelPart var18 = var10.head;
            ModelPart var19 = var10.leftArm;
            ModelPart var20 = var10.rightArm;
            ModelPart var21 = var10.leftLeg;
            ModelPart var22 = var10.rightLeg;
            MatrixStack var59 = var2;
            var59.push();
            double var65 = var8.z;
            double var63 = var8.y;
            double var61 = var8.x;
            MatrixStack var60 = var2;
            var60.translate(var61, var63, var65);
            Quaternionf var10001 = new Quaternionf();
            int var67 = 1127481344;
            double var10002 = (var12 + 180.0F)
               * MioType0353.m$$g1oQ6qW4rOlsdwRBWQZv40tLElD3TLhwJArP9XtfzcwMgeQNEPLuBJwJR5RMURbqsAJ9EOm19L2Nz06hx710EXBoA3Jco4J1q;
            long var68 = 4640537203540230144L;
            var10002 /= 180.0;
            long var70 = -4616189618054758400L;
            double var79 = 0.0;
            double var77 = -1.0;
            double var75 = 0.0;
            double var73 = var10002;
            Quaternionf var72 = var10001;
            Quaternionf var82 = var72.setAngleAxis(var73, var75, var77, var79);
            MatrixStack var81 = var2;
            var81.multiply(var82);
            if (var17) {
               PlayerEntityRenderState var83 = var11;
               var13 = var83.getGlidingProgress();
               if (!var11.usingRiptide) {
                  int var84 = -1028390912;
                  float var86 = var13 * (-90.0F - var11.pitch);
                  RotationAxis var85 = RotationAxis.POSITIVE_X;
                  Quaternionf var88 = var85.rotationDegrees(var86);
                  MatrixStack var87 = var2;
                  var87.multiply(var88);
               }

               if (var11.applyFlyingRotation) {
                  float var90 = var11.flyingRotation;
                  RotationAxis var89 = RotationAxis.POSITIVE_Y;
                  Quaternionf var92 = var89.rotation(var90);
                  MatrixStack var91 = var2;
                  var91.multiply(var92);
               }
            } else if (var11.leaningPitch > 0.0F) {
               float var94 = var14;
               RotationAxis var93 = RotationAxis.POSITIVE_X;
               Quaternionf var96 = var93.rotationDegrees(var94);
               MatrixStack var95 = var2;
               var95.multiply(var96);
               if (var15) {
                  int var97 = -1082130432;
                  int var98 = 1050253722;
                  float var102 = 0.3F;
                  float var101 = -1.0F;
                  float var100 = 0.0F;
                  MatrixStack var99 = var2;
                  var99.translate(var100, var101, var102);
               }
            }

            double var228;
            if (var16) {
               long var103 = 4603579539098121011L;
               var228 = 0.6;
            } else {
               long var105 = 4604480258916220928L;
               var228 = 0.7F;
            }

            if (var16) {
               long var107 = 4597454643755220992L;
               var10002 = 0.23F;
            } else {
               var10002 = 0.0;
            }

            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, var228, var10002, var7);
            double var229;
            if (var16) {
               long var109 = 4607407598781385933L;
               var229 = 1.05;
            } else {
               long var111 = 4608983858543591424L;
               var229 = 1.4F;
            }

            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, var229, 0.0, var7);
            long var113 = -4623035089402462208L;
            double var230;
            if (var16) {
               long var115 = 4607407598566637568L;
               var230 = 1.05F;
            } else {
               long var117 = 4608758678776971264L;
               var230 = 1.35F;
            }

            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(-0.37F, var230, 0.0, var7);
            long var119 = 4600336947452313600L;
            double var231;
            if (var16) {
               long var121 = 4607407598566637568L;
               var231 = 1.05F;
            } else {
               long var123 = 4608758678776971264L;
               var231 = 1.35F;
            }

            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.37F, var231, 0.0, var7);
            long var125 = -4628799696796647424L;
            double var232;
            if (var16) {
               long var127 = 4603579539312869376L;
               var232 = 0.6F;
            } else {
               long var129 = 4604480258916220928L;
               var232 = 0.7F;
            }

            if (var16) {
               long var131 = 4597454643755220992L;
               var10002 = 0.23F;
            } else {
               var10002 = 0.0;
            }

            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(-0.15F, var232, var10002, var7);
            long var133 = 4594572340058128384L;
            double var233;
            if (var16) {
               long var135 = 4603579539312869376L;
               var233 = 0.6F;
            } else {
               long var137 = 4604480258916220928L;
               var233 = 0.7F;
            }

            if (var16) {
               long var139 = 4597454643755220992L;
               var10002 = 0.23F;
            } else {
               var10002 = 0.0;
            }

            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.15F, var233, var10002, var7);
            MatrixStack var141 = var2;
            var141.push();
            float var238;
            if (var16) {
               int var142 = 1065772646;
               var238 = 1.05F;
            } else {
               int var143 = 1068708659;
               var238 = 1.4F;
            }

            float var147 = 0.0F;
            float var146 = var238;
            float var145 = 0.0F;
            MatrixStack var144 = var2;
            var144.translate(var145, var146, var147);
            ModelPart var150 = var18;
            MatrixStack var149 = var2;
            SkeletonModule var148 = this;
            var148.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var149, var150);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, 0.0, 0.0, var7);
            long var151 = 4594572340058128384L;
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, 0.15F, 0.0, var7);
            MatrixStack var153 = var2;
            var153.pop();
            MatrixStack var154 = var2;
            var154.push();
            int var155 = 1041865114;
            float var239;
            if (var16) {
               int var156 = 1058642330;
               var239 = 0.6F;
            } else {
               int var157 = 1060320051;
               var239 = 0.7F;
            }

            float var10003;
            if (var16) {
               int var158 = 1047233823;
               var10003 = 0.23F;
            } else {
               var10003 = 0.0F;
            }

            float var162 = var10003;
            float var161 = var239;
            float var160 = 0.15F;
            MatrixStack var159 = var2;
            var159.translate(var160, var161, var162);
            ModelPart var165 = var22;
            MatrixStack var164 = var2;
            SkeletonModule var163 = this;
            var163.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var164, var165);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, 0.0, 0.0, var7);
            long var166 = -4619792497541906432L;
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, -0.6F, 0.0, var7);
            MatrixStack var168 = var2;
            var168.pop();
            MatrixStack var169 = var2;
            var169.push();
            int var170 = -1105618534;
            float var240;
            if (var16) {
               int var171 = 1058642330;
               var240 = 0.6F;
            } else {
               int var172 = 1060320051;
               var240 = 0.7F;
            }

            if (var16) {
               int var173 = 1047233823;
               var10003 = 0.23F;
            } else {
               var10003 = 0.0F;
            }

            float var177 = var10003;
            float var176 = var240;
            float var175 = -0.15F;
            MatrixStack var174 = var2;
            var174.translate(var175, var176, var177);
            ModelPart var180 = var21;
            MatrixStack var179 = var2;
            SkeletonModule var178 = this;
            var178.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var179, var180);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, 0.0, 0.0, var7);
            long var181 = -4619792497541906432L;
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, -0.6F, 0.0, var7);
            MatrixStack var183 = var2;
            var183.pop();
            MatrixStack var184 = var2;
            var184.push();
            int var185 = 1052602532;
            float var241;
            if (var16) {
               int var186 = 1065772646;
               var241 = 1.05F;
            } else {
               int var187 = 1068289229;
               var241 = 1.35F;
            }

            float var191 = 0.0F;
            float var190 = var241;
            float var189 = 0.37F;
            MatrixStack var188 = var2;
            var188.translate(var189, var190, var191);
            ModelPart var194 = var20;
            MatrixStack var193 = var2;
            SkeletonModule var192 = this;
            var192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var193, var194);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, 0.0, 0.0, var7);
            long var195 = -4620242857612017664L;
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, -0.55F, 0.0, var7);
            MatrixStack var197 = var2;
            var197.pop();
            MatrixStack var198 = var2;
            var198.push();
            int var199 = -1094881116;
            float var242;
            if (var16) {
               int var200 = 1065772646;
               var242 = 1.05F;
            } else {
               int var201 = 1068289229;
               var242 = 1.35F;
            }

            float var205 = 0.0F;
            float var204 = var242;
            float var203 = -0.37F;
            MatrixStack var202 = var2;
            var202.translate(var203, var204, var205);
            ModelPart var208 = var19;
            MatrixStack var207 = var2;
            SkeletonModule var206 = this;
            var206.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var207, var208);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, 0.0, 0.0, var7);
            long var209 = -4620242857612017664L;
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0, -0.55F, 0.0, var7);
            MatrixStack var211 = var2;
            var211.pop();
            MatrixStack var212 = var2;
            var212.pop();
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, ModelPart var2) {
      if (var2.roll != 0.0F) {
         float var4 = var2.roll;
         RotationAxis var3 = RotationAxis.POSITIVE_Z;
         Quaternionf var6 = var3.rotation(var4);
         MatrixStack var5 = var1;
         var5.multiply(var6);
      }

      if (var2.yaw != 0.0F) {
         float var8 = var2.yaw;
         RotationAxis var7 = RotationAxis.NEGATIVE_Y;
         Quaternionf var10 = var7.rotation(var8);
         MatrixStack var9 = var1;
         var9.multiply(var10);
      }

      if (var2.pitch != 0.0F) {
         float var12 = var2.pitch;
         RotationAxis var11 = RotationAxis.NEGATIVE_X;
         Quaternionf var14 = var11.rotation(var12);
         MatrixStack var13 = var1;
         var13.multiply(var14);
      }
   }

   private Vec3d m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Entity var1, float var2, int var3) {
      float var5 = var2;
      Entity var4 = var1;
      Vec3d var10000 = var4.getLerpedPos(var5);
      GameRenderer var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var7 = var6.getCamera();
      Vec3d var9 = var7.getCameraPos();
      Vec3d var8 = var10000;
      return var8.subtract(var9);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Skeleton";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Draws skeletons for players.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "bloom_mask";
   }
}
