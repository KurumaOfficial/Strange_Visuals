package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.world.LevelLoadingScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BucketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;

public class FreecamModule extends Module {
   private final MioType0571 m$$rYRj1GMOMFKNSPynFmrw5cyFvXVvEwLaMGSAwOBqPVtjHmdZExXsPK0o0d7WLMyFz4Mmm2bdHzZvxb9lkYgB3f937rZMZ6aQ2 = new MioType0571();
   private MioType0042 m$$1pfTem2phhjIN7urb3dzEFCcKPVO9pDWXhmezuocLr7746rltbO04RFFbX2JYxGEOdSfv67aoXjXZ4yoOayIj3b1kMMGEPnaw;
   private MioType0042 m$$C9JDZkPFDMvAVTtzO8MLFnKqKdkq9nAEKOkmZvVZJjYW5LxcPPR4lgfWdm9TUWuZsEBTHQKWZ8pQ1fUnCy4VFG0soPiA43w6a;
   private MioType0042 m$$za7HTMwkIKUAz9ZLPI6yNaR9dGDhMUE9EqRv8qNEcZGh3ptV8wUxYQzdCVMaoaQBOffdCd8kSf7K1rdayasjteRQcHY6FsFrk;
   public MioType0042 m$$7cKyvoks2GLOCdrH3cBGLk3j0iUraEbKNBNeWgsoPn3QQ2JllyqBF21bcqDuQl1NhBNxVnewPSuMuCHD3xbWId3jVNSPRabXH;
   private MioType0042 m$$BzkuWoe2QwxvTnIjiMSP9SDEakwg9XwMUQRbCpZ3BpBQzKzjHKy5lpFpKRW7xVujwvt4Z2rgRjTsaCdUHNfbX9E9g608kwilz;
   private MioType0042 m$$q2WTu0b4xi8pZlzr385UzFeuk1jMIhjo04cEbOg2ihJhU9wcEGR1bJnptvqiYrZLyluhXrFDXh0OS82SInP9lWe2K1u5ejJNo;
   private MioType0042 m$$cFf08wJMVFdO4XcbshEEX43NUqUx9lKC69qPluSFhCSPmvY9RagH02vBihDLAD0OOXXvmPMqZ9nULNwWYrgg20gspAz8Axy6R;
   private MioType0042 m$$QjrgUx0q1k0JqvP13eqNMGSJ6yHA93U8XLC8318nWGbZqClhac8pl9TSQCCFUhvtMcqYe5jvhQBA8sCHqjGNLV9i4ZorcU4Zf;
   private MioType0042 m$$7UbtFbbFt3NmKXVHJDWRypSZITWfkR2L35uaaOw8gV4G1jNdbbyz5MzZZrv146LvPTWWyTb6HtzaLCMlNbyNlZWtNn340tSXb;
   private MioType0042 m$$BPdM1iv4iRRT0XIKCLynFBQ3LYTleQNBreoSNIvOuwP4QFCBJRFh0U1rHzcoQdQg83NjazIF2cMAJr51lv5Y4fEaY5V9yaHE6;
   public Vec3d m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
   public Vec3d m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx;
   private float[] m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF;
   public float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   public float m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1;
   public float m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   public float m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s;
   private final MioType0150 m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii;
   private final MioType0150 m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;

