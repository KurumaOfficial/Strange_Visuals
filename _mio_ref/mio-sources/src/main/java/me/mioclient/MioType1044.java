package me.mioclient;

import java.util.Set;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

public class MioType1044 extends MioType0380 {
   protected final MioType1310 m$$u1DUrvjXkIR4qIzyKptzYSf5fxPs3V4Cx8CtBQQibC3WmbFFabyWmoWCMHMrwtjud8GYJyhHoJ3qfKlbAVyr1x9kdKd8UFDfB;
   private final MioType0051 m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt;
   private final MioType0051 m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q;
   private final MioType0051 m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx = new MioType1013(
      "Extra", false
   );
   private final MioType0557 m$$t75v92gq2XiDeJiLCfeQjl6G6WxJZ02TzwaD1cwHZA18DbzflkxnsqyKKqEyruFwLaJmXEyns7ul8RF9DJkmdYYCBlPnZrcQj = new MioType0557();
   private final MioType0423.MioType0424 m$$v1sbukrjFe6akMnwHNHdBj1qioZ8aN37D2xEi2PZIoLQkT68wzbszftWerOxbXUztOyRvAUdRwgJ8LMkLdeamvJhZdQjScZLK;
   protected final MioType1578 m$$hY47S9A5ZrEOck4hweGzvB2Q5VzYR3EZd4kXhTbsibhDu5DSZEpT2TRTcsdOGr17Kx4DLBMDC5TzAS8w9khjhGU97g2LpeyPy = new MioType1578(
      this.m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx,
      MioContract0389.m$$2Mfb2rtyOhaXwfDOlDWhkaOCCwOxou471lYl46lAbbOuyPtOPZ64zTmuIxSrKR8ka854F6Ltz6gHZHdCa6hqTknbUBig6pVMR,
      this.m$$QdKN6lc9cGhKFqSruD8acv2hiJYpYSn06hY8FUQmOspGYAZ1CdK7RbR70F8tVfHf6wX6nF9f3g4XO4WCUZy6zSjaoFR0ZmOik(-1580896453)
   );
   private final Screen m$$owUhDOZj2GSveeKlDEX07LU242hikFRnU5iiDyW4I6fEXHRtx2QqhmtM6VJMF6LZO6hgd45TsEOsiSIKi5USFp8OR7R5FunO0;
   private static int protectionSeed = -2125124631;

   public MioType1044(Screen var1, MioType1310 var2) {
      this.m$$u1DUrvjXkIR4qIzyKptzYSf5fxPs3V4Cx8CtBQQibC3WmbFFabyWmoWCMHMrwtjud8GYJyhHoJ3qfKlbAVyr1x9kdKd8UFDfB = var2;
      this.m$$owUhDOZj2GSveeKlDEX07LU242hikFRnU5iiDyW4I6fEXHRtx2QqhmtM6VJMF6LZO6hgd45TsEOsiSIKi5USFp8OR7R5FunO0 = var1;
      this.m$$v1sbukrjFe6akMnwHNHdBj1qioZ8aN37D2xEi2PZIoLQkT68wzbszftWerOxbXUztOyRvAUdRwgJ8LMkLdeamvJhZdQjScZLK = MioType0423.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(781981758)
      );
      this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt = new MioType1013(
         "Available",
         var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(781981758) == Registries.SOUND_EVENT
      );
      this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q = new MioType1013(
         "Added",
         var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(781981758) == Registries.SOUND_EVENT
      );

