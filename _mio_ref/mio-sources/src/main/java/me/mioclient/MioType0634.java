package me.mioclient;

import java.awt.Color;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.util.math.MatrixStack;

public final class MioType0634 implements MioContract1416 {
   private static HUDModule m$$RVqQGXMDykI6TcIsMRt7EKaUxyPDLe1mKNLsVP0oI3OpCFEB8HMEFsrkbMTguKLpnLRCPJsqwK9YHs8V9HnJwzkGQUu5Gh8ZO;
   private boolean m$$XxiPmDb4ayyt0Qxv1v8OipM8KLsZTZtvmGBMPwoDtkk7D38VUiBFi2EriJLXTzCWhLfWFhlAjTN3E33DVtkHEFt7b32CLhcFu;
   private boolean m$$jTVIPxMsQiHqpB0LslptgRttJCgze5H1igLZeLiZTHhdhZHubVIfCz0FqRt6ZL1Gx3VfTFmOkIiYKsrsyZvfplOZcnb8YxrFF;
   private boolean m$$9TtwBdFfLb9CSidZ0Hh1WChc7HuSocwtTLKmUMUbupZnMoPAdJx94RZ21uRMqOGwk544L9itTgcUQ1RXP9WcJk0xa1hVoHaMc;
   private boolean m$$JWNilSuR39OMPyk536Yur0yBzOMO7uiiVBGwgr9OZIfNWRrvqd3wsMXtPPcFaDHYyRjOAhm7lGZGrWgayZep7qaYwqOeyZ9p8;
   private final MioType1456 m$$s6uWvlMcqugBFVCYMiXGi5gBawiCahXGBqPGMZPS5T5BP1xpfekJBSCIJTdEB5vUhrEUtXDh6jQrSlCpZQaRVF6UkYiw4KP9y = new MioType1456();
   private final MioType1456 m$$A4z0zQ7I0txLRBko3s5OA0doh3Zae6w7u3xaDN7PsqieVRqVg8jDbn2ZF0gH9jSmUT6AMNf3kcJkfgRfLSmeaza9twFfhkibW = new MioType1456();
   private static int protectionSeed = 919439148;

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, int var2, int var3, float var4
   ) {
      int var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth();
      int var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight();
      boolean var7 = this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var2, -400175259)
         || this.m$$9TtwBdFfLb9CSidZ0Hh1WChc7HuSocwtTLKmUMUbupZnMoPAdJx94RZ21uRMqOGwk544L9itTgcUQ1RXP9WcJk0xa1hVoHaMc;
      boolean var8 = this.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var3, 1050854239)
         || this.m$$JWNilSuR39OMPyk536Yur0yBzOMO7uiiVBGwgr9OZIfNWRrvqd3wsMXtPPcFaDHYyRjOAhm7lGZGrWgayZep7qaYwqOeyZ9p8;
      this.m$$s6uWvlMcqugBFVCYMiXGi5gBawiCahXGBqPGMZPS5T5BP1xpfekJBSCIJTdEB5vUhrEUtXDh6jQrSlCpZQaRVF6UkYiw4KP9y
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7 ? 140.0F : 0.0F, 250L);
      this.m$$A4z0zQ7I0txLRBko3s5OA0doh3Zae6w7u3xaDN7PsqieVRqVg8jDbn2ZF0gH9jSmUT6AMNf3kcJkfgRfLSmeaza9twFfhkibW
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var8
                  && this.m$$s6uWvlMcqugBFVCYMiXGi5gBawiCahXGBqPGMZPS5T5BP1xpfekJBSCIJTdEB5vUhrEUtXDh6jQrSlCpZQaRVF6UkYiw4KP9y
                        .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182)
                     == 0.0F
               ? 140.0F
               : 0.0F,
            250L
         );
      if (this.m$$s6uWvlMcqugBFVCYMiXGi5gBawiCahXGBqPGMZPS5T5BP1xpfekJBSCIJTdEB5vUhrEUtXDh6jQrSlCpZQaRVF6UkYiw4KP9y
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182)
         > 0.0F) {
         if (this.m$$9TtwBdFfLb9CSidZ0Hh1WChc7HuSocwtTLKmUMUbupZnMoPAdJx94RZ21uRMqOGwk544L9itTgcUQ1RXP9WcJk0xa1hVoHaMc) {
            ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(
                  this.m$$XxiPmDb4ayyt0Qxv1v8OipM8KLsZTZtvmGBMPwoDtkk7D38VUiBFi2EriJLXTzCWhLfWFhlAjTN3E33DVtkHEFt7b32CLhcFu ? Math.abs(var2 - var5) : var2,
                  -2085811138
               );
         }

         int var9 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            Color.black,
            (int)this.m$$s6uWvlMcqugBFVCYMiXGi5gBawiCahXGBqPGMZPS5T5BP1xpfekJBSCIJTdEB5vUhrEUtXDh6jQrSlCpZQaRVF6UkYiw4KP9y
               .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182)
         );
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            0.0F,
            0.0F,
            ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(1175070475),
            var6,
            var9
         );
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            var5
               - ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(1175070475),
            0.0F,
            var5,
            var6,
            var9
         );
      } else if (this.m$$A4z0zQ7I0txLRBko3s5OA0doh3Zae6w7u3xaDN7PsqieVRqVg8jDbn2ZF0gH9jSmUT6AMNf3kcJkfgRfLSmeaza9twFfhkibW
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182)
         > 0.0F) {
         if (this.m$$JWNilSuR39OMPyk536Yur0yBzOMO7uiiVBGwgr9OZIfNWRrvqd3wsMXtPPcFaDHYyRjOAhm7lGZGrWgayZep7qaYwqOeyZ9p8) {
            ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(
                  this.m$$jTVIPxMsQiHqpB0LslptgRttJCgze5H1igLZeLiZTHhdhZHubVIfCz0FqRt6ZL1Gx3VfTFmOkIiYKsrsyZvfplOZcnb8YxrFF ? Math.abs(var3 - var6) : var3,
                  -1011479978
               );
         }

         int var10 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            Color.black,
            (int)this.m$$A4z0zQ7I0txLRBko3s5OA0doh3Zae6w7u3xaDN7PsqieVRqVg8jDbn2ZF0gH9jSmUT6AMNf3kcJkfgRfLSmeaza9twFfhkibW
               .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182)
         );
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            0.0F,
            0.0F,
            var5,
            ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(-1740968102),
            var10
         );
         MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            0.0F,
            var6
               - ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(-1740968102),
            var5,
            var6,
            var10
         );
      }
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (var5 == 0) {
         this.m$$9TtwBdFfLb9CSidZ0Hh1WChc7HuSocwtTLKmUMUbupZnMoPAdJx94RZ21uRMqOGwk544L9itTgcUQ1RXP9WcJk0xa1hVoHaMc = this.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(
            var1, -400175259
         );
         if (!this.m$$9TtwBdFfLb9CSidZ0Hh1WChc7HuSocwtTLKmUMUbupZnMoPAdJx94RZ21uRMqOGwk544L9itTgcUQ1RXP9WcJk0xa1hVoHaMc) {
            this.m$$JWNilSuR39OMPyk536Yur0yBzOMO7uiiVBGwgr9OZIfNWRrvqd3wsMXtPPcFaDHYyRjOAhm7lGZGrWgayZep7qaYwqOeyZ9p8 = this.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
               var3, 1050854239
            );
         }

         this.m$$XxiPmDb4ayyt0Qxv1v8OipM8KLsZTZtvmGBMPwoDtkk7D38VUiBFi2EriJLXTzCWhLfWFhlAjTN3E33DVtkHEFt7b32CLhcFu = var1
            > m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth() / 2.0F;
         this.m$$jTVIPxMsQiHqpB0LslptgRttJCgze5H1igLZeLiZTHhdhZHubVIfCz0FqRt6ZL1Gx3VfTFmOkIiYKsrsyZvfplOZcnb8YxrFF = var3
            > m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight() / 2.0F;
      }
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      double var1, double var3, int var5, int var6
   ) {
      if (var5 == 0) {
         this.m$$9TtwBdFfLb9CSidZ0Hh1WChc7HuSocwtTLKmUMUbupZnMoPAdJx94RZ21uRMqOGwk544L9itTgcUQ1RXP9WcJk0xa1hVoHaMc = false;
         this.m$$JWNilSuR39OMPyk536Yur0yBzOMO7uiiVBGwgr9OZIfNWRrvqd3wsMXtPPcFaDHYyRjOAhm7lGZGrWgayZep7qaYwqOeyZ9p8 = false;
      }
   }

   private boolean m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(double var1, int var3) {
      return var1
            < ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(
                     ((-1614041174 + var3 >>> 5 | -1614041174 + var3 << 27) ^ var3 >>> 8) - protectionSeed
                  )
               + 1
         || var1
            > m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth()
               - ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(
                     ((-83146267 - (protectionSeed ^ var3) ^ var3 + 31) >>> 13 | (-83146267 - (protectionSeed ^ var3) ^ var3 + 31) << 19) ^ 919439165
                  )
               - 1;
   }

   private boolean m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(double var1, int var3) {
      return var1
            < ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(
                     ((-289987822 + var3 >>> 15 | -289987822 + var3 << 17) ^ var3 >>> 4) - protectionSeed
                  )
               + 1
         || var1
            > m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight()
               - ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(
                     (
                           (((-105889873 ^ protectionSeed + var3) >>> 7 | (-105889873 ^ protectionSeed + var3) << 25) ^ var3) >>> 3
                              | (((-105889873 ^ protectionSeed + var3) >>> 7 | (-105889873 ^ protectionSeed + var3) << 25) ^ var3) << 29
                        )
                        ^ protectionSeed
                  )
               - 1;
   }
}
