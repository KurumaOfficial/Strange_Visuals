package me.mioclient;

import java.awt.Color;

public enum MioEnum0566 implements MioContract1193, MioContract1424 {
   BOTH("Both") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1) {
         Color[] var10000 = new Color[2];
         MioType0042 var2 = var1.m$$Tp1jt8w5e4srgt5wVSIwxYHT8mPk4psOwsaOw9SWeSDItxiy0P2pbeoWHwWKEalTVfXmLFc0KnYcuwGwZyNtnB0kz9HXywClL;
         var10000[0] = (Color)var2.getValue();
         MioType0042 var3 = var1.m$$Ndfwq8E1dmSPetyP6v2xsVk88u08A1XK9TCwdIlqZDxy0Vj9cmcd4Hik43la6pWCvEIRLtFHsrH2l0UL7F86P7vTYwn0Feonz;
         var10000[1] = (Color)var3.getValue();
         return var10000;
      }
   },
   FILL("Fill") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1) {
         Color[] var10000 = new Color[]{m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf, null};
         MioType0042 var2 = var1.m$$Ndfwq8E1dmSPetyP6v2xsVk88u08A1XK9TCwdIlqZDxy0Vj9cmcd4Hik43la6pWCvEIRLtFHsrH2l0UL7F86P7vTYwn0Feonz;
         var10000[1] = (Color)var2.getValue();
         return var10000;
      }
   },
   LINE("Line") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1) {
         Color[] var10000 = new Color[2];
         MioType0042 var2 = var1.m$$Tp1jt8w5e4srgt5wVSIwxYHT8mPk4psOwsaOw9SWeSDItxiy0P2pbeoWHwWKEalTVfXmLFc0KnYcuwGwZyNtnB0kz9HXywClL;
         var10000[0] = (Color)var2.getValue();
         var10000[1] = m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf;
         return var10000;
      }
   };

   private final String m$$1F8ctGp6g1ymfNt4lNKXcqiPtgAepLkATBRRAwiFtJ0WpkezxeWAr7aan2iJ06jM8v69gGrihJLK2c8YL1FSypCwCAeXFo0yC;

   MioEnum0566(String var3) {
      this.m$$1F8ctGp6g1ymfNt4lNKXcqiPtgAepLkATBRRAwiFtJ0WpkezxeWAr7aan2iJ06jM8v69gGrihJLK2c8YL1FSypCwCAeXFo0yC = var3;
   }

   @Override
   public String getName() {
      return this.m$$1F8ctGp6g1ymfNt4lNKXcqiPtgAepLkATBRRAwiFtJ0WpkezxeWAr7aan2iJ06jM8v69gGrihJLK2c8YL1FSypCwCAeXFo0yC;
   }

   // $VF: synthetic method
   private static MioEnum0566[] m$$CkNG4TvziiWIYk6CB4oU4388FsfSnxTJQnMzvIYi1eeFkwQ4NHXElRloHOXVvxxkZq0GO7A20RgifnDSPuUr3Lzh10IBnyeLi() {
      return new MioEnum0566[]{BOTH, FILL, LINE};
   }
}
