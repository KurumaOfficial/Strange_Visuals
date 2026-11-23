package me.mioclient;

import java.awt.Color;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0417 implements MioContract1193 {
   PROGRESS("Progress") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SpeedMineModule var1, float var2) {
         float var8 = var2;
         SpeedMineModule var7 = var1;
         MioEnum0417 var6 = MioEnum0417.CUSTOM;
         Color[] var3 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8);
         Color[] var10000 = new Color[2];
         Color var9 = var3[0];
         var10000[0] = new Color(0.8F, 0.0F, 0.0F, var9.getAlpha() / 255.0F);
         Color var10 = var3[1];
         var10000[1] = new Color(0.8F, 0.0F, 0.0F, var10.getAlpha() / 255.0F);
         Color[] var4 = var10000;
         if (var2 <= 0.8F) {
            return var4;
         }

         var2 = (0.2F - (1.0F - var2)) / 0.2F;
         float var16 = 0.8F - var2;
         float var12 = 0.0F;
         float var11 = var16;
         float var5 = Math.max(var11, var12);
         var10000 = new Color[2];
         float var10006 = var2 * 0.8F;
         Color var13 = var3[0];
         var10000[0] = new Color(var5, var10006, 0.0F, var13.getAlpha() / 255.0F);
         var10006 = var2 * 0.8F;
         Color var14 = var3[1];
         var10000[1] = new Color(var5, var10006, 0.0F, var14.getAlpha() / 255.0F);
         return var10000;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   },
   CUSTOM("Custom") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SpeedMineModule var1, float var2) {
         Color[] var10000 = new Color[2];
         MioType0042 var3 = var1.m$$YLeRi3dm1RNsrMzRTcUXsfrdjxOq6rdvhRrFBCTWrf2WpN7QRp1Y1hdljmUaKFU1qhxW6kAP3nGP7DXdnPDw0FgozaB0ODodA;
         var10000[0] = (Color)var3.getValue();
         MioType0042 var4 = var1.m$$9qHnt1miZf61UTCMM38XdwPkkntdX8U2JSEi1Stqe9aoIqlD3oeJQw1KMCVX2C5Wd83I3xc7EKlKuDhAAIyIL4yjGpaTN7PZn;
         var10000[1] = (Color)var4.getValue();
         return var10000;
      }
   };

   private final String m$$ckkYZfumtFUZSFE3JmiVcGMpkVj5UpH1CEdBSWsltOKeU4HxJXPgfbjvihZubgYi3cxApEJ6S0RwvrQSVQFPF6npBD8Ab0S7t;

   MioEnum0417(String var3) {
      this.m$$ckkYZfumtFUZSFE3JmiVcGMpkVj5UpH1CEdBSWsltOKeU4HxJXPgfbjvihZubgYi3cxApEJ6S0RwvrQSVQFPF6npBD8Ab0S7t = var3;
   }

   @Override
   public String getName() {
      return this.m$$ckkYZfumtFUZSFE3JmiVcGMpkVj5UpH1CEdBSWsltOKeU4HxJXPgfbjvihZubgYi3cxApEJ6S0RwvrQSVQFPF6npBD8Ab0S7t;
   }

   public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(SpeedMineModule var1, float var2) {
      return null;
   }

   // $VF: synthetic method
   private static MioEnum0417[] m$$OiEuAOlBz8oeR2CbZybPJw7mNT420GjPO3L1g7gRQvawoyX7rrhdDonqsHepmsdHf5RNBITsQ6dhuztxpWLyUx9eWoajVFKrB() {
      return new MioEnum0417[]{PROGRESS, CUSTOM};
   }
}
