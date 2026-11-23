package me.mioclient;

import java.awt.Color;
import java.util.Collections;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.util.math.MatrixStack;

public class MioType0983 extends MioType0883 {
   private static HUDModule m$$C2WpVUSAUqHBG9hvvhL9WPL8st883xTCT1TCcXetE7mP5pFhm3rPjqANF49pmCTYEMVHIKYHjhBQ7RYvJqtEFlu3kiXh3gxNG;
   private final List m$$G1XoBexoNxlCcDxZ2BJifxAaEtlguSyAG6tJmpj3bK08WsU4dOOdkFVGVsIuzW5ORyi4bAelZPJZPZG0BObYGbbluk91zBmq3;

   public MioType0983(MioType1768 var1, MioType1532 var2) {
      this(var1, Collections.singletonList(var2));
   }

   public MioType0983(MioType1768 var1, List var2) {
      super(var1);
      this.m$$G1XoBexoNxlCcDxZ2BJifxAaEtlguSyAG6tJmpj3bK08WsU4dOOdkFVGVsIuzW5ORyi4bAelZPJZPZG0BObYGbbluk91zBmq3 = var2;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      float var6 = ((HUDModule)NativeBridge.module(HUDModule.class))
         .m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(2046736569);
      float var7 = this.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(
         this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() * var6
      );
      boolean var8 = true;

      for (MioType1532 var10 : ((java.util.List<me.mioclient.MioType1532>) (java.util.List) (this.m$$G1XoBexoNxlCcDxZ2BJifxAaEtlguSyAG6tJmpj3bK08WsU4dOOdkFVGVsIuzW5ORyi4bAelZPJZPZG0BObYGbbluk91zBmq3))) {
         float var11 = MioType1663.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
            var10.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf(1828697553), -1969394801
         );
         if (var11 != 0.0F) {
            var1.push();
            Color var12 = this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var10);
            float var13 = var10.m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB
                  .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2()
               * var6;
            float var14 = var13 * (1.0F - var11);
            var1.translate(
               this.m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(var13)
                  - var14 * this.m$$4k4LrI0s75U0LIFBcbyfDmIYqQ634Rzp4dre4uMVDkym1VI3qQExeKLF84zo0FsjIpvgfRMnWgCnx1jVMaeAqik1qhVKMcERT(),
               var7,
               0.0F
            );
            var1.scale(var6, var6, 1.0F);
            var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               0.0F,
               0.0F,
               var12,
               ((HUDModule)NativeBridge.module(HUDModule.class))
                  .m$$c7RugVqhpIje65xZvkOkWCi1YTlYJuqeBD3KavxlIu1PS31nHwKHmjLtzk3CejgtmXGqkRV9IlyUa5Eu39zGigRMP10Ilt8AC(207359058)
            );
            var7 += (this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() * var11 + 1.0F)
               * this.m$$JwLUFDPOuDLoDEOVSuh0r0uOoLAHmHtr5pkA7WxiU9M3B4y4sMBRJyVSpgF4IlyILXsDlBmJaEv64S2mZUmr8yyddZHEZ1UbJ()
               * var6;
            var1.pop();
         }
      }
   }

   @Override
   public float[] m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW() {
      boolean var1 = true;
      float var2 = 0.0F;
      float var3 = 0.0F;

      for (MioType1532 var5 : ((java.util.List<me.mioclient.MioType1532>) (java.util.List) (this.m$$G1XoBexoNxlCcDxZ2BJifxAaEtlguSyAG6tJmpj3bK08WsU4dOOdkFVGVsIuzW5ORyi4bAelZPJZPZG0BObYGbbluk91zBmq3))) {
         var5.m$$JmmPsjbToKMJwYshQGtUtJWMPbVrcd6pQLR9Mo7kTLlO2eKF0JZsBZV1r796j6IipXxI5ZYPCv091iZoox0MPVpkVAM1tWs4E(-1608709664);
         if (var5.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf(1828697553) != 0.0F) {
            float var6 = MioType1663.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(
               var5.m$$yJ2fMie2GMSsreaBAtATYuRGBHFklZiD8PF6WvNmvSEV8HDwFbuqxeNO9cB37wbOk6bjgiXL3SoZq6HjmrP8XXjaZbKp8jGCf(1828697553), -1969394801
            );
            float var7 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                  var5.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(-1920533816).getString()
               );
            var2 += this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() * var6 + 1.0F;
            if (var7 > var3) {
               var3 = var7;
            }
         }
      }

      if (!m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA && var3 == 0.0F) {
         var3 = 50.0F;
         var2 = this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      }

      var3 *= ((HUDModule)NativeBridge.module(HUDModule.class))
         .m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(2046736569);
      var2 *= ((HUDModule)NativeBridge.module(HUDModule.class))
         .m$$Y2Ci9YjzHLiOT6xJIHBy2XluTe7Ma1hE7EbTY5VPRjEarhFjtxDO78IdyuculUiLVxSXTXxKRmEZHZpUH8dLF9eSdxHaaNdV0(2046736569);
      return new float[]{var3, var2};
   }

   public List m$$ZiufGPQMHjxeoVGFbS9jSaeHVIM8O8D49OMfNXNE9mJStuxCYvFdo7pprVCYJnRF7RDJglokm4iT0f9FFRZKIkrXu3GvxJqPn() {
      return this.m$$G1XoBexoNxlCcDxZ2BJifxAaEtlguSyAG6tJmpj3bK08WsU4dOOdkFVGVsIuzW5ORyi4bAelZPJZPZG0BObYGbbluk91zBmq3;
   }

   public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var1, MioType1532 var2) {
      return this.m$$l8OZJgTbXYukG0LhBejTRmj9FTldCIUysf59T4icbEjNAbiv12fKr5OFYCYE14exreX1k93UtSfJmkJbzYZHMVYfgluUzO2LX
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1);
   }
}