      for (Object var4 : var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(781981758)) {
         RegistryKey var5 = (RegistryKey)var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(781981758)
            .getKey(var4)
            .orElse(null);
         if (var5 != null
            && !this.m$$v1sbukrjFe6akMnwHNHdBj1qioZ8aN37D2xEi2PZIoLQkT68wzbszftWerOxbXUztOyRvAUdRwgJ8LMkLdeamvJhZdQjScZLK
               .m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var4)) {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5.getValue(), var4, false);
         }
      }

      for (Object var7 : this.m$$v1sbukrjFe6akMnwHNHdBj1qioZ8aN37D2xEi2PZIoLQkT68wzbszftWerOxbXUztOyRvAUdRwgJ8LMkLdeamvJhZdQjScZLK.a()) {
         RegistryKey var8 = (RegistryKey)var2.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(781981758)
            .getKey(var7)
            .orElse(null);
         if (var8 != null) {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8.getValue(), var7, true);
         }
      }

      this.m$$nzKjozPHfq6FpcigKsws7m0Y4WdxEYmCuuouI8Ucs2L9JMvspMr6Y4mFeDe6rkFQXhiDooBb6zta7JF0jCRcktIl6YY7IoV4J(290306782);
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591) && var1.key() == 70) {
         this.m$$hY47S9A5ZrEOck4hweGzvB2Q5VzYR3EZd4kXhTbsibhDu5DSZEpT2TRTcsdOGr17Kx4DLBMDC5TzAS8w9khjhGU97g2LpeyPy
            .m$$6hDzbIiMZecLW1goAaDMdTS0UDvmy9IgRVKASsqrSgsZTNxRovoUFwDgeICZ4uMDosfr1wySN6UOGbRowuJN4kT32Q0ViqomP(-392849376);
      }

      return super.keyPressed(var1);
   }

   @Override
   public void m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR() {
      if (this.m$$owUhDOZj2GSveeKlDEX07LU242hikFRnU5iiDyW4I6fEXHRtx2QqhmtM6VJMF6LZO6hgd45TsEOsiSIKi5USFp8OR7R5FunO0 instanceof MioType0380 var1) {
         var1.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(-290857686);
      } else {
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.setScreen(
            this.m$$owUhDOZj2GSveeKlDEX07LU242hikFRnU5iiDyW4I6fEXHRtx2QqhmtM6VJMF6LZO6hgd45TsEOsiSIKi5USFp8OR7R5FunO0
         );
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Identifier var1, Object var2, boolean var3) {
      MioType1221 var4 = new MioType1221(
         this, this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt, var1, var2, true
      );
      MioType1221 var5 = new MioType1221(
         this, this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q, var1, var2, false
      );
      if (var3) {
         this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt.getRegistry(502209414).addFirst(var4);
         this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q.getRegistry(502209414).addFirst(var5);
      } else {
         this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var4, -721155015);
         this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5, -721155015);
      }
   }

   private void m$$nzKjozPHfq6FpcigKsws7m0Y4WdxEYmCuuouI8Ucs2L9JMvspMr6Y4mFeDe6rkFQXhiDooBb6zta7JF0jCRcktIl6YY7IoV4J(int var1) {
      this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q
         .m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
            this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt
                  .getX((641786797 + (~var1 & protectionSeed) ^ var1 >>> 3) - 89436068)
               + this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               + (
                  Integer.reverseBytes(((116798735 + (protectionSeed - var1) >>> 6 | 116798735 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1)
                     ^ protectionSeed
               ),
            (978055904 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216
         );
      this.m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx
         .m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
            this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q
                  .getX((641786797 + (~var1 & protectionSeed) ^ var1 >>> 3) - 89436068)
               + this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               + (
                  Integer.reverse(
                        ((Integer.reverseBytes(-1825611971) ^ var1 - 37) + 43 << 16 | (Integer.reverseBytes(-1825611971) ^ var1 - 37) + 43 >>> 16)
                           ^ -2125124590
                     )
                     - 37
               ),
            (-1029302596 + (~var1 & protectionSeed) ^ var1 >>> 3) - 89436068
         );
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(
            Integer.reverse((1554667392 ^ var1 << 3) + 8475947 ^ var1) - protectionSeed
         )
         .add(this.m$$TUD167DGuwsLBWnbZc0U9ZaODs84FmipwDc4moVfCbKw3kpz5VMY1FWEDrfDUXIglYDIbRncDENXYQYsmNSr4ApUnodPXzXvt);
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(
            ((748263091 + var1 >>> 15 | 748263091 + var1 << 17) ^ var1 >>> 4) - protectionSeed
         )
         .add(this.m$$qO9K37aPZy8lvwLtjPqHIL3GFCgw1re8iy9dK2rjDH0OHX3ZtgKuaNJnDgn2FxsnDe45U2Petoogb60okJgcaQAQTdLTwBV0Q);
      this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(
            Integer.reverse((1554667392 ^ var1 << 3) + 8475947 ^ var1) - protectionSeed
         )
         .add(this.m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx);
      this.m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx
         .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            this.m$$hY47S9A5ZrEOck4hweGzvB2Q5VzYR3EZd4kXhTbsibhDu5DSZEpT2TRTcsdOGr17Kx4DLBMDC5TzAS8w9khjhGU97g2LpeyPy,
            ((-1212090324 + var1 >>> 5 | -1212090324 + var1 << 27) ^ var1 >>> 8) - protectionSeed
         );
      this.m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx
         .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            new MioType0641(
               this.m$$YVSvq4bA2YfRkvLLYcXIzRWSMfn1d1xPgES0KU5MTNNdumU7kMQgEhb3NPH0TTeioVR0TU3gUfBeLpGdMvbAN1PWl1w43hHMx,
               this::m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB,
               () -> {
                  if (this.m$$t75v92gq2XiDeJiLCfeQjl6G6WxJZ02TzwaD1cwHZA18DbzflkxnsqyKKqEyruFwLaJmXEyns7ul8RF9DJkmdYYCBlPnZrcQj
                     .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(1000L, -1642444778)) {
                     this.m$$t75v92gq2XiDeJiLCfeQjl6G6WxJZ02TzwaD1cwHZA18DbzflkxnsqyKKqEyruFwLaJmXEyns7ul8RF9DJkmdYYCBlPnZrcQj.reset(-1036018400);
                  } else {
                     this.m$$t75v92gq2XiDeJiLCfeQjl6G6WxJZ02TzwaD1cwHZA18DbzflkxnsqyKKqEyruFwLaJmXEyns7ul8RF9DJkmdYYCBlPnZrcQj
                        .m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI();
                     ((Set)this.m$$u1DUrvjXkIR4qIzyKptzYSf5fxPs3V4Cx8CtBQQibC3WmbFFabyWmoWCMHMrwtjud8GYJyhHoJ3qfKlbAVyr1x9kdKd8UFDfB.getValue()).clear();
                  }
               }
            ),
            1569902644 - (2125124630 | var1) ^ var1 >>> 1
         );
   }

   private String m$$vb1IKosZEUzrrSpPLDSxG2YEcUEGTF80yUOFmbzXjHDwTMsZ4r14cSQLBgSWLzQlVWANEEBZnuitafIrXhDrPPThireyWnrXB() {
      return !this.m$$t75v92gq2XiDeJiLCfeQjl6G6WxJZ02TzwaD1cwHZA18DbzflkxnsqyKKqEyruFwLaJmXEyns7ul8RF9DJkmdYYCBlPnZrcQj
            .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(1000L, -1642444778)
         ? "Are you sure?"
         : "Clear";
   }

   private MioType0231 m$$QdKN6lc9cGhKFqSruD8acv2hiJYpYSn06hY8FUQmOspGYAZ1CdK7RbR70F8tVfHf6wX6nF9f3g4XO4WCUZy6zSjaoFR0ZmOik(int var1) {
      MioType0231 var2 = new MioType0231("Search", "");
      var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(() -> {
         if (!((String)var2.getValue()).isEmpty()) {
            var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT("");
         }
      });
      return var2;
   }
}
