package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class MioType0847 extends MioType0797 {
   private final MioType1557 m$$jrAO829mQuZoz1MiA4aoVZyapDvmBPWpSyVkhEgkq2Qhn30oGWVcOTqcnYHLjmoWTtHlsIy1WPNdghR3PmQE4dMfYdkSTweLq = new MioType1557(
      () -> 4.0F
         * this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$TQSN0mIoVdP08TRQ6yb8Fu4qMB8TmT83lFnTGssFzrR2sFt5buODrihNSdXNkFYpa7E3wQD1EynUIohnuWNoEwyIMVJ1IEcC9(1947206623),
      false
   );
   private final MioType1557 m$$q8vDuyscqM3zF55v2zs8zLMzWCfHlUqrhFmuOpSJ7qHhXV2nKrZnk2UJGBENAR7c8C3Eb8PrAd3rid8IYI6qM0pGxZsi0TXhS = new MioType1557(
      () -> 4.0F
         * this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$TQSN0mIoVdP08TRQ6yb8Fu4qMB8TmT83lFnTGssFzrR2sFt5buODrihNSdXNkFYpa7E3wQD1EynUIohnuWNoEwyIMVJ1IEcC9(1947206623),
      false
   );
   private final MioType0284 m$$nqOfS4FzlfpvlqlEVcvlculEPFH1E2S7m4NgPeNoWUPLQcInBcKYBY54Lt0UapgW3hWJXwgj7bgwki8eZKl2wmVrGxt6LEx0D;
   private boolean m$$jAvE5odfwhxXExcZGW9K4c078ceorVRNdOCbqvxty6jfYNRHvXjyR0SV4vziVPUeLR39rkoKDMuSgmIRS5GcYCb0KFH9T9VyK;
   private ItemStack m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX;
   private ItemStack m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3;

   public MioType0847(MioType0678 var1, MioType1625 var2) {
      super(var1);
      this.m$$nqOfS4FzlfpvlqlEVcvlculEPFH1E2S7m4NgPeNoWUPLQcInBcKYBY54Lt0UapgW3hWJXwgj7bgwki8eZKl2wmVrGxt6LEx0D = var1.m$$BS77NSa3evRtw67tDBBvKOvIfUDf6hQwXK3BHef2FYHGEl4EY1yRsd9toO3FCkdLwQIEhdAefWornZB6HxJLmsctA83JHZYzx(
         1918279986
      );
      this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX = var2.b().getDefaultStack();
      this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3 = var2.c().getDefaultStack();
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX.isOf(Items.EMERALD)
            ? this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3
            : this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX,
         var2
      );
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
      var1.push();
      var1.translate(
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 1,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
         0.0F
      );
      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1,
         this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX,
         1.0F,
         -Math.round(
            this.m$$jrAO829mQuZoz1MiA4aoVZyapDvmBPWpSyVkhEgkq2Qhn30oGWVcOTqcnYHLjmoWTtHlsIy1WPNdghR3PmQE4dMfYdkSTweLq
               .m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD()
         ),
         0.0F
      );
      MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1,
         this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - 4
            - 16,
         -Math.round(
            this.m$$q8vDuyscqM3zF55v2zs8zLMzWCfHlUqrhFmuOpSJ7qHhXV2nKrZnk2UJGBENAR7c8C3Eb8PrAd3rid8IYI6qM0pGxZsi0TXhS
               .m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD()
         ),
         0.0F
      );
      float var6 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(">");
      MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            ">",
            (
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - var6
               )
               / 2.0F,
            4.0F,
            -1
         );
      MioType1216 var7 = MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 2,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
         16.0F,
         16.0F,
         -1632228768
      );
      if (var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)) {
         this.m$$nqOfS4FzlfpvlqlEVcvlculEPFH1E2S7m4NgPeNoWUPLQcInBcKYBY54Lt0UapgW3hWJXwgj7bgwki8eZKl2wmVrGxt6LEx0D
            .m$$ykdUT8P2mfEeQLYDwj2dDxr1vjOLl9OYnaeefJA0Za5Oy5YA5LCrQQ5o5japDTDBHtT5exUi9n9VhilreOPZAg7z5kXe1S1Nl(
               this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX, -2026448185
            );
         this.m$$jrAO829mQuZoz1MiA4aoVZyapDvmBPWpSyVkhEgkq2Qhn30oGWVcOTqcnYHLjmoWTtHlsIy1WPNdghR3PmQE4dMfYdkSTweLq
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(true, 612736200);
      } else {
         this.m$$jrAO829mQuZoz1MiA4aoVZyapDvmBPWpSyVkhEgkq2Qhn30oGWVcOTqcnYHLjmoWTtHlsIy1WPNdghR3PmQE4dMfYdkSTweLq
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(false, 612736200);
      }

      MioType1216 var8 = MioType1216.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
            + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - 2
            - 16,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
         16.0F,
         16.0F,
         -1632228768
      );
      if (var8.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)) {
         this.m$$nqOfS4FzlfpvlqlEVcvlculEPFH1E2S7m4NgPeNoWUPLQcInBcKYBY54Lt0UapgW3hWJXwgj7bgwki8eZKl2wmVrGxt6LEx0D
            .m$$ykdUT8P2mfEeQLYDwj2dDxr1vjOLl9OYnaeefJA0Za5Oy5YA5LCrQQ5o5japDTDBHtT5exUi9n9VhilreOPZAg7z5kXe1S1Nl(
               this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3, -2026448185
            );
         this.m$$q8vDuyscqM3zF55v2zs8zLMzWCfHlUqrhFmuOpSJ7qHhXV2nKrZnk2UJGBENAR7c8C3Eb8PrAd3rid8IYI6qM0pGxZsi0TXhS
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(true, 612736200);
      } else {
         this.m$$q8vDuyscqM3zF55v2zs8zLMzWCfHlUqrhFmuOpSJ7qHhXV2nKrZnk2UJGBENAR7c8C3Eb8PrAd3rid8IYI6qM0pGxZsi0TXhS
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(false, 612736200);
      }

      this.m$$jrAO829mQuZoz1MiA4aoVZyapDvmBPWpSyVkhEgkq2Qhn30oGWVcOTqcnYHLjmoWTtHlsIy1WPNdghR3PmQE4dMfYdkSTweLq
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      this.m$$q8vDuyscqM3zF55v2zs8zLMzWCfHlUqrhFmuOpSJ7qHhXV2nKrZnk2UJGBENAR7c8C3Eb8PrAd3rid8IYI6qM0pGxZsi0TXhS
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, 0.0F, 0.0F, 32.0F, this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci() - 0.5F, true
      );
      var1.translate(
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - 34,
         0.0F,
         0.0F
      );
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1, 0.0F, 0.0F, 32.0F, this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci() - 0.5F, false
      );
      var1.pop();
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3) && (var5 == 0 || var5 == 1)) {
         if (this.m$$jAvE5odfwhxXExcZGW9K4c078ceorVRNdOCbqvxty6jfYNRHvXjyR0SV4vziVPUeLR39rkoKDMuSgmIRS5GcYCb0KFH9T9VyK) {
            this.m$$jAvE5odfwhxXExcZGW9K4c078ceorVRNdOCbqvxty6jfYNRHvXjyR0SV4vziVPUeLR39rkoKDMuSgmIRS5GcYCb0KFH9T9VyK = false;
         } else {
            int var6 = (int)(var1 - this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687));
            MioType0556 var7;
            if (var6
               < this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                  / 2) {
               var7 = this.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5, true);
               var7.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                     - var7.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     - 4,
                  994767074
               );
               var7.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090), -391023049
               );
            } else {
               var7 = this.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5, false);
               var7.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
                     + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                     + 4,
                  994767074
               );
               var7.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090), -391023049
               );
            }

            this.m$$jAvE5odfwhxXExcZGW9K4c078ceorVRNdOCbqvxty6jfYNRHvXjyR0SV4vziVPUeLR39rkoKDMuSgmIRS5GcYCb0KFH9T9VyK = true;
            ((MioType0380)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen)
               .m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330)
               .add(var7);
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, float var2, float var3, float var4, float var5, boolean var6
   ) {
      MioType1557 var7 = var6
         ? this.m$$jrAO829mQuZoz1MiA4aoVZyapDvmBPWpSyVkhEgkq2Qhn30oGWVcOTqcnYHLjmoWTtHlsIy1WPNdghR3PmQE4dMfYdkSTweLq
         : this.m$$q8vDuyscqM3zF55v2zs8zLMzWCfHlUqrhFmuOpSJ7qHhXV2nKrZnk2UJGBENAR7c8C3Eb8PrAd3rid8IYI6qM0pGxZsi0TXhS;
      Color var8 = (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
         .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
         .getValue();
      int var9 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var8, 0);
      int var10 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var8, var7.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD() * 0.2F
      );
      if (var6) {
         MioType0235.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            var1, var2, var3, var4, var5, var10, var9
         );
      } else {
         MioType0235.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
            var1, var2, var3, var4, var5, var9, var10
         );
      }
   }

   private MioType0556 m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(int var1, boolean var2) {
      ItemStack var3 = this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3;
      if (var2) {
         var3 = this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX;
      }

      return var1 != 0 && !var3.isOf(Items.EMERALD) ? new MioType1242(this, var2) : new MioType1012(this, var2);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, MioType1625 var2) {
      for (MioType1021 var4 : ((java.util.List<me.mioclient.MioType1021>) (java.util.List) (var2.e()))) {
         var1.addEnchantment(
            MioType1060.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(var4.a(), 1556757632), var4.b()
         );
      }
   }

   @Override
   public int m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci() {
      return 16;
   }

   public ItemStack m$$OSViEXUrTcT5g2gSM1loPPDsCaR4yhuglOhakE2nahaWjnHpEooxZVHMszQAkYXDNiNUJizCYwW6RqZnGyWQZslKDHW40Itsf(int var1) {
      return this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX;
   }

   public ItemStack m$$E0z2RICahQfXa4OPxFH9mcaTKdc8tleUpiufPsU38btSefC4WkLH2ciOSdcaM9pwpOjyglDyx6l03HKZcMNpbPbtzBP2uZyzN(int var1) {
      return this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3;
   }

   public void m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(ItemStack var1, int var2) {
      this.m$$orBgLpnxgaM1xwZn1KncuiMNrt7GNhB2zAbvuqcnRQjTArtxjFVntK3l5589E40hU6pkB3NIaEvp3IbDf7CiWy3M6ZvBLlumX = var1;
   }

   public void m$$BIFPbMQKtDGViRd5w1Tgr2hQcGccQSQm6In3Ni6y6B4kQHEu2MezwWu8RPFyVg7Ysbv7BmHyGaxXLLw3zHsNXwNhLgjYjbXr6(ItemStack var1, int var2) {
      this.m$$b6hNg3RqBcJjO3paa8ngTA51cuu0bRne8gwOV8ANs5sQc9QNLdeioimZ9FOKys91hXk3toCYFc6aMHwhBd19heQNvy1Zrs3j3 = var1;
   }

   public void m$$jWzI4hhtSBA6FRtoXCcqknWT3aFLwJ7gXQM0eCyeQn4Vb7PdfC7gLUPVIGRmkPBIUwe1xRk26wz8HQLfqB01IEacZQXSexCpI(int var1) {
      this.m$$jAvE5odfwhxXExcZGW9K4c078ceorVRNdOCbqvxty6jfYNRHvXjyR0SV4vziVPUeLR39rkoKDMuSgmIRS5GcYCb0KFH9T9VyK = false;
   }

   public boolean m$$mbUkC9sMLqYJWHY06VXzNwED2jHhKcQ4b7zPrJ54pOXwGq7WBc499EYIvrwKe3ypKmtgO8rkPZy911KKOwhxpZeLSroTPoqLL(int var1) {
      return this.m$$jAvE5odfwhxXExcZGW9K4c078ceorVRNdOCbqvxty6jfYNRHvXjyR0SV4vziVPUeLR39rkoKDMuSgmIRS5GcYCb0KFH9T9VyK;
   }
}
