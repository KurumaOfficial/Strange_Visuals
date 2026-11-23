package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.joml.Vector2f;

public class FreeLookModule extends Module {
   private static FreecamModule m$$9kRWYpOUjrgkVolO4pqw5b7jrHeByb97JWyhruGPMh9GZTvyL95GR36TFoFmXnOj8JEBNJTZPb6uCwRwXIMQ0N8Rl8dgzTmxg;
   private final MioType0150 m$$qIfJY2cSeNSD7KLQ33Bw2XgDSJXbSScRqqezhvi5M77ZpVJNoIsTDNysqgTN7WB1APfV3BmzFb7Lk4MIQOcvdZ9ET6FGjU3dR;
   private final Vector2f m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
   private Perspective m$$cZVhIRKEjqChyuuAy1lyDpK8lQSx67wcz2gppYv4klcPG5D4kETUky7Iskr9cK42r6yLpd43lKHuOiwqvRnr3tUXZi5Moocsj;
   private float m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd;
   public MioType0042 m$$sOFD6xciu6z2YmZgCnGXPiTh62o4kbON9k4iLdumI5KGL6F2GJ97V5lPBO2scu9DeUG1ASLe4Eun4MnVdLo3iCejF2UtfSIsT;
   private static int protectionSeed = -1018138574;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public FreeLookModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      int var1 = 1073741824;
      this.m$$qIfJY2cSeNSD7KLQ33Bw2XgDSJXbSScRqqezhvi5M77ZpVJNoIsTDNysqgTN7WB1APfV3BmzFb7Lk4MIQOcvdZ9ET6FGjU3dR = new MioType0150(2.0F, true);
      this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn = new Vector2f();
      FreeLookModule var2 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var2);
   }

   @Override
   public void onEnable() {
      FreeLookModule var3 = this;
      if (var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         FreeLookModule var4 = this;
         var4.disable();
      } else {
         int var5 = 1120403456;
         this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd = 100.0F;
         int var8 = 329914885;
         float var7 = 0.0F;
         MioType0150 var6 = this.m$$qIfJY2cSeNSD7KLQ33Bw2XgDSJXbSScRqqezhvi5M77ZpVJNoIsTDNysqgTN7WB1APfV3BmzFb7Lk4MIQOcvdZ9ET6FGjU3dR;
         var6.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var7, var8);
         GameOptions var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         Perspective var10001;
         if (var9.getPerspective() == Perspective.FIRST_PERSON) {
            var10001 = Perspective.THIRD_PERSON_BACK;
         } else {
            GameOptions var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
            var10001 = var10.getPerspective();
         }

         this.m$$cZVhIRKEjqChyuuAy1lyDpK8lQSx67wcz2gppYv4klcPG5D4kETUky7Iskr9cK42r6yLpd43lKHuOiwqvRnr3tUXZi5Moocsj = var10001;
         int var12 = 1424905191;
         FreeLookModule var11 = this;
         MioType0585.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var11, var12);
         Vector2f var10000 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
         ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var22 = ((Entity)var13).getYaw();
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var17 = ((Entity)var14).getPitch();
         float var16 = var22;
         Vector2f var15 = var10000;
         var15.set(var16, var17);
         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player instanceof MioContract1183 var1) {
            float var19 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn.x;
            MioContract1183 var18 = var1;
            var18.setCameraYaw(var19);
            float var21 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn.y;
            MioContract1183 var20 = var1;
            var20.setCameraPitch(var21);
         }
      }
   }

   @Override
   public void onDisable() {
      int var2 = 423517604;
      FreeLookModule var1 = this;
      MioType0585.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var1, var2);
      ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vector2f var3 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
      float var5 = var3.x();
      ClientPlayerEntity var4 = var10000;
      ((Entity)var4).setYaw(var5);
      Vector2f var6 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderYaw = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
         .renderYaw = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastYaw = var6.x();
      var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vector2f var7 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
      float var9 = var7.y();
      ClientPlayerEntity var8 = var10000;
      ((Entity)var8).setPitch(var9);
      Vector2f var10 = this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
      m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastRenderPitch = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
         .renderPitch = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastPitch = var10.y();
      GameRenderer var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var20 = var11.getCamera();
      int var12 = 1065353216;
      float var18 = 1.0F;
      boolean var17 = false;
      boolean var16 = false;
      ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Camera var13 = var20;
      var13.update((World)var14, (Entity)var15, var16, var17, var18);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1544.MioType1546 var1) {
      MioType1544.MioType1546 var2 = var1;
      if (var2.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof LevelLoadingScreen) {
         FreeLookModule var3 = this;
         var3.disable();
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      FreeLookModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var3 = 1120403456;
         float var5 = this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd - 100.0F;
         MioType0150 var4 = this.m$$qIfJY2cSeNSD7KLQ33Bw2XgDSJXbSScRqqezhvi5M77ZpVJNoIsTDNysqgTN7WB1APfV3BmzFb7Lk4MIQOcvdZ9ET6FGjU3dR;
         var4.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var5);
         MioType0150 var6 = this.m$$qIfJY2cSeNSD7KLQ33Bw2XgDSJXbSScRqqezhvi5M77ZpVJNoIsTDNysqgTN7WB1APfV3BmzFb7Lk4MIQOcvdZ9ET6FGjU3dR;
         var6.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1717 var1) {
      MioType0042 var2 = this.m$$sOFD6xciu6z2YmZgCnGXPiTh62o4kbON9k4iLdumI5KGL6F2GJ97V5lPBO2scu9DeUG1ASLe4Eun4MnVdLo3iCejF2UtfSIsT;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         float var10001 = this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd;
         MioType1717 var4 = var1;
         float var10002 = (float)var4.m$$IvBg8JxGuLNL7PLoTOoBarkJv7bH8AOExIPfWM8O6fG8WqXJ0pFTUziZ7kbuU2mBtLUOs0ktGYM2kKgaYmmTQSoL9Mbtn6b8M()
            * this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd;
         int var5 = 1034147594;
         this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd = var10001 - var10002 * 0.08F;
         int var6 = 1065353216;
         int var7 = 1128792064;
         float var10 = 200.0F;
         float var9 = 1.0F;
         float var8 = this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd;
         this.m$$r7EFakMAxfuzHOYYBK0apeMBmpTYyRLoOXht9XtLi6wCSVi4FUFduGI7mKZ81B6hWi7ouyfiu6sQodIUVUvKv714rfmhoNSXd = MathHelper.clamp(var8, var9, var10);
         MioType1717 var11 = var1;
         var11.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      FreecamModule var2 = (FreecamModule)NativeBridge.module(FreecamModule.class);
      if (!var2.isToggled()) {
         Perspective var4 = this.m$$cZVhIRKEjqChyuuAy1lyDpK8lQSx67wcz2gppYv4klcPG5D4kETUky7Iskr9cK42r6yLpd43lKHuOiwqvRnr3tUXZi5Moocsj;
         GameOptions var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
         var3.setPerspective(var4);
         MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         ClientPlayerEntity var5;
         ClientPlayerEntity var10001 = var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((PlayerEntity)var5).getBlockInteractionRange();
         float var10003 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         boolean var10 = false;
         float var9 = var10003;
         double var7 = var10002;
         ClientPlayerEntity var6 = var10001;
         var10000.crosshairTarget = ((Entity)var6).raycast(var7, var9, var10);
      }
   }

   public Vector2f m$$oKs1tANtKPxAHb1rVibuQSyNWq69YazbpHpvdqTVsAlyxfhasOX1EXyjhcp4OByRyWTlvSGAGEBBTHOjKS8UPHHAFPJtZLi3v(int var1) {
      return this.m$$QTc9DWGjDfxBpd3zrDGyIJEf1qlqGV0ERrXF04Ap8N0dKQX9kp3Wg1CaSrxQqb49jPFc3Eepfp4Q9tuP8rwCCKBgnow6Mi3gn;
   }

   public boolean m$$NYNXt7iON3LhCL7TEcc6Lm1dJx67ZUBmq5NAszYtkAQJoDmMDKmphz9v1gYEaOiPYfdfdlwfjMAiShChlc3EgMAKJosp1LbD9(int var1) {
      FreeLookModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$sOFD6xciu6z2YmZgCnGXPiTh62o4kbON9k4iLdumI5KGL6F2GJ97V5lPBO2scu9DeUG1ASLe4Eun4MnVdLo3iCejF2UtfSIsT;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   public float m$$ApMXE72iPq6CVXnLTeiaZMRkQAgK4L6B5pLlKKjZo6md9n1S2cy6shWN2HTUCxNm7Wh0lF0xud92gswz1MWNzfXv4WJzbZ88F(int var1) {
      MioType0150 var2 = this.m$$qIfJY2cSeNSD7KLQ33Bw2XgDSJXbSScRqqezhvi5M77ZpVJNoIsTDNysqgTN7WB1APfV3BmzFb7Lk4MIQOcvdZ9ET6FGjU3dR;
      float var10000 = var2.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
      int var3 = ((-2120577126 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      return var10000 / Float.intBitsToFloat(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00c9><I\u0011\u00d8\u009b\u007f8\u00cc\u00a56\u00ff\u001c\u000f\u00c8\u00a9\u00fa\u00bbw\u00ad^\u00fe\u00e8/\u00e6\u00ea\u008alM\u0015\u00e8\u00ae\u00a7\u0086\u0087r0\u000bdI>\u0081\u00db\n6\u00ac\u00ea\u0000M\u00f6RV\u0001\u0082\u00c3\u00de\\O\u00a8j\u00e7\u0006\u00df0\u0000JHV\u0091\u00e2\u0016\u00bb",
         "\u00e3`\u0097Uw\fDh"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -4484379285164366512L,
         457069723059045259L,
         5513682018460864864L,
         -1190860554258548930L,
         8663137417031285004L,
         1594585597241928748L,
         -8373224692855097639L,
         135806405082641670L,
         -2953792993551945997L,
         6243173924470930946L,
         3920036171473787251L,
         1335706880211615825L,
         8747736856099264397L,
         -1228266319054530130L,
         -9217622520505104455L,
         -3062598394854954285L,
         8637789128772282015L,
         6026825462037338233L,
         1976753018279112552L,
         4438207487106572209L,
         -3655109657546531404L,
         -858399147824859847L,
         7452272523732322283L,
         -3658633577897663950L,
         -316797794720062580L,
         142895723639446333L,
         150443460648906949L,
         -8509993467107699763L,
         -3943710174477126391L,
         7275691091672638469L,
         4443335014082864475L,
         -6085261754420548311L,
         3811941975767828514L,
         -6383835229372689531L,
         -122946618010356953L,
         -4633821711573228009L,
         3606481551426974697L,
         -7433347420888042080L,
         5693497011986209721L,
         8184306738150965331L,
         7818130020480835919L,
         -3251893583030397475L,
         1146728046898963286L,
         -8006431110497504779L,
         -2933554500341539041L,
         -4338268944637398391L
      };
      g = var2;
      Integer[] var3 = new Integer[46];
      h = var3;
      long[] var4 = new long[]{5965019046967383219L, 1228800645442021778L, 9007776980541209230L, 6394280697337628830L, 8666557003195201590L};
      i = var4;
      Long[] var5 = new Long[5];
      j = var5;
      Object[] var6 = new Object[]{
         "]\u000e\u0013yz]S\u0007Tq}F\u001e\u0006\u00190tx\u0007<Ibd\u0003FZIdzf\u0001\fLQC\u0005V\u0001~s|Vu.\u000bC\u007f]\\\u0003\bswaE-M#A\n^\u0018y &PW\u001a\\a\"U|9I@Z\\\\\u0019p_TzY\u0011PF&xT2\f~Fz\u0005\"\\EUd\u0002\n\u0004`X]A,Xv&",
         float.class,
         void.class,
         "wGi\u000b(\nwG~W$\u0005m\f~I$\u0010j}.\u0014p",
         "\\{\u0011\u000ff~\\{\u0006SjqF0\u0006MjdAAP\u00152/",
         "d\u000bX}W o\u0004I2? a\u000bZ",
         int.class,
         "P,\u0006\rDXP,\u0011QHWJg\u0011OHBM\u0016E\u0017\u001f",
         "9-C;]l7$\u00043Zwz%Ir[Gb\u0006_ dj\u001bz=1\u007fV.%\u000e\u0019GU0*7fq;6\u000e8eeWl\u0018*7_n.!%\u000fpH\u001a9\"cpH\u001a2Z2P4ez/\u0003\fg\u0018\f\u00027NT\u0012\u0001\u0001oD2.=\u00072fL\u00182/\u0000@k\u0019/X\fpWm;>#b",
         boolean.class,
         "\\Tt!N1^J=YA=GIa=B",
         "{Ny\u0012U\u0006uG>\u001aR\u001d8Fs[w'%`\u001b\u0007j[PD\u0013\u0011x U\u001b$\u0018_\u0007 H?\u0011j\u000f[\u001b\u0018\u0017]\u0013zY$=n\u000b\"C%\ts%'n\u00079d\u001dwM:3\n\u0018x}\u000f5\u0005X$C6H\u000f<%\u001ad\u0013Q\u001bW\u001b\u001f\bi1.o\u001f'DPWb\u001aNi-`g\u0019\u0007j",
         "Hox~<\u001dFf?v;\u0006\u000bgr72%iX$f\u001c$kRcW1#Um\u001cK\u0001GSN\u0005@d$HS!q8:u]&w` l`&e\u0017>fs!b\u0011\u001ck>!~?\u0015I\\\u0013},=SI\u0003ce\u001epz,~\u001f\u0000\u0017o\u0006Y\u0006%PAo`-1Q39G\u0017DP~\u0010J'",
         "\u001bFX!x9\u0015O\u001f)\u007f\"XNRhP\u0006E\u00124\ny4$\u001b8\t!5\u0018t\u000f$\u007fe\u0003\u001a\u0002\u0000F5:O\u0014\u001eu:CK=zk\u0018\u0018O\u00124%\u00025L\u0014>$`=L\u000e(\u007f=>n8\u001e\u007f#N\u0016\u0007+[c\u0015hA\u001c$f\u0007pA\u0006R&Nb\u0019\rC%.W\u001b\u000ftbAON\u001aI",
         "E5Y;D1K<\u001e3C*\u0006=Sr\u0019\u0006rb\u0018,t\u0016k\u0004<\u001cz\u0012K\u001a\u0012\u0017F$L<6,N9k'\u001a.h'x\u001b14_\u001fN\u0013&\u0007\u001c1`\"\u001b\u001eY9~g6\u000f\\\t\u0010\"\u001c\u0004\u0019\u0010X(\u001f`\u001f\u0014\u00197'\u0000^kE`4<\u0018(~(\u0010\u0019Zk\u0019`\u0001\u0010\u00147z!\"g[",
         "8,$g\u007f+3#5(\u0013(=!7g?",
         "\u0015&\\\u001dII\u001b/\u001b\u0015NRV.VT\u0010q6\u0019\u0006*\u0013G=)K\u0007\u0013\u001fJq\u001a\u001bl\\\u00123&>vIK\u0006:7hV\n$\u0001>SO\u0001\u000e>\u0013Ik\"3\u0019\u0005zH@+B\u0003\u0014N</@!As\f\u00174DaM7 \u0016\u0000f\u0014\"\u0010*5xv1\u001bK6im7{D\u0017Q^\u0015,\u00159D",
         "=^]\u001flz6QLP\rt=ZH\n",
         "\u0013P\u001bwcf\u0013P\f+oi\t\u001b\f5o|\u000ej[h6;",
         "b\u0014ba]mb\u0014u=Qbx_u#Qw\u007f.'v\u00033",
         "X$y\t\u0016\bX$nU\u001a\u0007BonK\u001a\u0012E\u001e<\u0015BV",
         "h\u001ao\u000bGNh\u001axWKArQxIKTu ,\u0010\u001d",
         "6KP/\\88B\u0017'[#uCZfM>\bC\u000ftt3\bl\u001c\u0018M-\u0016JO2]d\b`;\u0015F#jK1\u000ez\u001a\u0014|I\u0016C\u0016\u0003GO\u0012`\u0018\u0011k)\u0014r\u001fk@&\u0017\u007f2\t|I7Rg\b[\u001b\u001bo\u001f<\u0016\u000b\u001b|\r\rj\u001c:f\u0011\u0019oN\u0006@\"\u0003ZJ\u000bX\u0019\u0015L\u0007qP",
         double.class,
         "^L=T\u0001/^L*\b\r D\u0007*\u0016\r5CvzO_t",
         "A}7%\u0012>Otp-\u0015%\u0002u=lJ\u001czj*-1\u000bK@m\u0005-;M M\n+gOp[\u0011\t)o/Xq>+i|O;\u0016=YML\r\u001d7\u001e,\\x\u0015 @)z;\u0017f],M\u0004N\u0013^U. \t\u0006e)}1<%`]I:\u0002\u0016{Tk\u001a\u00165\u001a|t\r\u00149h a\u007f\u0012",
         "jk;\ba1db|\u0000f*)c1AM\u001dpKp\tChHcPVd\u0019hjD\u0003Ff1Iq\u000eq\u000fu9b\u0011=0e}}3A\u001bIhs\"J\u0011E9`\u000fJ\u0011_Jr\u000fi\rtoA\"I\tBy|]E\u0017Vl~$Bi5i}3>\u0007s^_\to83[\"(D;S7P(I",
         long.class,
         "^\b~\u000b\u0007YP\u00019\u0003\u0000B\u001d\u0000tB\u001doD]c0\u0007@{&>%%@d<\u0004\u001f\\zX&\u0000\u0000[ga]\u001a1\u0016L\u0003)\u001c\u0015\u000bGdX\u0005S=a\u00029<) Q`/1/\u001a~\u007f4\t\u0010#b]U#-(\u000f[\u0018\n\"\u000fe\u0005+\u001f\u000b?XX\u0001\u00032&\u000f\u000351\u001f\u000fO@(\u000778",
         "\u007f7K]71\u007f7\\\u0001;>e|\\\u001f;+b\r\u000b@m",
         "e\"EXGoe\"R\u0004K`\u007fiR\u001aKux\u0018\u0003E\u0013",
         "TyBg}\u0006\u0000w\u0018q\u0005\u0007\u0004l\u001fyi5T/C#\u0005\r\nk\u0011!b\t\u0019u\u0014\u001ey\u0005\u0003 \u0002x}\u0003\u0017\u0010Ad4R\ty\u0018l=\u0005is\u0002zw[\u0012b\u0010rwb",
         "LA\u0011h:t\b\\\u0006g\u0004r_\n\u0003D\u007f,.{\u000bJMe8Y\u0017f4R\u0012Y6T~\\\fx\u0016``pBk(]~R\u0014\u0018[;Er.A\bC?L+{\u0017`;F\u0017[\nvKoN\u0016.>{^\u000f]\u0010DOXO}\u0012{Jo\u001dL\u000ffJU7e&XfYBZ24ge\"|Z\u00044m\u0016HZb=q\u0015\\j8eyL\u0017\ta`j\u0014&Sg5/\u0018\u0017\u00154`ys",
         "\u001e4|d\u001ddK>t;{o!(r>KbG,t*{",
         "s-\ru;y40PrDf.7!y8|\u0014,%|#n4KWy*8y(\u000e|9`H7\frtz.3\nfD",
         "&\u00134\u000enypNk\u0005\u0004vc\u0006V4?n\bnW5DN?pR\u000eBX%OG'\u007f#\bHR \\h\u007fX6O]N\u000f\u0013V\u0006t_/@u\u0006]|tGv\u0012kC\rDl,FH\u001euI\u0017`X4Ca\u0013\\L1wm,BM\fNW\u0002t-,wg\u0007Tm%\u0017d<{l RG~xt%\u001av\u0018|r1*",
         "A6_^\u0011K\u001e\"\u0011\u0011iH\u000b\u0001J\f\u0006M\u001d1-]\u0013\u0018@=D\u0004\u001b\u0011\u0017]",
         "ZB~)\r\u001c\u0005^r!f \u007f^D\u0012\u0007\u0019TE(\u0019[KEfJ\u0007Y+bAq8\u0003J\u0006fr1\u0017Jbf/#/)JxE~\u0019+rk|(\u001b\u0016y\u0018\u007f\u007f(\u001fuAZ9*\bbIH\u001f>\tdv$\t\"\u0017{\u0019w9\u0014\u001c\u0007er\u001e64U\u001fD\u0018&\u0019qaez&\u0002[jUC\u0004KGIy}\u0005\u0000\u0000L\u0015\u007f\u0007\u001c\u0004\u0017v&\u0002\u000f\\&",
         "pHt\f\"\f$F.\u001aZ\r ])\u00126?v\u001fuHfh1F#E'\u000e5@7u",
         "'Baw ac_vx\u001eg4\tj&GB$a!{xoi\u0014cvGmD_xDYstg\\XaAS}XZq_i\u0015BZXBT]x\"OF \u007f%BoXyYWIw8I\\_@/@D\u001e*\u007f&c}Y&edg\"\u001fV\u007fYhDT+}W^E\u001cx`s>Tja\u001b.x}K*}'d~_\u001a'\u007fl'\u0014y~z\u007f\u007f%#x/:s\u0014e+zl\u0018",
         "T\u0016\f)\u007f=J\u000e_1F*\u001aYA1<\u0016F0Q\u0002\u001b~Z,h\u0018\u0005\u0000\u000b-\b\u0000\u001c*z\fC2z\u0016]%s\u0016\u0006w\u00060w*<rI-\u0003\u0007\u0003~j\f~>\u0000\rs\u000bp\u00059/}:w\u001f\t\u0015j\u0019O9\u0006r\u000f\nX\u0000\b(D:\b9'pVEU\u0012\u0016)|\u000fC\u0019\u0019\u0004[\u000ec[%%Q\u0016\b:/1\r\u00113",
         "\u0018&.4G\u001f\u0013+5h<\u000bO<+hP9\u0019ys3\u0007n\u0019,&pE\u0007\u001a%,k<WAqsd\r\u0011\u0012$%\u000f",
         "51\u0015\u0005\u001cr!2\t\nfp24;\u000e\u0002b2H\u000eXZm`7_\u0004\u0000f_",
         "PrG\u001ed/]4\\\u001a\u000f$\u0012 z\\E.\u000eNKmr\u0005xH\u0004zK&bK\\hf;]NE\u001de\u0001\u000eE|o\u007f\u0000fbdg?\u0006\u0000bt\u0012P8nN\u0003ZA\u001dc~Zp0\"Tqf\u0018j\u000bBHfety]ptsJ{]OTK^$[Pbyh\u0005\u000fIQ^i\u007fT<~\"`\"Eb\u0004Ed1[g;",
         "\u0010xL\u0006y2RfH|?n\\NY\u0019)yI]Q\u0000/c yW\u0016t~F}Q\u0002D:C4\b\u0017u|\u0010a^|",
         "1MkOQ#g\u00104D;,tX-DZ-435Ry7\u001d8\u0010B_94>\u0010Qb\u000e\nDioq\u000b!&\u001eUW\u0017 53\u000f\u0005\u0015\u0014?3A@\t%*\u0018qux\u0002\u0010\nzw\u0012b*\u001faY;\u0000\u0017\u000f\\vt \u0014\u0010\u0003i.$6:\u0006w\u0012&0\u001an{\u0003\u001e\t\u0015oQ&:\u001e=?G.2D)YC(&tm\\\nq3E+\u000f_'X",
         "][3v\u0001\u0013VV(*z\u0007\nA6*\u00165\\\u0004nqFb\\Q;2\u0003\u000b_X1)z",
         "Q9w\u001cfZ\u0007d(\u0017\fU\u0014,5Pw\u000fXJ2\u0013Jp@9(2MwbF\u0018\nQ}f<\"QWHaz/)WPcL\f\u0016lVHP\u0004\u0003]\u000fSE\u001704OSCs1Hhqg0*qOD{+4U}r_\u0010\u0007@A\u0001y\u000e\u000e`QIc9\brBwJ,.=RjZrlpWR05\ntQF\u0000",
         "'/N-\u0013\"%8\u0013v)))3G~@%\u0010=GnDCp.\u0012#I*)&\u001bt)",
         "[^D\u001ba\u0006\u000eTLD\u0007\fdBJA7\u0000\u0002FLU\u0007",
         "#4$\u0012\u0018bw:~\u0004`cs!y\f\fQ%c%V]\u0006b:s[\u001d`f<gk",
         "\n.3\u0011\u0016Q^ i\u0007nPZ;n\u000f\u0002b\fy2UP5K dX\u0013SO&phWV\u0006\u007feY\u0011\u0005S)\u000e",
         "\u0012\u00113\u0018\u00001F\u001fi\u000ex0B\u0004n\u0006\u0014\u0002\u0012E1\\DU@\u001bu\u000fG2D\bk\nx",
         "Gs\u0004\u0010|\u0004D2\u0017C\u0003\u0001Ub%ws\bC\u0000\u0015S?\u0014\u00041>oI\u0016\u0002\u00019O['\u001b\u000b>a35\u0012vWjm\u0000?~WJH\u001b:4\u0007xo<>\u0016:`` B*ZWY[\u0003\u0007\u0005mx\"\u0003w9ns\r\u0019\u000b\u001b\u00123/>\u000f\"\u0012J5+sYzx'\u001ds\u000eAI\n&v#*=\u001eH~\u0007Cd\u0016A)g",
         "F_7)A/\u0013U?v'/\u0014C^e@>IB8aF*yC9s\u0017)\u001fG?g'k\u0019Vn\u007f\\>\u0013^1\u0019",
         "bLj!SC6\fu1bY`Kg4\u000ek4\n<mY<qPmc\u001fZuVyS\u001e[g\u0007z5\u001a]s7{4\b\fpQ\u007f2\u001c<qPmc\u001fZuVyS",
         "\n.($\u0015\u0000\u000188'q\u0007Fd\u0003!M\u001844\u000fBN0Q\u0003?u\t\u00040\u0013~C.!4\u0005|E6>'q\u001c^\u0014\u001c\u00075\nC\u0016(\u0016\u001a\tr\u0001#:r{KJ$ #-u\u001b>U\u0014$UK8T1\u0000*7,05:E+8\u0017&\nZ\fX\fx\u0003k\u0010_\u00149\u0002'\u0001<86\u0001\u001bH\u0001[p-*\u000eR\u000e&F",
         "Ew^\u0002O\\\u001akR\n$T_vh\u0015{tY/m\"xkgzR%Jnun[\u0011x~xOT4VkMTo0gj\u001d\\PYHQiyL6FR\u001bt\u000e){m\u001cT\n\"yQ@+^.Jb\u007f\u007f\t0\u0019InmK\u001a\u001d\u000ejxq%@}^nj\u001aHXeH{%^H_wGhO\r\u0018a\n\u0017\u001eQBj5QG\u0003\u001cx\u0004\u0017\u0014VJ\u0013",
         "\u0006\tHucaD\u0017L\u000f%=J?]j3*_%]p^,Q\u001e\u0004r8(W\n46=a\u000e\u001f\u0005pn4Xt",
         "\u0001M\u0017u L\u0016OYfK\u0017\u0007II|'%S\u0004\u0012!rr\u0006RUd$\u001c\tQLeK\u001e\u001bIS {B\u001bW[\u001bu\b[\u0005Ir,\u0000RR)%1CZU@|9J\r5U|!B\u0017SQz5rSV\u0018# C\u0015\u0005MuK",
         "\u000eb\u000bsd\u0011\u00126\u000eh\u001fJ\r$\u0015rsxYiI,//\u000b K{t\u0011\u001c\"\u0005h\u001f",
         "8\u001bl^b>g\u000f\"\u0011\u001a0h\u000bw\t~1\tI}R\"78\u000f.\u0007t\\",
         "\u000e\u0016\u001dz_\u0002XKBq5\rK\u0003]cd\u0002!i]o\u0004R<M_mnS cZLt\u0007\n\u0015\u001aAv\u0011\bO\\pE\u0018(I}vL&]V\u001eOq:Z@r[L\u0005!\u001eKv\r5,SHJ\u000f\u0016\u001aA[;I+\u0007W]lnU'~EQR\u0015W\u0014^ePQ\u0002U[oH0ZK`\nI\u000f\r\u001f_lM\t\u0019/\u001ek[WVLGnH\u000fg\u0016A;\r\u0003VP\u0012n[h",
         "\u0015=*'\u001f6A3p1g7E(w9\u000b\u0005\u0013j+cXRT3}n\u001a4P5i^^1\u0019l|o\u0018bL:\u0017"
      };
      m = var6;
      String[] var7 = new String[64];
      var7[1] = "java/lang/Float";
      var7[2] = "java/lang/Void";
      var7[6] = "java/lang/Integer";
      var7[9] = "java/lang/Boolean";
      var7[23] = "java/lang/Double";
      var7[27] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FreeLook";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to rotate your 3rd person camera without rotating your player.";
   }
}