   public FreecamModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      FreecamModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF = null;
      int var2 = 1073741824;
      this.m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii = new MioType0150(2.0F, true);
      int var3 = 1073741824;
      this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f = new MioType0150(2.0F, true);
      MioType0042 var10000 = this.m$$1pfTem2phhjIN7urb3dzEFCcKPVO9pDWXhmezuocLr7746rltbO04RFFbX2JYxGEOdSfv67aoXjXZ4yoOayIj3b1kMMGEPnaw;
      Runnable var5 = () -> {
         MioType0150 var10000x = this.m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii;
         MioType0042 var1x = this.m$$1pfTem2phhjIN7urb3dzEFCcKPVO9pDWXhmezuocLr7746rltbO04RFFbX2JYxGEOdSfv67aoXjXZ4yoOayIj3b1kMMGEPnaw;
         Float var2x = (Float)var1x.getValue();
         float var10001 = var2x;
         int var5x = 329914885;
         float var4x = var10001;
         MioType0150 var3x = var10000x;
         var3x.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4x, var5x);
      };
      MioType0042 var4 = var10000;
      var4.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5);
      var10000 = this.m$$C9JDZkPFDMvAVTtzO8MLFnKqKdkq9nAEKOkmZvVZJjYW5LxcPPR4lgfWdm9TUWuZsEBTHQKWZ8pQ1fUnCy4VFG0soPiA43w6a;
      Runnable var7 = () -> {
         MioType0150 var10000x = this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;
         MioType0042 var1x = this.m$$C9JDZkPFDMvAVTtzO8MLFnKqKdkq9nAEKOkmZvVZJjYW5LxcPPR4lgfWdm9TUWuZsEBTHQKWZ8pQ1fUnCy4VFG0soPiA43w6a;
         Float var2x = (Float)var1x.getValue();
         float var10001 = var2x;
         int var5x = 329914885;
         float var4x = var10001;
         MioType0150 var3x = var10000x;
         var3x.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var4x, var5x);
      };
      MioType0042 var6 = var10000;
      var6.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7);
      int var9 = -1541090080;
      MioType0042 var8 = this.m$$1pfTem2phhjIN7urb3dzEFCcKPVO9pDWXhmezuocLr7746rltbO04RFFbX2JYxGEOdSfv67aoXjXZ4yoOayIj3b1kMMGEPnaw;
      var8.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var9);
      int var11 = -1541090080;
      MioType0042 var10 = this.m$$C9JDZkPFDMvAVTtzO8MLFnKqKdkq9nAEKOkmZvVZJjYW5LxcPPR4lgfWdm9TUWuZsEBTHQKWZ8pQ1fUnCy4VFG0soPiA43w6a;
      var10.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var11);
   }

   @Override
   public void onEnable() {
      MioType0150 var10000 = this.m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii;
      MioType0042 var4 = this.m$$1pfTem2phhjIN7urb3dzEFCcKPVO9pDWXhmezuocLr7746rltbO04RFFbX2JYxGEOdSfv67aoXjXZ4yoOayIj3b1kMMGEPnaw;
      Float var5 = (Float)var4.getValue();
      float var10001 = var5;
      int var8 = 329914885;
      float var7 = var10001;
      MioType0150 var6 = var10000;
      var6.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var7, var8);
      var10000 = this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;
      MioType0042 var9 = this.m$$C9JDZkPFDMvAVTtzO8MLFnKqKdkq9nAEKOkmZvVZJjYW5LxcPPR4lgfWdm9TUWuZsEBTHQKWZ8pQ1fUnCy4VFG0soPiA43w6a;
      Float var10 = (Float)var9.getValue();
      var10001 = var10;
      int var13 = 329914885;
      float var12 = var10001;
      MioType0150 var11 = var10000;
      var11.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var12, var13);
      FreecamModule var14 = this;
      if (var14.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         FreecamModule var15 = this;
         var15.disable();
      } else {
         int var17 = 1424905191;
         FreecamModule var16 = this;
         MioType0585.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var16, var17);
         MioType1470 var18 = new MioType1470(m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input);
         var18.reset();
         GameRenderer var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
         Camera var20 = var19.getCamera();
         this.m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = var20.getCameraPos();
         float[] var40 = new float[2];
         ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var40[0] = ((Entity)var21).getYaw();
         ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var40[1] = ((Entity)var22).getPitch();
         this.m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF = var40;
         this.m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = this.m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF[0];
         this.m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = this.m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF[1];
         Vec3d var23 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
         float var1 = (float)var23.getY();
         MioType0042 var24 = this.m$$QjrgUx0q1k0JqvP13eqNMGSJ6yHA93U8XLC8318nWGbZqClhac8pl9TSQCCFUhvtMcqYe5jvhQBA8sCHqjGNLV9i4ZorcU4Zf;
         Float var25 = (Float)var24.getValue();
         float var2 = var25;
         MioType0042 var26 = this.m$$BPdM1iv4iRRT0XIKCLynFBQ3LYTleQNBreoSNIvOuwP4QFCBJRFh0U1rHzcoQdQg83NjazIF2cMAJr51lv5Y4fEaY5V9yaHE6;
         Float var27 = (Float)var26.getValue();
         float var3 = var27;
         if (var3 < var2) {
            var3 = var2;
            MioType0042 var28 = this.m$$BPdM1iv4iRRT0XIKCLynFBQ3LYTleQNBreoSNIvOuwP4QFCBJRFh0U1rHzcoQdQg83NjazIF2cMAJr51lv5Y4fEaY5V9yaHE6;
            Float var29 = (Float)var28.getValue();
            var2 = var29;
         }

         MioType0042 var30 = this.m$$cFf08wJMVFdO4XcbshEEX43NUqUx9lKC69qPluSFhCSPmvY9RagH02vBihDLAD0OOXXvmPMqZ9nULNwWYrgg20gspAz8Axy6R;
         Boolean var31 = (Boolean)var30.getValue();
         if (var31 && (var1 > var3 || var1 < var2)) {
            Vec3d var10002 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
            Axis var10003 = Axis.Y;
            MioType0042 var32 = this.m$$7UbtFbbFt3NmKXVHJDWRypSZITWfkR2L35uaaOw8gV4G1jNdbbyz5MzZZrv146LvPTWWyTb6HtzaLCMlNbyNlZWtNn340tSXb;
            Float var33 = (Float)var32.getValue();
            double var36 = var33.floatValue();
            Axis var35 = var10003;
            Vec3d var34 = var10002;
            this.m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = var34.withAxis(
               var35, var36
            );
         }
      }
   }

   @Override
   public void onDisable() {
      FreecamModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         float var3 = this.m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF[0];
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((Entity)var2).setYaw(var3);
         float var5 = this.m$$CCeS75ITXDqsJwyZs3pnk7MUsIXINK3dejiHM6c0vtpMMibnCDFwq1jMbDopZTaQ0kGOANtrRVPaYa2TwmhN9MKa0mC43dseF[1];
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((Entity)var4).setPitch(var5);
         int var7 = 423517604;
         FreecamModule var6 = this;
         MioType0585.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7);
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MioType0150 var2 = this.m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii;
      var2.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      MioType0150 var3 = this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;
      var3.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      Perspective var4 = Perspective.FIRST_PERSON;
      GameOptions var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      var3.setPerspective(var4);
      this.m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
      float var10000 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
      MioType0571 var10001 = this.m$$rYRj1GMOMFKNSPynFmrw5cyFvXVvEwLaMGSAwOBqPVtjHmdZExXsPK0o0d7WLMyFz4Mmm2bdHzZvxb9lkYgB3f937rZMZ6aQ2;
      MioType0150 var5 = this.m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii;
      double var8 = var5.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
      MioType0571 var7 = var10001;
      float var6 = var10000;
      double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
      double var10002 = var2[0];
      double var15 = var2[1];
      double var13 = 0.0;
      double var11 = var10002;
      Vec3d var10 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
      this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = var10.add(var11, var13, var15);
      KeyBinding var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.jumpKey;
      if (var17.isPressed()) {
         Vec3d var36 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
         MioType0150 var18 = this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;
         double var10003 = var18.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
         double var24 = 0.0;
         double var22 = var10003;
         double var20 = 0.0;
         Vec3d var19 = var36;
         this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = var19.add(var20, var22, var24);
      }

      KeyBinding var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.sneakKey;
      if (var26.isPressed()) {
         Vec3d var37 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw;
         MioType0150 var27 = this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;
         double var38 = var27.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
         double var33 = 0.0;
         double var31 = var38;
         double var29 = 0.0;
         Vec3d var28 = var37;
         this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw = var28.subtract(var29, var31, var33);
      }

      MioType0571 var35 = this.m$$rYRj1GMOMFKNSPynFmrw5cyFvXVvEwLaMGSAwOBqPVtjHmdZExXsPK0o0d7WLMyFz4Mmm2bdHzZvxb9lkYgB3f937rZMZ6aQ2;
      var35.tick();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1717 var1) {
      MioType0042 var2 = this.m$$za7HTMwkIKUAz9ZLPI6yNaR9dGDhMUE9EqRv8qNEcZGh3ptV8wUxYQzdCVMaoaQBOffdCd8kSf7K1rdayasjteRQcHY6FsFrk;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         MioType0150 var10001 = this.m$$Duq7SdU8JSHae0ur4DA2pW7lk6ockIhSpyn8oIjAT3trNQo8hmTWe90XGNXCVa62Hyu5hPQrY0Aa1F5f844AooVflNBpWanii;
         MioType1717 var4 = var1;
         float var10002 = (float)var4.m$$IvBg8JxGuLNL7PLoTOoBarkJv7bH8AOExIPfWM8O6fG8WqXJ0pFTUziZ7kbuU2mBtLUOs0ktGYM2kKgaYmmTQSoL9Mbtn6b8M();
         int var6 = -661211107;
         MioType0042 var5 = this.m$$1pfTem2phhjIN7urb3dzEFCcKPVO9pDWXhmezuocLr7746rltbO04RFFbX2JYxGEOdSfv67aoXjXZ4yoOayIj3b1kMMGEPnaw;
         Float var7 = (Float)var5.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var6);
         float var11 = var7;
         float var10 = var10002;
         MioType0150 var9 = var10001;
         FreecamModule var8 = this;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10, var11);
         var10001 = this.m$$XU1KRsB7l3XYSGTH819vE7DVvwtgzyKKy88Rqo7CgkdFT20HqWbD4nljMlNTQkk98710D52l3gUzqfS4dCOEhimwwxYR5RQ1f;
         MioType1717 var12 = var1;
         var10002 = (float)var12.m$$IvBg8JxGuLNL7PLoTOoBarkJv7bH8AOExIPfWM8O6fG8WqXJ0pFTUziZ7kbuU2mBtLUOs0ktGYM2kKgaYmmTQSoL9Mbtn6b8M();
         int var14 = -661211107;
         MioType0042 var13 = this.m$$C9JDZkPFDMvAVTtzO8MLFnKqKdkq9nAEKOkmZvVZJjYW5LxcPPR4lgfWdm9TUWuZsEBTHQKWZ8pQ1fUnCy4VFG0soPiA43w6a;
         Float var15 = (Float)var13.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var14);
         float var19 = var15;
         float var18 = var10002;
         MioType0150 var17 = var10001;
         FreecamModule var16 = this;
         var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18, var19);
         MioType1717 var20 = var1;
         var20.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1544.MioType1546 var1) {
      MioType1544.MioType1546 var2 = var1;
      if (var2.m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() instanceof LevelLoadingScreen) {
         FreecamModule var3 = this;
         var3.disable();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1470.MioType1471 var1) {
      MioType1470.MioType1471 var2 = var1;
      var2.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 1000)
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      ClientPlayerInteractionManager var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      boolean var2 = var3.isBreakingBlock();
      MioType0515 var4 = var1;
      if (var4.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         MioType0042 var5 = this.m$$BzkuWoe2QwxvTnIjiMSP9SDEakwg9XwMUQRbCpZ3BpBQzKzjHKy5lpFpKRW7xVujwvt4Z2rgRjTsaCdUHNfbX9E9g608kwilz;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6 && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget != null) {
            int var7 = -1555323580;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var7) && !var2) {
               MioType0042 var8 = this.m$$q2WTu0b4xi8pZlzr385UzFeuk1jMIhjo04cEbOg2ihJhU9wcEGR1bJnptvqiYrZLyluhXrFDXh0OS82SInP9lWe2K1u5ejJNo;
               Boolean var9 = (Boolean)var8.getValue();
               if (!var9) {
                  return;
               }
            }

            HitResult var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
            Vec3d var10001 = var10.getPos();
            int var12 = 628622988;
            Vec3d var11 = var10001;
            float[] var14 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var11, var12);
            MioType0515 var13 = var1;
            var13.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var14);
            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0469 var1) {
      ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      MioType0469 var4 = var1;
      Hand var6 = var4.m$$X4UpAb95DurnYEQkkcNqzlpFdHkqRDhnqteNG8fmwvyi8NrlsQX3no233WascyfF4Rccs9Otp07m00PySCNbFV2ljpdEJw91k();
      ClientPlayerEntity var5 = var10000;
      ItemStack var7 = ((LivingEntity)var5).getStackInHand(var6);
      boolean var2 = var7.getItem() instanceof BucketItem;
      if (!var2) {
         MioType0042 var8 = this.m$$BzkuWoe2QwxvTnIjiMSP9SDEakwg9XwMUQRbCpZ3BpBQzKzjHKy5lpFpKRW7xVujwvt4Z2rgRjTsaCdUHNfbX9E9g608kwilz;
         Boolean var9 = (Boolean)var8.getValue();
         if (!var9) {
            return;
         }

         int var10 = -1555323580;
         if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var10)) {
            return;
         }
      }

      MioType0469 var11 = var1;
      BlockHitResult var12 = var11.m$$0IWdHM3rl1ZRrz4Sluc6xh8tG1zAMoz2WWE2350AvnwIh9pclpOl3Y0A2Gqdh8Sh942BI8fG7Bs6Sr73pAOE6An7yB7L5eNpF();
      Vec3d var33 = ((HitResult)var12).getPos();
      int var14 = 628622988;
      Vec3d var13 = var33;
      float[] var3 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var13, var14);
      int var15 = -794544040;
      if (MioType0626.m$$MmsdzkeANpTLf3d4MAJeGbKs1wUp1oulizaBBbFT7OXpvyKrEW3Nebjw8OYqaGuJd37pv5MdqMBlbca6HIRsgELsnpAze3yUq(var15)) {
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var34 = ((Entity)var16).getX();
         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var17).getY();
         ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var18).getZ();
         float var10003 = var3[0];
         float var10004 = var3[1];
         int var20 = 1622884010;
         MioType1463 var19 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         boolean var29 = var19.m$$xLGpGBZHwZEo8jRqVEOfOAfezKXdcDNnijLDZkmeygc3w9SPQIUdOGrH2W0vLmaHBYxEAdRkImn2R3kqYnElU91B4pmEPrJnf(var20);
         float var28 = var10004;
         float var27 = var10003;
         double var25 = var10002;
         double var23 = var10001;
         double var21 = var34;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var21, var23, var25, var27, var28, var29
         );
      } else {
         short var32 = 1000;
         float[] var31 = var3;
         MioType0626 var30 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
         var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32);
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0539 var1) {
      MioType0042 var2 = this.m$$BzkuWoe2QwxvTnIjiMSP9SDEakwg9XwMUQRbCpZ3BpBQzKzjHKy5lpFpKRW7xVujwvt4Z2rgRjTsaCdUHNfbX9E9g608kwilz;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3 && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget != null) {
         MioType0042 var4 = this.m$$q2WTu0b4xi8pZlzr385UzFeuk1jMIhjo04cEbOg2ihJhU9wcEGR1bJnptvqiYrZLyluhXrFDXh0OS82SInP9lWe2K1u5ejJNo;
         Boolean var5 = (Boolean)var4.getValue();
         if (!var5) {
            HitResult var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
            Vec3d var10001 = var6.getPos();
            int var8 = 628622988;
            Vec3d var7 = var10001;
            float[] var10 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
            MioType0539 var9 = var1;
            var9.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var10);
            return;
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var2 = var1;
      if (var2.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof DisconnectS2CPacket) {
         FreecamModule var3 = this;
         var3.disable();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1567 var1) {
      MioType1567 var2 = var1;
      double var10001 = var2.m$$bdHQexGQgJSu8vgWVt2u2ZlIBWnqNlOvf2WIgLzEAaE8jLA5ZfMrvR0yeBStdTOmmnPuVVmNptbgsMiZ76Ea18O3RX03gcBde();
      long var3 = 4594572340058128384L;
      var10001 *= 0.15F;
      MioType1567 var5 = var1;
      double var10002 = var5.m$$zKMvlkT3EVdMYdMu0QcZUCWAH0tt0bRKkzieZKrTFZVRlld5dwxhV83GgGNxyT2atQm9S2VWo8yLW2VW7Yzq1y5QE5DUpDSI6();
      long var6 = 4594572340058128384L;
      var10002 *= 0.15F;
      int var13 = 1139121344;
      double var11 = var10002;
      double var9 = var10001;
      FreecamModule var8 = this;
      var8.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var9, var11, var13);
      MioType1567 var14 = var1;
      var14.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0776 var1) {
      MinecraftClient var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      RenderTickCounter var10000 = var3.getRenderTickCounter();
      boolean var5 = true;
      RenderTickCounter var4 = var10000;
      float var2 = var4.getTickProgress(var5);
      int var8 = 1115824793;
      float var7 = var2;
      FreecamModule var6 = this;
      double var10003 = var6.m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(var7, var8);
      int var11 = 1251266706;
      float var10 = var2;
      FreecamModule var9 = this;
      double var10004 = var9.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var10, var11);
      int var14 = 292926688;
      float var13 = var2;
      FreecamModule var12 = this;
      Vec3d var16 = new Vec3d(
         var10003, var10004, var12.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var13, var14)
      );
      MioType0776 var15 = var1;
      var15.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var16);
      MioType0776 var17 = var1;
      var17.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0150 var1, float var2, float var3) {
      MioType0150 var6 = var1;
      float var4 = var6.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD();
      float var7 = var2;
      float var10000 = Math.signum(var7);
      int var8 = 1036831949;
      float var5 = var10000 * 0.1F * var4;
      float var10001 = var4 + var5;
      float var11 = var3;
      float var10 = 0.0F;
      float var9 = var10001;
      float var13 = MathHelper.clamp(var9, var10, var11);
      MioType0150 var12 = var1;
      var12.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var13);
   }

   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(double var1, double var3, int var5) {
      this.m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
      this.m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
      this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = (float)(
         this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q + var1
      );
      this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = (float)(
         this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB + var3
      );
      float var10002 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var8 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var7 = var10002;
      float var6 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
      this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = MathHelper.clamp(var6, var7, var8);
   }

   public double m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(float var1, int var2) {
      double var10000 = var1;
      double var7 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw.x;
      double var5 = this.m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx.x;
      double var3 = var10000;
      return MathHelper.lerp(var3, var5, var7);
   }

   public double m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(float var1, int var2) {
      double var10000 = var1;
      double var7 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw.y;
      double var5 = this.m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx.y;
      double var3 = var10000;
      return MathHelper.lerp(var3, var5, var7);
   }

   public double m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(float var1, int var2) {
      double var10000 = var1;
      double var7 = this.m$$c5g8nV7ABqpH7THqQBZtfGLIZCljlCom0n3BsdOmuQQXXe1FXBHIxMqBnFPOWXUbzai8znhn9zwbHZDTvuiipnrz8qIQAxLOw.z;
      double var5 = this.m$$RElKcvjQU3Zs3JXgaPS6G7p2CzoeOLRVg59TDoYswC0hZ6Di5TIaBHWswoMqBc1GF3wYs6O1vQim2AEtBOFVOn0sF54cVsLgx.z;
      double var3 = var10000;
      return MathHelper.lerp(var3, var5, var7);
   }

   public double m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(float var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen != null) {
         return this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
      }

      float var5 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
      float var4 = this.m$$zhbSYawxR1cVffGGEYoRQxb9zNs7JfdWkwO5skQ5liXcmWNTCBt20HZjNF00FMKNvygrMnSf1uc1ajiMLrFDMBqu5UQF3J9l1;
      float var3 = var1;
      return MathHelper.lerp(var3, var4, var5);
   }

   public double m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(float var1, int var2) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen != null) {
         return this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
      }

      float var5 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
      float var4 = this.m$$sWUj5TSVSqkKFPkObNbQPNZRIL1IrFbhgVYnh8lerQxqCCKuy9l5TF0H63h2aYK3wcQXjvM0VbIqK3aXphIKKW3RhCtLPxp5s;
      float var3 = var1;
      return MathHelper.lerp(var3, var4, var5);
   }

   public boolean m$$pY58YTwIKYGo2KtkkpCnb1PHNNomBYPcVgraPkKaiS6PV4W7366NJSGNMGIHAw10RIZ6MVPfeE82AzX7o3NZVnIOYNQC9mgCs(int var1) {
      FreecamModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$7cKyvoks2GLOCdrH3cBGLk3j0iUraEbKNBNeWgsoPn3QQ2JllyqBF21bcqDuQl1NhBNxVnewPSuMuCHD3xbWId3jVNSPRabXH;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Freecam";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows your camera to fly through walls.";
   }
}
