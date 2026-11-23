package me.mioclient;

import java.awt.Color;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.debug.DebugHudEntries;
import net.minecraft.client.gui.hud.debug.DebugHudProfile;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec2f;

public class CrosshairModule extends Module {
   private MioType0042 m$$NSRwLCqfzm8HQ1ny4kDkWNysbyruBy7zCY9tebSQEkaNqjQ107o7esoUsuo32heg2JGm6fJjGtkTckHpz12JJtzqUrtUbKFzD;
   public MioType0042 m$$FRkVBUj8gzqirBihqQS47yupg2xlU9Iuu2gyr408RiLvoarNTa5v6zkzJa0iONOL4GVuYcctAOuDitNEX447urf5N18dTxkxK;
   public MioType0042 m$$1sUeD98UnMebjUCqwryDXP7Wub3gHYmHP7Ud52wHcWqS39csqcagh30IGv62M0V8xwRIMN9jzZDkrNzoZuSVrZ09d3Wbolf9f;
   private MioType0042 m$$lblhXHkGmNA9pUOtkm3Bm9wgmoL7BLb0Z9NBSrvnieRChKQ4C2zVDImf17GXlyUedLQmdcOop7X8rirYjLi2L5gjkqOnsNHMS;
   private MioType0042 m$$h6fAyfClQpRGokIMlSW84U4NzPwBfIP9Umh2WidSa6WYPSmPKi4HUPx8WyE2GrAcxFI9st86SInoczXiuyAns8fL5b9XLNqLT;
   private MioType0042 m$$xMyyfSvuRpt2IrmIyN30unvC8bDJW3GQkTVZcJiMKNHZH3KVKC13b8zm9aIGjvFq15YjqM8f7kJtqO6WbbayhykXakbc4SLkY;
   private MioType0042 m$$e4H7lfyvYnEFfvl9s3mqpUwZ0RTPoXi9ioHUVE8Nd0eJwb9wdyS7TohZO8eSMbIs4QCjOS58gRK8UQSp2x0ZQ3yUzVmm9tU7r;
   private MioType0042 m$$EtE1JtbPulWp41nOHPdwbPlpLZ3evuBvqj5EeaOCVLvVqnl9LlX7kiZv1w6zpwqlFZAVjcxrqT73ALiHnVPqvJSrCHlUxR5km;
   private MioType0042 m$$1J7bv5LZREHZXDrI4shIjpBWGq1W299mOUBud0eeW5IiCoLV1PJFH3AwI4of1IOU0NM9ZVwMBO6V2JOYjkPL71eOLFFLjdgfq;
   private MioType0042 m$$XAh5Y8Um5IEYPYIb6125RH1ZeSn3MNUTB6LGi7yKZJmODWCP5S1ri2qFjnWKNVC39WbxGm3LefT7rnGJ606hbjWSgvsDIuH6X;
   private MioType0042 m$$yDXbAP39RlTaKah1APTpwRZlpzuoR20v8RH13iAulG79sEjrJNPjNsZ2ntep7R7vekpUkcHWwpfuOBKYnkOkvY9T97DyQXPM9;
   private MioType0042 m$$7lCcxrurAUGBptJGw78nItmDzbM8Uty8t0y1BzlKAf49NCXSrEJv5eKtGtaBFlOGYtK6YEpMxt7gw7irdcES5hOgVmaqBZ1EE;
   private final MioType1557 m$$qABuzwUVF9ZxM5GUTVpPuQT0lbqPBKDfpolYMEQvmHIW9UPBI52K4Gw0fYIdZ2510KxAOab46AIkiOkExvZwhWmJBUYLYS3Lq;
   private static int protectionSeed = 204862059;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public CrosshairModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      CrosshairModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var2 = 1073741824;
      this.m$$qABuzwUVF9ZxM5GUTVpPuQT0lbqPBKDfpolYMEQvmHIW9UPBI52K4Gw0fYIdZ2510KxAOab46AIkiOkExvZwhWmJBUYLYS3Lq = new MioType1557(2.0F, true);
      MioType0042 var10000 = this.m$$h6fAyfClQpRGokIMlSW84U4NzPwBfIP9Umh2WidSa6WYPSmPKi4HUPx8WyE2GrAcxFI9st86SInoczXiuyAns8fL5b9XLNqLT;
      String var10001 = recoveredText$2();
      MioEnum0731 var5 = MioEnum0731.MIN;
      String var4 = var10001;
      MioType0042 var3 = var10000;
      var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      var10000 = this.m$$lblhXHkGmNA9pUOtkm3Bm9wgmoL7BLb0Z9NBSrvnieRChKQ4C2zVDImf17GXlyUedLQmdcOop7X8rirYjLi2L5gjkqOnsNHMS;
      var10001 = recoveredText$2();
      MioEnum0731 var8 = MioEnum0731.MIN;
      String var7 = var10001;
      MioType0042 var6 = var10000;
      var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
      var10000 = this.m$$xMyyfSvuRpt2IrmIyN30unvC8bDJW3GQkTVZcJiMKNHZH3KVKC13b8zm9aIGjvFq15YjqM8f7kJtqO6WbbayhykXakbc4SLkY;
      var10001 = recoveredText$2();
      MioEnum0731 var11 = MioEnum0731.MIN;
      String var10 = var10001;
      MioType0042 var9 = var10000;
      var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11);
      int var14 = 11325847;
      boolean var13 = false;
      CrosshairModule var12 = this;
      var12.setDrawn(var13, var14);
   }

   public boolean m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(int var1) {
      MioType0042 var2 = this.m$$NSRwLCqfzm8HQ1ny4kDkWNysbyruBy7zCY9tebSQEkaNqjQ107o7esoUsuo32heg2JGm6fJjGtkTckHpz12JJtzqUrtUbKFzD;
      return var2.getValue() == CrosshairModule.MioEnum1287.CUSTOM;
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1643.MioType1644 var1) {
      Identifier var7 = DebugHudEntries.THREE_DIMENSIONAL_CROSSHAIR;
      DebugHudProfile var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.debugHudEntryList;
      boolean var2 = var6.isEntryVisible(var7);
      CrosshairModule var8 = this;
      if (!var8.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var10 = -2012809567;
         CrosshairModule var9 = this;
         if (var9.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var10)
            && !m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.hudHidden
            && !var2) {
            GameRenderer var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
            Camera var12 = var11.getCamera();
            if (var12.isThirdPerson()) {
               MioType0042 var13 = this.m$$FRkVBUj8gzqirBihqQS47yupg2xlU9Iuu2gyr408RiLvoarNTa5v6zkzJa0iONOL4GVuYcctAOuDitNEX447urf5N18dTxkxK;
               Boolean var14 = (Boolean)var13.getValue();
               if (!var14) {
                  return;
               }
            }

            MioType0042 var15 = this.m$$e4H7lfyvYnEFfvl9s3mqpUwZ0RTPoXi9ioHUVE8Nd0eJwb9wdyS7TohZO8eSMbIs4QCjOS58gRK8UQSp2x0ZQ3yUzVmm9tU7r;
            Integer var16 = (Integer)var15.getValue();
            float var3 = var16.intValue();
            int var18 = -1955929507;
            MioType0042 var17 = this.m$$h6fAyfClQpRGokIMlSW84U4NzPwBfIP9Umh2WidSa6WYPSmPKi4HUPx8WyE2GrAcxFI9st86SInoczXiuyAns8fL5b9XLNqLT;
            if (!var17.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var18)) {
               MioType1557 var10000;
               boolean var10001;
               label32: {
                  var10000 = this.m$$qABuzwUVF9ZxM5GUTVpPuQT0lbqPBKDfpolYMEQvmHIW9UPBI52K4Gw0fYIdZ2510KxAOab46AIkiOkExvZwhWmJBUYLYS3Lq;
                  Vec2f var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.movementVector;
                  if (!(var19.lengthSquared() > 0.0F)) {
                     PlayerInput var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
                     if (!var20.jump()) {
                        var10001 = false;
                        break label32;
                     }
                  }

                  var10001 = true;
               }

               int var23 = 612736200;
               boolean var22 = var10001;
               MioType1557 var21 = var10000;
               var21.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var22, var23);
               MioType0042 var24 = this.m$$h6fAyfClQpRGokIMlSW84U4NzPwBfIP9Umh2WidSa6WYPSmPKi4HUPx8WyE2GrAcxFI9st86SInoczXiuyAns8fL5b9XLNqLT;
               Float var25 = (Float)var24.getValue();
               float var84 = var25;
               MioType1557 var26 = this.m$$qABuzwUVF9ZxM5GUTVpPuQT0lbqPBKDfpolYMEQvmHIW9UPBI52K4Gw0fYIdZ2510KxAOab46AIkiOkExvZwhWmJBUYLYS3Lq;
               var3 += var84 * var26.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
            }

            MinecraftClient var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Window var28 = var27.getWindow();
            float var4 = var28.getScaleFactor();
            MioType1643.MioType1644 var29 = var1;
            MatrixStack var30 = var29.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var30.push();
            MioType1643.MioType1644 var31 = var1;
            MatrixStack var83 = var31.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            int var32 = 1065353216;
            float var85 = 1.0F / var4;
            int var33 = 1065353216;
            float var10002 = 1.0F / var4;
            int var34 = 1065353216;
            float var38 = 1.0F / var4;
            float var37 = var10002;
            float var36 = var85;
            MatrixStack var35 = var83;
            var35.scale(var36, var37, var38);
            int var40 = -1955929507;
            MioType0042 var39 = this.m$$lblhXHkGmNA9pUOtkm3Bm9wgmoL7BLb0Z9NBSrvnieRChKQ4C2zVDImf17GXlyUedLQmdcOop7X8rirYjLi2L5gjkqOnsNHMS;
            if (!var39.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var40)) {
               MioType1643.MioType1644 var41 = var1;
               MatrixStack var5 = var41.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               MatrixStack var42 = var5;
               var42.push();
               MioType0042 var43 = this.m$$lblhXHkGmNA9pUOtkm3Bm9wgmoL7BLb0Z9NBSrvnieRChKQ4C2zVDImf17GXlyUedLQmdcOop7X8rirYjLi2L5gjkqOnsNHMS;
               Integer var44 = (Integer)var43.getValue();
               var85 = var44.intValue();
               MioType0042 var45 = this.m$$lblhXHkGmNA9pUOtkm3Bm9wgmoL7BLb0Z9NBSrvnieRChKQ4C2zVDImf17GXlyUedLQmdcOop7X8rirYjLi2L5gjkqOnsNHMS;
               Integer var46 = (Integer)var45.getValue();
               var10002 = var46.intValue();
               float var50 = 0.0F;
               float var49 = var10002;
               float var48 = var85;
               MatrixStack var47 = var5;
               var47.translate(var48, var49, var50);
               MioType1643.MioType1644 var51 = var1;
               MatrixStack var87 = var51.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               MioType0042 var52 = this.m$$xMyyfSvuRpt2IrmIyN30unvC8bDJW3GQkTVZcJiMKNHZH3KVKC13b8zm9aIGjvFq15YjqM8f7kJtqO6WbbayhykXakbc4SLkY;
               Integer var53 = (Integer)var52.getValue();
               var10002 = var53.intValue();
               MioType0042 var54 = this.m$$EtE1JtbPulWp41nOHPdwbPlpLZ3evuBvqj5EeaOCVLvVqnl9LlX7kiZv1w6zpwqlFZAVjcxrqT73ALiHnVPqvJSrCHlUxR5km;
               Integer var55 = (Integer)var54.getValue();
               float var10003 = var55.intValue();
               int var56 = 1073741824;
               var10003 /= 2.0F;
               MioType0042 var57 = this.m$$7lCcxrurAUGBptJGw78nItmDzbM8Uty8t0y1BzlKAf49NCXSrEJv5eKtGtaBFlOGYtK6YEpMxt7gw7irdcES5hOgVmaqBZ1EE;
               Color var10005 = (Color)var57.getValue();
               int var58 = 1048576000;
               var10005 = MioType1030.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10005, 0.25F);
               int var65 = 884920291;
               Color var64 = var10005;
               float var63 = var3;
               float var62 = var10003;
               float var61 = var10002;
               MatrixStack var60 = var87;
               CrosshairModule var59 = this;
               var59.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  var60, var61, var62, var63, var64, var65
               );
               MatrixStack var66 = var5;
               var66.pop();
            }

            MioType1643.MioType1644 var67 = var1;
            MatrixStack var88 = var67.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            MioType0042 var68 = this.m$$xMyyfSvuRpt2IrmIyN30unvC8bDJW3GQkTVZcJiMKNHZH3KVKC13b8zm9aIGjvFq15YjqM8f7kJtqO6WbbayhykXakbc4SLkY;
            Integer var69 = (Integer)var68.getValue();
            var10002 = var69.intValue();
            MioType0042 var70 = this.m$$EtE1JtbPulWp41nOHPdwbPlpLZ3evuBvqj5EeaOCVLvVqnl9LlX7kiZv1w6zpwqlFZAVjcxrqT73ALiHnVPqvJSrCHlUxR5km;
            Integer var71 = (Integer)var70.getValue();
            float var93 = var71.intValue();
            int var72 = 1073741824;
            var93 /= 2.0F;
            MioType0042 var73 = this.m$$7lCcxrurAUGBptJGw78nItmDzbM8Uty8t0y1BzlKAf49NCXSrEJv5eKtGtaBFlOGYtK6YEpMxt7gw7irdcES5hOgVmaqBZ1EE;
            Color var96 = (Color)var73.getValue();
            int var80 = 884920291;
            Color var79 = var96;
            float var78 = var3;
            float var77 = var93;
            float var76 = var10002;
            MatrixStack var75 = var88;
            CrosshairModule var74 = this;
            var74.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var75, var76, var77, var78, var79, var80);
            MioType1643.MioType1644 var81 = var1;
            MatrixStack var82 = var81.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
            var82.pop();
            return;
         }
      }
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      MatrixStack var1, float var2, float var3, float var4, Color var5, int var6
   ) {
      MinecraftClient var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var10 = var9.getWindow();
      int var7 = var10.getWidth() / (308164586 - (-204862060 | var6) ^ var6 >>> 1);
      MinecraftClient var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Window var12 = var11.getWindow();
      int var8 = var12.getHeight() / (308164586 - (-204862060 | var6) ^ var6 >>> 1);
      double var13 = var3;
      if (Math.ceil(var13) - var3 != 0.0) {
         int var15 = (
               (((-933585128 ^ protectionSeed + var6) >>> 7 | (-933585128 ^ protectionSeed + var6) << 25) ^ var6) >>> 3
                  | (((-933585128 ^ protectionSeed + var6) >>> 7 | (-933585128 ^ protectionSeed + var6) << 25) ^ var6) << 29
            )
            ^ protectionSeed;
         var4 += Float.intBitsToFloat(var15);
      } else {
         var7--;
         var8++;
      }

      MioType0042 var16 = this.m$$yDXbAP39RlTaKah1APTpwRZlpzuoR20v8RH13iAulG79sEjrJNPjNsZ2ntep7R7vekpUkcHWwpfuOBKYnkOkvY9T97DyQXPM9;
      Boolean var17 = (Boolean)var16.getValue();
      if (var17) {
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1, var7 - var3, var8 - var3, var7 + var3, var8 + var3, var5
         );
      }

      if (var2 != 0.0F) {
         MioType0042 var18 = this.m$$XAh5Y8Um5IEYPYIb6125RH1ZeSn3MNUTB6LGi7yKZJmODWCP5S1ri2qFjnWKNVC39WbxGm3LefT7rnGJ606hbjWSgvsDIuH6X;
         Boolean var19 = (Boolean)var18.getValue();
         if (var19) {
            MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               var1, var7 - var3, var8 - var4 - var2, var7 + var3, var8 - var4, var5
            );
         }

         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1, var7 + var4, var8 - var3, var7 + var4 + var2, var8 + var3, var5
         );
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1, var7 - var4 - var2, var8 - var3, var7 - var4, var8 + var3, var5
         );
         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1, var7 - var3, var8 + var4, var7 + var3, var8 + var4 + var2, var5
         );
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00e01\u00f5\u00c1",
         "8|\u00eeh",
         "\u00c7\u00bc\u00bc\u00d8fn\u00b0\u00c1)",
         "t\u009d\u008b=\u00e7VE\u00ae\u00e3\u00f6\u00deq\u0090\u00f4\u00f3\u00cf\u0002V2]\u00ad\u0011\u00947\"\u00adgE\u0017\u00f7\u00b4\u009e\u00d9\"N8\u00c58\u00d2"
      };
      e = var0;
      String[] var1 = new String[4];
      f = var1;
      long[] var2 = new long[]{
         4257266784796717724L,
         -9199796256352441023L,
         -1110592679988143033L,
         648838999458460949L,
         6834519173113731162L,
         371655516640299114L,
         -9162796969196523581L,
         -4852336675116353858L,
         4508929150448962053L,
         624790304972645319L,
         -3755876996676564168L,
         2396451672706677971L,
         -7047126294012532742L,
         -8275963837616436571L,
         -8834804992921670098L,
         6307000165934114480L,
         5106808696711710247L,
         2787677978949778705L,
         495334759810128785L,
         -1947798366257071787L,
         -6299943410111901150L,
         -3419562606668812092L,
         5540808972521419459L,
         -3052250010241896465L,
         -3176655189049504174L,
         5147077209556541625L,
         9081398895915071258L,
         -9159130361280483715L,
         2571283373796847147L,
         3025253495285723650L,
         6351472841589907483L,
         1998144129631075869L,
         -7202550671086383840L,
         -6884253485590250728L,
         7589423327827306761L,
         -3848266212609917659L,
         -9020305343603886789L,
         -1102524019858799791L,
         -2386474409542855731L,
         6458845135179894970L,
         6731317565486863530L,
         7348687204326677242L,
         -9129274775026481010L,
         7435076174869914120L,
         -1077805719167136114L,
         -5076380030075006493L,
         1808626099283573937L,
         1736887220783895369L,
         -7645137522743065298L,
         -5706594852740191715L,
         9008014329460438357L,
         -3677103789112305676L,
         -2075376053230080819L
      };
      g = var2;
      Integer[] var3 = new Integer[53];
      h = var3;
      long[] var4 = new long[]{383437574198734269L, 4066481384725901462L, 9056118296934551367L, 7751208036590694847L, 2766901755933450418L};
      i = var4;
      Long[] var5 = new Long[5];
      j = var5;
      Object[] var6 = new Object[]{
         "\u0004\u0001]v[f\n\b\u001a~\\}G\tW?\u0002^'>\u0007A\u0001h,\u000eJl\u00010[V\u001bp~s\u0003\u0014'UdfZ!;\\zy\u001b\u0003\u0000UA`\u0010)?x[D3\u0014\u0018nhgQ\fCh\u0006a-\bAJS\\\u001d05/sb&\u0007\u0017kt;37+^jY <J]{B&\\E|Cq\u0004\u000b\u0014RV",
         "\u0005=Q\u001f\u001e\b\u000e2@P\u007f\u0006\u00059D\n",
         "\\VRrG\u0001R_\u0015z@\u001a\u001f^X;k-Fv\u0019seX~^9,B)^W-y`V\u0007t\u0018tW?C\u0004\u000bk\u001b\u0000S@\u0014Ig+\u007fU\u001aXl!s\u0004\tul!iw\u001buO=BR(Xo9tD\u0015'c'`Q\u0017^dY\u0003T\u0014I\u00187Ec6sI\b\u0005fKRb\u000be\n9Ro",
         long.class,
         int.class,
         "+-'0`X%$`8gCh%-yHguyK\u001baU\u0014pG\u00189T(\u001fp5g\u00043q}\u0011^T\n$k\u000fm[s Bksy($m%=c\u0005'k/<\u0001\r'q9g\\\u000e\u0005G\u000fgB~}x:C\u0002%\u0003>\r<\u00077\u001b>\u0017JG~\tf\u001c[D\u001e<d\u001el\u0003q$1\u000bQ",
         boolean.class,
         void.class,
         "dI \"\u001f\u001boF1mw\u001baI\"",
         float.class,
         "\u001cC\u0014!\n#\u0017L\u0005nw;\u0004K\f'",
         "6\u0019V3\u0012V8\u0010\u0011;\u0015Mu\u0011\\z+m\u0011M\u0016=LC\u0011\u0013\n<It.\u0006\u000b'\nH9\u0010JhBt\u001c)<\u0017.h\t;<\u00173{iNI\u0014\"hh\u001f@f-Z/\u001d!3\r}2)O\u001aJ\n\u001e\u001a\u000ej2\rb\u0012\u001ag\r\u0000\u0018I=.?coH=\u0007.l\"6+l2mm*\u0000))",
         "Au~r8)Jzo=_+_qovd",
         "/f|=O\"!o;5H9lnvtP\u001a\u001b0=\u0015I\u0014!Zc\u001bJ\u001bt:\u0002'u\u000br[kfI{-d\u0010hO#sq\u0006'B'\u0012G\n\u001e\u0014=\u0010g*3jtzh\u001a=S\u000f\u0010Da\u0003|\u0006tJa\u0014~\u0005#s18j%\u001b6\u0015\u0018\u0014/\bK82L|\u0000h%\u0012o!rjc\u0005b",
         "&k\u00132kJ&k\u0004ngE< \u0004pgP;QS)>\u0014",
         "\u0010\u0016Lr\u0011I\u0010\u0016[.\u001dF\n][0\u001dS\r,\tmJ\u0013M",
         "q:AG\u0016\u007fq:V\u001b\u001apkqV\u0005\u001ael\u0000\u0007PM&",
         "[-ZMVK[-M\u0011ZDAfM\u000fZQF\u0017\u001aR\u0003\u0016",
         "I\ba}{ B\u0007p2\u0017#L\u0005r};",
         "\u0013\u0013\"o\u0006\u0015\u001d\u001aeg\u0001\u000eP\u001b(&\u00056G1xs<0\r>tsZ>J\u001a[d(;KD[e\f\u00187!Es9\u0010\u0006\u000e^n#\u0013\u001cGX{\u0006*\f#dk\"\u0014\u00152hS^2\r\u0000[h\u00150I9Ce%C+!IW5\u000b\u0017#4f]K\u001b0Zz+\u001d\u0017G549\u0014=Nok(",
         "lZ\u000b\u001e\u0013hqOS<ReiI",
         "e\u0019w\u001c\u007fUe\u0019`@sZ\u007fR`^sOx#2\u0002&\r",
         "\u0015\u0017\u0000~\u0013\u0003\u001b\u001eGv\u0014\u0018V\u001f\n7\t\u001e\rF\u0019~9+\f\u0013WW#\u001d\u00164^uO\u0014\u0001\u001b_&\"\u001bN\u0014Gw2\u0000\r(kt\u001b-\u0014\u0011@d\b\u001c\u00134li*\u0002OGZW\u00036\u001c0x@\u0018&\u001c4Wi\b\u001d-G{~\u0015\u001bK'^B2\u000249J{\u001d\u0002.4@r\u00166)\u0010zI\u001c",
         "flE\t#uhe\u0002\u0001$n%dO@%^=GY\u0012\u001asD;;\u0003\u0001Oqd\b+9Lok1T\u000f\"iO>W\u001bN3Y,\u0005!wq`#=\u000eQEx$Q\u000eQEs\\\u0000.-:;)1r~GM\u0004\u00050MM@\u0007]:+q|\u0001\u0000\u0018UGs)2>rFn^>\u000eN2z8\u0011\u001c",
         "\u0015d)it\u001a\u0015d>5x\u0015\u000f/>+x\u0000\b^lw(KN",
         "}_M\u0006{\u0002}_ZZw\rg\u0014ZDw\u0018`e\n\u0019&",
         "\u0006/\u000e'[$\u0006/\u0019{W+\u001cd\u0019eW>\u001b\u0015M<\u0001",
         "/l@)\u0006l/lWu\nc5'Wk\nv2V\u00063Z",
         "0\u001bJnx\u0001;\u0014[!\u001b\f.\u0012",
         double.class,
         "h\u0018(Y,m9\u001a.\u000fVp>\u0005H\r2l5y,\u001bon!\u0013-_/vX",
         "\u0000ehQ>VVapPEQ[}[\n9Kaf_\u000f\"YA\u0001+\u0014|ODk*P<W=?r\u000e&\rY}z\u000e\"0",
         "[gQ/ ZW#R4\u001bYX!V+wk\ta\u0007q\u001b\u0006JdI5q\u0007\u000e$QL",
         "ZY\n\u0003\u0005EEB\u000bPiE\u0018\u0010\r\u0003\u0012\u001fTv\n@/`L\u0005\u0010a(gnz Y4mj\u0000\u001a\u00022XmF\u0017z2@op4E\tFDl<P8\u001f_y/cQ__\u007fKb-x}[\by\u0014_HG\u0013g0m~c(T%Q\rE6]\u0005AE_\u0001[\u0017R{v\u0014}XBffJ?WCQ_M[\u0015KQ[p",
         "{o\u001d\u00004\u001e&>\u0017\u0001U\t;}-Y'\u000eH2\u001dZ\u00172Hi%Y/S+`\u001bm\u0018SU7\u001ea\t\u000bZ\u001b9R\u0004\u0007z\u0018-\u0000$\u0011,\u0011/W$-)\fOS-\u001c{n0\u007f\u0012\u0012G\u001c5w8'L>9m7\u001cQ:>I2\u000e{.\f\u000e:\fW\u001e\u001d]>T.*-th,H\f\u00190o\u0013..\rZnWn6t\f,\u0011t1\u001e['\n{Q",
         "P'v\u0016E\u000bQekO\":-'@yC\u0003\u0006<,r\u001fQ\u0017\u001fNl\u001d108uSGPT\u001fvZSP0\u001f+Hk3\u0018\u0001A\u0015]1 \u0012xC_\f+a{\u0014l\u0005'8^Rn\u001200Ltz\u00136\u000f bf\r)`sRP\u0006U\u001cvur.\u0007f@sb\u0003#\u0018a\u0011b\u0018\t\u0013Q(\u0018\u000eRooLP\u0004Yf\u0011\u0012]Q\u0016&{\u0013\u0019\u0011\u000e_",
         "\u00192\u0005-]@\u0006)\u0004~1@[{\u0006jPA\u001b\u0010\u001e|s[2\u001b;lUU\u001b\u001d;\u007fhb%gBA{g\u000e\u00055{]{\u000f\u0016\u0018!\u000fy;\u001c\u0018oJe\n\t3_\u007f\u0014-3!T}~M\t4OSW/4$r|\u0018\u000f7;-cB\u000b\u0015\u0011(}~\t\u00131@qo1*>A[J\u0015=\u0016\u0011\r\\\n4\u001f{ZW\u0011;\u007f+N\u001c\b.\u0015*\n\\\u0010WClHAF(B,SEw",
         "(\u0018\u001cL$H$\\\u001fW\u001fK+^\u001bHsyz\u001eK\u0017\u001f\u00149\u001b\u0004Vu\u0015}[\u001c/",
         "@lDJ\u000e>Ky^QtjM~D]\u0018X\u001a8\u001a\nO\u000fN8CYOiB|@Bt",
         "w'J\u001a`\u0006h}DU\u0018\\y|_*{\u000bl|\u0001F'M(y;I$Ou'W\u0015b\u000bp\u001d",
         "T(W\r\u0002FJ!Lv\u001fWH\u0012Y\u0012\rW44[\u0016\u0016A\u0004pSHp",
         "\u0002Y=w\u0019gH\u001eriay^X-j\rK\t\u001e|5P\u001c\u000fY4iPc\u000e\u0019/ma",
         "iPB\u0006jE#\u0017\r\u0018\u0012[5QR\u001b~ib\u0017\u0003D/>fNW\u001f/Z$FW\u001b\u0012\u0000;HQAvB3HU|,]=N\u000f\u0018nU=J2@oG<\u001cMA/\\8-",
         "J\br,&>K\u0015$=J&F\u0005{1&\u0014\u0010D&fuC\u0015\u001a~5w'W\u0012~1J",
         "KH|\u00012.\b\u0010;CY(V_%&\u001f\u000f\u0014\u0012\u000b<\u0001|\u0003Cy\u0011\u0002!\u0011:\u001c0\u001a)<H\u0001\r:\u001f1\r\u000eA\u0012=$-.; 7\b\"\u0002::\u00073\u001a~F\u0017\u0001\u0003\u001c\u001a7\u001c\r=/+2:-\u0014H:\u0010\u001b?%N;Ei1%7 0\u0014\u000b\u0001)\u001e936\b\u0016z'8\u0013B\r\u007f}h0\n\t8\u0006\"wE\u0017@",
         "MHu=\u0006\u001b\u0007\u000f:#~\u0005\u0011Ie \u00127@\u000b9~@`BV`$C\u0004\u0000^` ~^\u001fPfz\u001a\u001c\u0017PbG@\u0003\u0019V8#\u0002\u000b\u0019R\u0005{\u0003\u0019\u0018\u0004zzC\u0002\u001c5",
         "p0cKeck~wM\u0002jt2mUnX&t2\r8\u000fsq=\u0002zt\"r0W\u00023`3nRhdk(a2",
         "_fv\u0001':S:%\u0014E=Y#,\u001a)\u000f\rnwF~X\b&1\u001e%2_-*\u0011E",
         "U,W\u0014&<K%Lo1l\u0019\u0003j\n.,\u00049n%?\u0011^\u0019\u007f\u0010;\u0004w6A\r:+d\"N\u0006&{U\u000b|(\u001e\nD-w\u0010\u001d.^9Z\t(2SpQ$:\u001eUr\u007f\u0004:\u0018d\"o^m\u0005Jt\n\u001d7\u000bvy^)n\n\\,A\u0014\n\"D\u0019l#/\u001fw\f\b(,}n\u000b0U+yJ1ZTo9RH\f\u0016)#U\"[\u001d2,5",
         "\u001f9`4j$Kl&7R<\u0014d<0;0-j< ?VOz%>2<\u0018q>1R",
         "Oc\u0002,|`\u000fcV#\u0017e\u0019{~&~a\u0012\u0007\u000e%j}\u0014mY.qrt=Mehg\u001e<\t%p\u001eHzK8&aI:P<\u0017",
         "^_{\u0019L-\u0003\u000eq\u0018-:\u001eMb\u0014t\u001f\u000e%)IK2CPkDt0n\u001bpvj.^#TjR\u001cy9PhB\u0002CQJhk\u001f~\u0019p\u0010|\u001b\n;-p\\\u0005S\u001d_{Dec\u0018Wr\u001c\u001dnZ\"M\u0015>W\u001d.WW:\b[^Mj5n\u0010#Od\u0003oXpR@c~.i)\u001c\"B\u001bjRVe\r\u0005\u0012\u0017N:Q\\vUF:Ua,JH<\u000f\u0005nBH82_qLNbV\u001dyLJ__X#T\u00132P\u000eoN-eMXmPGd\t\u0018u)\u0011\"K\u0005#V\u0010bP\u0001\u0012",
         "L\u000e#\u007f=o\u001a\n;~Fg\u0015\r39\u0018`\u0015\u00177Exj\u0014\tg!:b\u0014\rZ",
         "Ew\u0012kST[~\t\u0010D\u0004\tO5AJz\u0018u)v@HFz\u0015q\\ftJ\u0010\\[tK/\u0018m\u001bdnJ\t\\GPLk\nYjG`jNq]Uw+\b)^Cw\"*udctQMK]\u0017Xr*zLo~b,@xr@U\u001essS`t,lzF[hJ/gbDVu/KEOq\u001fa\\\u0016_\u0013JnXJ\u001as\n BE%s\u0011wZZYm\u0018l!",
         "0\u00165'LU>\u000f$'qYs[\u001a\u0017\u0001Pe9*3ML\"\b\u0001\u000f;N$8\u0006/)\u007f=2\u0001\u0001Am4Oh\n\u001fX\u0019Gh*:C\u001c\r8\u0018\u001dd\u0018/\u0005\u0000\u0012xd\u0013e7+\u0003%>:\r\nz%N\u0006\u000e\u0001U?2$rAw\u00186\u001dr8m\rJf\u001a\n\u007f;J1!;R\u0000O\u001cJME\"\u00148 \u001aN9\u001bX",
         "/\u007fxZ\r\u0002\"i}E2Q'gbm\t\u0003~9\u001a\u0006KG#bpQ@\\,\u0002",
         "@W|\u0019\u001c9L\u0013\u007f\u0002':C\u0011{\u001dK\b\u0012P#E'eQTd\u0003Md\u0015\u0014|z",
         "RMDgA'S\u000fY>&\"\u0010P~$y\u0002\u0016\t{\u0013z\u001d(\\D\u0014H\u0018:HM z\b7iB\u0005T\u001d\u0002ry\u0001e\u001cRzFhJ'&_Z\u0007D$TR\u0018\u0018y\u001bSr\u001c\u0013{'\u000f\rH\u001fH\u00140Y\u001f\u0001\u001b?!K]+\u001fx%^g\u0014B\u000b\u0011H|+J.*nm\u0014\\>\u0010QQY^/\u000bSXi\u001a'U5\u001f$_ ZJ\u001edD$k",
         "gb\u001cyz~-%Sg\u0002`;c\fdnRl%];9\u0005jb\u0015g3zk\"\u000ec\u0002",
         "Nw}]eU\u001f!kL\u001e\u0000BfwGr2\u0016++\u0019.eD#-\\|\u0007H\u007f~I\u001e"
      };
      m = var6;
      String[] var7 = new String[60];
      var7[3] = "java/lang/Long";
      var7[4] = "java/lang/Integer";
      var7[6] = "java/lang/Boolean";
      var7[7] = "java/lang/Void";
      var7[9] = "java/lang/Float";
      var7[29] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Crosshair";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Allows you to customize your crosshair.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "None";
   }

   public enum MioEnum1287 implements MioContract1193 {
      VANILLA("Vanilla"),
      CUSTOM("Custom");

      private final String m$$gGHjyqnXJPg3hSP3gycZWZGJpV6T2UAd7xpWFw7ETwfUpdO815K0XzM4nsWWyQrhW1cgvrBdkkke0arPkdx8I8cHc3BpGcxrs;

      MioEnum1287(String var3) {
         this.m$$gGHjyqnXJPg3hSP3gycZWZGJpV6T2UAd7xpWFw7ETwfUpdO815K0XzM4nsWWyQrhW1cgvrBdkkke0arPkdx8I8cHc3BpGcxrs = var3;
      }

      @Override
      public String getName() {
         return this.m$$gGHjyqnXJPg3hSP3gycZWZGJpV6T2UAd7xpWFw7ETwfUpdO815K0XzM4nsWWyQrhW1cgvrBdkkke0arPkdx8I8cHc3BpGcxrs;
      }

      // $VF: synthetic method
      private static CrosshairModule.MioEnum1287[] m$$Mqdzm3egCMLMKoM7xUWfO7BfBi0FP0YzStg6t4xOoJkB21o79F0cDBCJTkpveeyCOEx79lTtWsr9oJCFmkhiSC0V5TbYw0Q78() {
         return new CrosshairModule.MioEnum1287[]{VANILLA, CUSTOM};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private CrosshairModule m$$UvH8a3DEg863Fh5jwJBGILOaoDOpiK9YKhdlxXsg3CBbm2y9mvukBSgHTtgb39rpi3WjXTPQwJQgsqSUTFkoWK5u942B1ILQv;

      public VisibilityRule01(CrosshairModule var1) {
         this.m$$UvH8a3DEg863Fh5jwJBGILOaoDOpiK9YKhdlxXsg3CBbm2y9mvukBSgHTtgb39rpi3WjXTPQwJQgsqSUTFkoWK5u942B1ILQv = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$UvH8a3DEg863Fh5jwJBGILOaoDOpiK9YKhdlxXsg3CBbm2y9mvukBSgHTtgb39rpi3WjXTPQwJQgsqSUTFkoWK5u942B1ILQv;
         return !var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3);
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private CrosshairModule m$$XiTccDkUKsRm6JdKJXRwCVNvgJ6WunrHoTtZXWC4O2IKiQTXAwlTpcgeanDTLFOc6dXj7Mpe6kmcOFQZ0Tlr5X48h6Oxeun1a;

      public VisibilityRule02(CrosshairModule var1) {
         this.m$$XiTccDkUKsRm6JdKJXRwCVNvgJ6WunrHoTtZXWC4O2IKiQTXAwlTpcgeanDTLFOc6dXj7Mpe6kmcOFQZ0Tlr5X48h6Oxeun1a = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$XiTccDkUKsRm6JdKJXRwCVNvgJ6WunrHoTtZXWC4O2IKiQTXAwlTpcgeanDTLFOc6dXj7Mpe6kmcOFQZ0Tlr5X48h6Oxeun1a;
         return var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private CrosshairModule m$$Xnb6JzInMBZaktjY37St5X7ALeNAmY2n28mTJawylVmhfkynA1mzqToLI9s1fgIk8eaPaRkO4QbXL5qc0Sxz6nuJVjMSGneqE;

      public VisibilityRule03(CrosshairModule var1) {
         this.m$$Xnb6JzInMBZaktjY37St5X7ALeNAmY2n28mTJawylVmhfkynA1mzqToLI9s1fgIk8eaPaRkO4QbXL5qc0Sxz6nuJVjMSGneqE = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$Xnb6JzInMBZaktjY37St5X7ALeNAmY2n28mTJawylVmhfkynA1mzqToLI9s1fgIk8eaPaRkO4QbXL5qc0Sxz6nuJVjMSGneqE;
         return var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private CrosshairModule m$$kAhMZ360JPlwfQdPGaMqTyKtcSovM3Lr22cwLxvYib7GNYnmPly5sKRT2NcnbVytpW9azcCueK4AxEFlccgMO33eJz7IIdSrr;

      public VisibilityRule04(CrosshairModule var1) {
         this.m$$kAhMZ360JPlwfQdPGaMqTyKtcSovM3Lr22cwLxvYib7GNYnmPly5sKRT2NcnbVytpW9azcCueK4AxEFlccgMO33eJz7IIdSrr = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$kAhMZ360JPlwfQdPGaMqTyKtcSovM3Lr22cwLxvYib7GNYnmPly5sKRT2NcnbVytpW9azcCueK4AxEFlccgMO33eJz7IIdSrr;
         return var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private CrosshairModule m$$95Ykq0p0fYdBQMveVsFzrJCYNtiOCMf0aCEcwEkIZAa1NF1KMPsy2oq3HpLv9uymKst1gZa6iaNL7mo6HB1eW1ELr1bmUnXvw;

      public VisibilityRule05(CrosshairModule var1) {
         this.m$$95Ykq0p0fYdBQMveVsFzrJCYNtiOCMf0aCEcwEkIZAa1NF1KMPsy2oq3HpLv9uymKst1gZa6iaNL7mo6HB1eW1ELr1bmUnXvw = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$95Ykq0p0fYdBQMveVsFzrJCYNtiOCMf0aCEcwEkIZAa1NF1KMPsy2oq3HpLv9uymKst1gZa6iaNL7mo6HB1eW1ELr1bmUnXvw;
         if (var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3)) {
            int var5 = -1955929507;
            MioType0042 var4 = this.m$$95Ykq0p0fYdBQMveVsFzrJCYNtiOCMf0aCEcwEkIZAa1NF1KMPsy2oq3HpLv9uymKst1gZa6iaNL7mo6HB1eW1ELr1bmUnXvw.m$$xMyyfSvuRpt2IrmIyN30unvC8bDJW3GQkTVZcJiMKNHZH3KVKC13b8zm9aIGjvFq15YjqM8f7kJtqO6WbbayhykXakbc4SLkY;
            if (!var4.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var5)) {
               return true;
            }
         }

         return false;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private CrosshairModule m$$6YzqY4snTBOHsjrJJ4Q9zI9ozs7aqPN3pRcnWLkFIerm5AVKC2ykZiXg7a7J6ha8IpiWyS34WMrAQvK3HIZpPUR6fyBmL7uyp;

      public VisibilityRule06(CrosshairModule var1) {
         this.m$$6YzqY4snTBOHsjrJJ4Q9zI9ozs7aqPN3pRcnWLkFIerm5AVKC2ykZiXg7a7J6ha8IpiWyS34WMrAQvK3HIZpPUR6fyBmL7uyp = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$6YzqY4snTBOHsjrJJ4Q9zI9ozs7aqPN3pRcnWLkFIerm5AVKC2ykZiXg7a7J6ha8IpiWyS34WMrAQvK3HIZpPUR6fyBmL7uyp;
         return var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private CrosshairModule m$$wDI2Ks7lLvrYOCQprFFEVw2h3xd1LbI4muD4bocT8I29lKpGDTHkUGGYILErIWEKeTpAKaBI4vtZoiRxfRpQrPLh7qkesbMxN;

      public VisibilityRule07(CrosshairModule var1) {
         this.m$$wDI2Ks7lLvrYOCQprFFEVw2h3xd1LbI4muD4bocT8I29lKpGDTHkUGGYILErIWEKeTpAKaBI4vtZoiRxfRpQrPLh7qkesbMxN = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = -2012809567;
         CrosshairModule var2 = this.m$$wDI2Ks7lLvrYOCQprFFEVw2h3xd1LbI4muD4bocT8I29lKpGDTHkUGGYILErIWEKeTpAKaBI4vtZoiRxfRpQrPLh7qkesbMxN;
         return var2.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var3);
      }
   }
}
