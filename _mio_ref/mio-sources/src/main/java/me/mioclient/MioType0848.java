package me.mioclient;

import me.mioclient.mixin.MioContract1924;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class MioType0848 extends MioType0207 {
   private long m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i;
   private boolean m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc;
   private boolean m$$IAeQpcwM5VgttHXAFI0LLOlU3uWKYP8Czyr5TWqXQ64xxpiLc9Ef1vyVz62GGHrTJAjQLl26w7bDwpVtaBSVvs1CRvNeC55nO;
   private boolean m$$fKQD0lpNdSTQLXq9X6mCIJ8LlnD7MLQZ9exhTAP8IH9qoSYGO22XfYBekbvJFne9suxt1rASsnA5zjg6g5h7v0HkOTLDOZktc;

   public MioType0848(ElytraFlyModule var1) {
      super(var1);
   }

   @Override
   public void onEnable() {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var1).isGliding()) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!((Entity)var2).isOnGround()) {
            this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc = true;
            ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ((LivingEntity)var3).stopGliding();
         }
      }

      this.m$$IAeQpcwM5VgttHXAFI0LLOlU3uWKYP8Czyr5TWqXQ64xxpiLc9Ef1vyVz62GGHrTJAjQLl26w7bDwpVtaBSVvs1CRvNeC55nO = false;
      this.m$$fKQD0lpNdSTQLXq9X6mCIJ8LlnD7MLQZ9exhTAP8IH9qoSYGO22XfYBekbvJFne9suxt1rASsnA5zjg6g5h7v0HkOTLDOZktc = false;
      this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var3).isOnGround()) {
         this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc = false;
      } else {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var4).isGliding()) {
            this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc = true;
         }
      }

      PlayerInput var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
      boolean var2 = var5.jump();
      MioType0042 var6 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$oNnjccJ9By317Nj4HroWn9TUeZ1uOGo4tGnzYC7JLTMM26VbIVby8RjXMLXDDnQQgTvaRsttGNQqQuz9J7mZXLvkxmM8fGb3P;
      if (var6.getValue() == ElytraFlyModule.MioEnum0823.STRICT) {
         boolean var17;
         label38: {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var7).isOnGround()) {
               ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var9 = ((Entity)var8).getVelocity();
               double var10000 = var9.getY();
               long var10 = 4591870180066957722L;
               if (var10000 < 0.1) {
                  var17 = true;
                  break label38;
               }
            }

            var17 = false;
         }

         var2 = var17;
      } else {
         ElytraFlyModule var13 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         MioType1530 var12 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
         var12.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var13);
      }

      if (var2 || this.m$$IAeQpcwM5VgttHXAFI0LLOlU3uWKYP8Czyr5TWqXQ64xxpiLc9Ef1vyVz62GGHrTJAjQLl26w7bDwpVtaBSVvs1CRvNeC55nO) {
         int var15 = 1444409011;
         ElytraFlyModule var14 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         var14.m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq(var15);
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$IAeQpcwM5VgttHXAFI0LLOlU3uWKYP8Czyr5TWqXQ64xxpiLc9Ef1vyVz62GGHrTJAjQLl26w7bDwpVtaBSVvs1CRvNeC55nO = !((LivingEntity)var16).isGliding();
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((LivingEntity)var7).isGliding()
         && this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc
         && !m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision) {
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var9 = ((Entity)var8).getVelocity();
         if (var9.getY() < 0.0) {
            this.m$$IAeQpcwM5VgttHXAFI0LLOlU3uWKYP8Czyr5TWqXQ64xxpiLc9Ef1vyVz62GGHrTJAjQLl26w7bDwpVtaBSVvs1CRvNeC55nO = true;
         }
      }

      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var10).isGliding()) {
         int var11 = -1661869041;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var11)) {
            this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
         }

         MioType0042 var12 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$GKJMFsLyx2hkvqmSPv9NU3A8uNSPjqN2IPGKZcYJ2QxWUw5a7pyjbrTNkhDuAaXXQvEMpwbJp0aF8lqSmQp0sZbXoDlY8Pp7f;
         Float var13 = (Float)var12.getValue();
         float var2 = var13;
         MioType0042 var14 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$24vWoREStKA5LCS9p6yHh8hvUl0tozDa9vCCfWkrVRFM97jmAC1mim4F42tYUfiS6G1OCBnQ4c9UcvA20Zglt0sE2CxpJEA3W;
         Float var15 = (Float)var14.getValue();
         float var3 = var15;
         float var10000 = (float)(
            System.currentTimeMillis() - this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i
         );
         int var16 = 1140457472;
         var10000 /= 500.0F;
         int var17 = 1065353216;
         float var20 = 1.0F;
         float var19 = 0.0F;
         float var18 = var10000;
         float var4 = MathHelper.clamp(var18, var19, var20);
         float var23 = var2;
         float var22 = var3;
         float var21 = var4;
         float var5 = MathHelper.lerp(var21, var22, var23);
         double var25 = var5;
         MioType1362 var24 = var1;
         double[] var6 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25);
         double var10001 = var6[0];
         double var32 = var6[1];
         double var30 = 0.0;
         double var28 = var10001;
         ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((Entity)var27).setVelocity(var28, var30, var32);
         double var35 = 0.0;
         MioType1362 var34 = var1;
         var34.setY(var35);
         ClientPlayerEntity var37;
         ClientPlayerEntity var45 = var37 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var46 = ((Entity)var37).getVelocity();
         double var40 = 0.0;
         Axis var39 = Axis.Y;
         Vec3d var38 = var46;
         Vec3d var43 = var38.withAxis(var39, var40);
         ClientPlayerEntity var42 = var45;
         ((Entity)var42).setVelocity(var43);
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerPositionLookS2CPacket) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var3).isGliding()) {
            ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var4).isOnGround()) {
               this.m$$VE6LfKz51vqwq9EEeQ0f5ypmWPoTyWfTz6cZ1RBRm2GQp1nHcP8JV9FYo1zTpF99YsMFUHPqOvlQClrftPeYXvNBiFX8ZUp2i = System.currentTimeMillis();
               ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ((LivingEntity)var5).stopGliding();
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket var2) {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var5).isGliding()) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var6).isOnGround()) {
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Vec3d var8 = ((Entity)var7).getVelocity();
               double var10000 = var8.getY();
               long var9 = 4591870180066957722L;
               if (var10000 < 0.1) {
                  int var11 = -1661869041;
                  if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var11)) {
                     MioContract1924 var13 = (MioContract1924)var2;
                     int var12 = -1063256064;
                     var13.setPitch(-5.0F);
                  }
               }
            }
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var3 = var1;
      if (var3.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
         boolean var2 = false;
         int var5 = 211687713;
         ElytraFlyModule var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (var4.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var5)) {
            MioType0515 var6 = var1;
            if (!var6.m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf()) {
               ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var7).isGliding()) {
                  var2 = true;
                  this.m$$fKQD0lpNdSTQLXq9X6mCIJ8LlnD7MLQZ9exhTAP8IH9qoSYGO22XfYBekbvJFne9suxt1rASsnA5zjg6g5h7v0HkOTLDOZktc = false;
               } else if (!this.m$$fKQD0lpNdSTQLXq9X6mCIJ8LlnD7MLQZ9exhTAP8IH9qoSYGO22XfYBekbvJFne9suxt1rASsnA5zjg6g5h7v0HkOTLDOZktc) {
                  int var8 = -1661869041;
                  if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var8)) {
                     var2 = true;
                  } else {
                     this.m$$fKQD0lpNdSTQLXq9X6mCIJ8LlnD7MLQZ9exhTAP8IH9qoSYGO22XfYBekbvJFne9suxt1rASsnA5zjg6g5h7v0HkOTLDOZktc = true;
                  }
               }
            }
         }

         if (var2) {
            MioType0515 var9 = var1;
            float var11 = var9.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu()
               + (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 2 == 0 ? -2 : 2);
            MioType0515 var10 = var1;
            var10.setYaw(var11);
            MioType0515 var12 = var1;
            float var14 = var12.m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi()
               + (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 2 == 0 ? -2 : 2);
            MioType0515 var13 = var1;
            var13.setPitch(var14);
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
