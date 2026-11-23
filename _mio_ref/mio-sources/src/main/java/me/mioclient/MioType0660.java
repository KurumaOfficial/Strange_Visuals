package me.mioclient;

import java.util.ArrayList;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class MioType0660 implements MioContract0271, MioContract1416 {
   private static HUDModule m$$77jJWQN8IIEOgMEQhBoXXLgq03S9ahx5N52zgcwP66iiWA3rK14Jw1MdHXgwwLqJJ7AwlZFLIlzwkL55NZkn89BW2EQwH0gPE;
   private final List m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS = new ArrayList();
   private final MioEnum1753 m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl;
   private static int protectionSeed = -1695984517;

   public MioType0660(MioEnum1753 var1) {
      this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl = var1;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      var1.push();
      if (this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl != MioEnum1753.NONE) {
         this.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var1, 177282803);
      }

      for (int var6 = 0; var6 < this.m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS.size(); var6++) {
         MioType0883 var7 = (MioType0883)this.m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS.get(var6);
         var7.m$$OUiIQRrv0x37lfTosbNsq2LL3srHHkUGKTbDE1wHdz6NByzdvL7QlVmhBLoAPNOuNmCcIITopZBqtrM1IYJJkBJJ63fDHcuF1();
         float var8 = var7.m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf();
         boolean var9 = var7.m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J() || var8 > 0.0F;
         float[] var10;
         if (!var9) {
            var10 = new float[2];
         } else {
            var10 = var7.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW();
         }

         var7.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var10);
         if (this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl != MioEnum1753.NONE) {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var10, var6);
         } else {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var10);
         }

         this.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var8, 1529606946);
         if (var9) {
            MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, var8);
            var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
            this.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var8, 1529606946);
            MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(1.0F, 1.0F, 1.0F, 1.0F);
         }

         if (var6 < this.m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS.size() - 1
            && this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl != MioEnum1753.NONE
            && this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl
                     .m$$Sy4V2Jv8AhRmIzc7WRNNXC3SayudytBofmorh2c5Qn4RVQrycFuShuR8GzjocEXZJF1grhoCWkPmpqaS526bPYZMx54LCCJ5j()
               )
               == 1) {
            ((MioType0883)this.m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS.get(var6 + 1))
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  var7.m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() + var10[1], true
               );
         }
      }

      var1.pop();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0883 var1, float[] var2, int var3) {
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var2[0],
            this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl
               .m$$VCaNFt5gjxCzH67bbURizbutuKYq7Ll6xRkYY7qQyCDBSJi0NLlj7RyjL27ck2oNMbZF5eKkXQ0sb5IaWsPjhFBs7MVigXhrX()
         ),
         true
      );
      if (var3 == 0) {
         var1.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var2[1],
               this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl
                  .m$$VCaNFt5gjxCzH67bbURizbutuKYq7Ll6xRkYY7qQyCDBSJi0NLlj7RyjL27ck2oNMbZF5eKkXQ0sb5IaWsPjhFBs7MVigXhrX(),
               this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl
                  .m$$Sy4V2Jv8AhRmIzc7WRNNXC3SayudytBofmorh2c5Qn4RVQrycFuShuR8GzjocEXZJF1grhoCWkPmpqaS526bPYZMx54LCCJ5j()
            ),
            true
         );
      } else if (this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl == MioEnum1753.BOTTOM_LEFT
         || this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl == MioEnum1753.BOTTOM_RIGHT) {
         var1.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            ((MioType0883)this.m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS.get(var3 - 1))
                  .m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK()
               - var2[1],
            true
         );
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0883 var1, float[] var2) {
      MioEnum0112 var3 = var1.m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9();
      MioEnum1697 var4 = var1.m$$BIdsRRY56rL2YgkPB6ddLpkTMPMQW5hHv5gx53MBEP8LEJzzWrOdCcmHzw1jZz4gywO23o9VrmGjPNFwMGgpWjRevfUQT1WpC();
      if (var3 != MioEnum0112.FREE) {
         var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2[0], var3), true
         );
      }

      if (var4 != MioEnum1697.FREE) {
         var1.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2[1], var3, var4), true
         );
      }
   }

   private void m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(float var1, int var2) {
      if (!MioType0883.m$$xCvP2THCoFbeah3KVE6C9wiT4qTNzTp7f8Uq27osY0OE4IXwBhtGRbkCkMNtjiZRCh3ds6Pudan79SQ7R1r0huko9bFosCfYA
         && var1
            != Float.intBitsToFloat(
               ((-29185702 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
                  - ((protectionSeed ^ var2) & 0xFF)
            )) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      }
   }

   private void m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(MatrixStack var1, int var2) {
      var1.translate(
         ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$nWEDpobu8qmJVuXIN1D83A6FRt0cbiW4OqNTRNkHge4v7vuo9y2nCCyGrm7gN77GVPBjjPlD8GckQ8kD49bHnVVDVfh9Ej3t5(
               Integer.reverse((-1881035909 ^ var2 << 3) + 10152276 ^ var2) - protectionSeed
            )
      );
   }

   public MioEnum1753 m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(int var1) {
      return this.m$$oSIVVEvcqV2pNtKVBubtyv5pv3g5wmM2je5Au2lOuXzUlOVp7ghKBJj5tcZUc32iet9LXZ5eOTaDtMXF3NCICOtdlyRcyCHSl;
   }

   public List m$$wi7x5L8HattSnstproLtQMSD2Jmxs7ZgBtRadEeDqhMJr0cNspuY7UYFdrOgOEkl2nBpkxFSjZOwmuv8Zemq75tnccZchrprB(int var1) {
      return this.m$$YJUnQaFynpBUKLS0u0LiKoEgIs54l3Rsh9G3Uq2P3iVO86aSd307ceF9AS1xVwl2GI8jkCO8uTA3m5i4pUDwudKPFfHOPlWJS;
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1697 var1) {
      return var1 == MioEnum1697.BOTTOM ? -1 : 1;
   }

   private float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var1, MioEnum0112 var2) {
      return switch (MioTypeEnumSwitches12.m$$rJrjc2DlfKdJyqJ8l1d03gGOVxtVXWZKA2fc4z4ejft9vstoPD5ScnM8QcRAPZKyaSnpojE03p6IijA4SMOErhFUYcXdZtnkf[var2.ordinal()]) {
         case 1 -> ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(1175070475);
         case 2 -> m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth()
            - var1
            - ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(1175070475);
         case 3 -> m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth() / 2.0F
            - var1 / 2.0F;
         default -> throw new IllegalStateException(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var2))
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("Unexpected value: \u0001")
         );
      };
   }

   private float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      float var1, MioEnum0112 var2, MioEnum1697 var3
   ) {
      return switch (MioTypeEnumSwitches12.m$$0lW3GAg7yPwz5gLx4pWBMPrSBbV6W2aiRoPMFkIdaS0nuDmhr10g1y3eA8Yuviyyb8C8FL5W5MfR9XEjqW4rAQGcu6guHpLaz[var3.ordinal()]) {
         case 1 -> ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(-1740968102)
            + (
               var2 == MioEnum0112.RIGHT
                  ? ((HUDModule)NativeBridge.module(HUDModule.class))
                     .m$$FwR7V0zuBCrkpKw8Fj0ic8fBomghmaKrUn8uUXWSAbJePv7NDmAglkFpikB1pTp9gJ67gFIdCKmKemuZiYifMaSoqFaLmBPcE(-489206251)
                  : 0.0F
            );
         case 2 -> m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight()
            - var1
            - this.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(var2 == MioEnum0112.RIGHT, -444504420);
         case 3 -> (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight() - var1)
            / 2.0F;
         default -> throw new IllegalStateException(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var3))
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("Unexpected value: \u0001")
         );
      };
   }

   private float m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(boolean var1, int var2) {
      float var3 = var1
         ? ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$yicrfIgJooQghZqnKslY47sjFmrCPo5N1WfwjQsWiYMc9ZBblNxdiJfvua8gFPfB6SNfCNbD81jS6Q2GYK3zerfN24YC85eWw(
               Integer.reverseBytes(((1940715949 + (protectionSeed - var2) >>> 6 | 1940715949 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2)
                  ^ protectionSeed
            )
         : ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$seykG4dGcf9PuyAn5WzBbBx8hPRuxQzYRomh5xCo8mO7z1eBAmYWSXjZ9FIy2D1cRj7Be7kn8gXrZWnepAh7ZxFfafDQXO6xq(-122348928 - (1695984516 | var2) ^ var2 >>> 1);
      return MathHelper.clamp(
         ((HUDModule)NativeBridge.module(HUDModule.class))
               .m$$RWSmMUJWOiq9IzOqAfj51hRLl5Vgq6REYJFBUyeTPwmRckDjFTKKTHiskAaSDSkOCpSMZRpfbgfa4R2RU2bDuKfdRuXskE1mx(
                  ((1163704354 + var2 >>> 15 | 1163704354 + var2 << 17) ^ var2 >>> 4) - protectionSeed
               )
            + var3,
         0.0F,
         Float.intBitsToFloat(
            ((1055405202 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var2) & 0xFF)
         )
      );
   }
}
