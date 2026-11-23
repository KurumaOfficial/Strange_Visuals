package me.mioclient;

import net.minecraft.client.util.math.MatrixStack;

public abstract class MioType0618 extends MioType0797 {
   private static final String m$$WomvDL88MaeOYdcXrkeY8OwqsohLeOCUgp6KClk8wLBiMcXzTRvbWSlkauNZZUmjGq82loVQRKSLzeEqJUvRj1Hd7Xsl1xTwq = "descriptions.settings.%s.%s";
   protected final MioType1456 m$$PyaCt4MSlaNQoeJLHTbDEj3NJ4hASkbQbdoCqOk6vKGkQHEK05viOEwBenHonEQF8RlmVFr2Hsf03r4swxzHIewG3ViSHdqJl = new MioType1456();
   protected final MioContract0389 m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo;
   protected final MioType0042 m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP;
   private boolean m$$9W4vqbxMCmdu4VvAASJaUPn3uj6SNPpwi8RQkPLeItNoyOmQU1neDa0KiCNINjsOONYJuH71Ei1WKeubSjCNyWI94Y2gyPG0r;
   private long m$$vcRxjX1kS7nlcYNBkeSJHZUHhk4KExB9WXjufJlXJag4n3RVVA4Ya2JhZceSoyX5Ey6D2E3B8tll1WJ9CJdxpflACf6sKylu1;
   public boolean m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC;

   public MioType0618(MioType0051 var1, MioType0042 var2) {
      this(var1, () -> false, var2);
   }

   public MioType0618(MioType0051 var1, MioContract0389 var2, MioType0042 var3) {
      super(var1, 0);
      this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo = var2;
      this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP = var3;
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      if ((Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$XazyC52cxQuLeailsu15ywkUm1YWgD37a64jGhNGdWp1ryxW43xconGjOTz4MCIc23egvmAHs4H1N0sSu1sn5RTXEhM5uNYJS
            .getValue()
         && (Boolean)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$F49ynaHbVenyF0ReXEoWQVR6Cf3anWcn6vGKRDMqd67YFfbrAl0xsguilPUPnBbZiLduqTQoyTXgi681euYhWPR3cVwRURQZR
            .getValue()
         && this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4)
         && this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo instanceof MioType0074 var6) {
         String var10 = var6.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(306892477).getConfigName();
         String var8 = this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getConfigName();
         String var9 = MioClient.m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq
            .m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf(
               "descriptions.settings.%s.%s".formatted(var10, var8), -1038463544
            );
         if (var9 != null) {
            MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
               .m$$ZXHSUsr5LLr6ZlQRn7UDZAv3vhZyAs0GJ4DyGcfwGydPuL8ZQZZN8F3V8IP33Bzv9kCXGTQc2ZrNXicpyZGddwMpaqjpNFlmY(var9, -1078539480);
         }
      }

      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      return !this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(-198902423)
         ? 0
         : this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
   }

   public MioContract0389 m$$XMhFIyEvLExqltgXlWUcHRt6KPlTeZNS8vrSlcfp21Ml4X5MOL8nTdtXVZcgixSKAqZjN9xHT6PToS2EI2BhUGs8OmbXo2XSP() {
      return this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo;
   }

   public MioType0042 m$$fQoBlk1VyTVhysaKppCw9OUdq8LzQZFXyDAbCQor50RgbjP4LQ5o4lEqg7NidJOW5jSWoxcoC8nrLWEsGYAWUutYASdqLbPew() {
      return this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP;
   }

   public boolean m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM() {
      boolean var1 = !this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(-198902423)
         || this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo.isClosed();
      if (var1) {
         this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.m$$47aCwVYWtJlPaSJLQOs3vo5RlcrQLCAne0LYmj06Lr95dfcVV5KKq4V0zVcllE5jxfgKyTs24B3HD8AbF1pM7K5p5Nw41C2sI = false;
      }

      return var1;
   }

   protected void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, String var2, Runnable var3
   ) {
      var1.push();
      this.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var2)
      );
      float var4 = -this.m$$PyaCt4MSlaNQoeJLHTbDEj3NJ4hASkbQbdoCqOk6vKGkQHEK05viOEwBenHonEQF8RlmVFr2Hsf03r4swxzHIewG3ViSHdqJl
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182);
      boolean var5 = var4 != 0.0F && !(this instanceof MioType1583);
      if (var5) {
         MioType0074 var6 = (MioType0074)this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo;
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1636.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm(),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + var6.m$$lPOOFWzAZf0YbhWWClYfDLv4lLZ8Zg0YGdkuPIEYMhWLe7W0q45nK5nuOE6mgSRCIJlkKXNYj4XWxbryOx5PwrJQxttyabr6s(),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm(),
            var6.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
         );
      }

      var1.translate(var4, 0.0F, 0.0F);
      var3.run();
      if (var5) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1636.m$$u3oNiiYo1UunB9vBY6XHFmZT8RcQ1bPnFA59U0IqEVoG4sDVFePecTU21zpWNJxlnGmjsND7NZd7bfCGw80aA2fuwgmfEM1F0();
      }

      var1.pop();
   }

   private void m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(float var1) {
      if (var1
         <= this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - 4) {
         this.m$$PyaCt4MSlaNQoeJLHTbDEj3NJ4hASkbQbdoCqOk6vKGkQHEK05viOEwBenHonEQF8RlmVFr2Hsf03r4swxzHIewG3ViSHdqJl
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(0.0F, 237143255);
      } else {
         if (this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI) {
            if (!this.m$$9W4vqbxMCmdu4VvAASJaUPn3uj6SNPpwi8RQkPLeItNoyOmQU1neDa0KiCNINjsOONYJuH71Ei1WKeubSjCNyWI94Y2gyPG0r) {
               this.m$$vcRxjX1kS7nlcYNBkeSJHZUHhk4KExB9WXjufJlXJag4n3RVVA4Ya2JhZceSoyX5Ey6D2E3B8tll1WJ9CJdxpflACf6sKylu1 = System.currentTimeMillis();
            }

            if (System.currentTimeMillis() > this.m$$vcRxjX1kS7nlcYNBkeSJHZUHhk4KExB9WXjufJlXJag4n3RVVA4Ya2JhZceSoyX5Ey6D2E3B8tll1WJ9CJdxpflACf6sKylu1 + 750L) {
               this.m$$PyaCt4MSlaNQoeJLHTbDEj3NJ4hASkbQbdoCqOk6vKGkQHEK05viOEwBenHonEQF8RlmVFr2Hsf03r4swxzHIewG3ViSHdqJl
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1
                        - (
                           this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                                 .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                              - 4
                        ),
                     500L
                  );
            }
         } else {
            this.m$$PyaCt4MSlaNQoeJLHTbDEj3NJ4hASkbQbdoCqOk6vKGkQHEK05viOEwBenHonEQF8RlmVFr2Hsf03r4swxzHIewG3ViSHdqJl
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(0.0F, 500L);
         }

         this.m$$9W4vqbxMCmdu4VvAASJaUPn3uj6SNPpwi8RQkPLeItNoyOmQU1neDa0KiCNINjsOONYJuH71Ei1WKeubSjCNyWI94Y2gyPG0r = this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI;
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
      }
   }

   protected MioType1029 m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW() {
      return MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043);
   }
}
