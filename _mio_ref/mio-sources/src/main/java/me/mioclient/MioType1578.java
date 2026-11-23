package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class MioType1578 extends MioType0618 {
   private final MioType0557 m$$UObF1ZlWaJDim5cpduKuJVpiRxnmxWsSZCOWaFaQ4Spjr5hKFPMqiyaLbgxM0957QKsFe2MURGOnUlHl0LJIXvyj72M49lnww = new MioType0557();
   private boolean m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa = false;
   private String m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY;
   private int m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = 0;
   private static int protectionSeed = -2083230626;

   public MioType1578(MioType0051 var1, MioContract0389 var2, MioType0042 var3) {
      super(var1, var2, (MioType0231)var3);
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
      } else {
         super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3) && var5 == 0) {
            this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = !this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC;
            if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
               if (this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                        .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447)
                     != null
                  && this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                        .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447)
                     != this) {
                  this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                     .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447)
                     .m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
               }

               this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this);
            } else if (this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                  .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447)
               == this) {
               this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(null);
            }

            this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = (String)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
               .getValue();
            if (this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY != null
               && !this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.isEmpty()) {
               this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                  .length();
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      if (this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC
            && this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                  .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447)
               == this) {
            this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(null);
         }

         this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
      } else {
         super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
         if (this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI) {
            MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.INPUT;
         }

         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm(),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
               + 0.5F,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687)
               + this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                  .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               - 1,
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                  + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                  + this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
               - 0.5F,
            (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
               .getValue()
         );
         if (this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY != null) {
            this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = MathHelper.clamp(
               this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt,
               0,
               this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length()
            );
         }

         if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
            var1.push();
            String var6 = this.m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe(1311493096);
            float var7 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                  new MioType1511()
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                           .substring(0, this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt)
                     )
                     .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001_")
               );
            if (var7
               > this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                  - this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm() * 2) {
               var1.translate(
                  this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
                           .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                        - this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm() * 2
                     - var7,
                  0.0F,
                  0.0F
               );
            }

            if (!this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.isEmpty()) {
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1,
                     this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY,
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 4,
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                        + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                        - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
                        + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
                     (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                        .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                        .getValue()
                  );
            }

            if (!var6.isBlank()) {
               MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1,
                     var6,
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 4
                        + MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                           .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                              this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                                 .substring(0, this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt)
                           ),
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                        + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                        - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
                        + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
                     (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                        .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                        .getValue()
                  );
            }

            var1.pop();
         } else {
            String var8 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  (String)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()
               )
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getName()
               )
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001: \u0001");
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var8,
               () -> MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1,
                     new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           (String)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()
                        )
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getName()
                        )
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001: \u0001"),
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 4,
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                        + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                        - this.m$$ePQGDZYgyd1c0UCswXv9a8k4oZr4Y5DyelkxDCMnd3ADu9el4lgksBvjsmw9BsoYI67FbXF8ujMvXxcKVeoeRlwfGnPs5s3uv()
                        + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
                     (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
                        .m$$TsD0LOyYabeNz90fys330RDlNQGWMu1CGu2jg76YIHHFEpo2LqNPzN5st2zQdTbzC4la4nnpyWu6N4AvAy9U90FrOMEhh8zJa
                        .getValue()
                  )
            );
         }
      }
   }

   @Override
   public void m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(int var1) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
            MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
               .m$$l9h7AzKN90ZgpurBkX5J0iL5ZrEA7Yf3hWxoWQZJrq3mXsjgsHCujgtIKnA8qc0IPScX9ixh7NccjXpK6EkgBCLfp8yYfcIlC(-1217706016);
            switch (var1) {
               case 86:
                  if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)) {
                     this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = new StringBuilder(
                           this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                        )
                        .insert(
                           this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt,
                           m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard.getClipboard()
                        )
                        .toString();
                  }
                  break;
               case 256:
                  this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
                  break;
               case 257:
                  this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
                  this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        (Object)this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                     );
                  this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                     .length();
                  break;
               case 259:
                  if (this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length() == 0
                     || this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt == 0) {
                     return;
                  }

                  int var2 = this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt - 1;
                  if (this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt
                     == this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length()) {
                     this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                        .substring(0, this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length() - 1);
                  } else if (var2 >= 0
                     && var2 <= this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length()) {
                     this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = new StringBuilder(
                           this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                        )
                        .deleteCharAt(var2)
                        .toString();
                  }

                  this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt--;
                  break;
               case 262:
                  if (this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt
                     < this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length()) {
                     this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt++;
                  }
                  break;
               case 263:
                  if (this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt > 0) {
                     this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt--;
                  }
            }
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(char var1) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
            this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = new StringBuilder(
                  this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
               )
               .insert(this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt, var1)
               .toString();
            this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt++;
         }
      }
   }

   public void m$$6hDzbIiMZecLW1goAaDMdTS0UDvmy9IgRVKASsqrSgsZTNxRovoUFwDgeICZ4uMDosfr1wySN6UOGbRowuJN4kT32Q0ViqomP(int var1) {
      if (!this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
         this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = true;
         this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = (String)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .getValue();
      }
   }

   public String m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe(int var1) {
      if (this.m$$UObF1ZlWaJDim5cpduKuJVpiRxnmxWsSZCOWaFaQ4Spjr5hKFPMqiyaLbgxM0957QKsFe2MURGOnUlHl0LJIXvyj72M49lnww
         .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            500L, 926648779 - (2083230625 | var1) ^ var1 >>> 1
         )) {
         this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa = !this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa;
         this.m$$UObF1ZlWaJDim5cpduKuJVpiRxnmxWsSZCOWaFaQ4Spjr5hKFPMqiyaLbgxM0957QKsFe2MURGOnUlHl0LJIXvyj72M49lnww
            .reset(((2098760384 + var1 >>> 5 | 2098760384 + var1 << 27) ^ var1 >>> 8) - protectionSeed);
      }

      return this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa ? "_" : "";
   }

   public String m$$H0jxoBmvnCjwQQLq41YvdiHdfd3LDIBy9edaDQlHo2DKwJyxyz5wjzD0s8lt5beoGzvoUKJtPW1QdHktLJ6DCTzQCmHPNGR1B(int var1) {
      return this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC
         ? this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
         : (String)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue();
   }
}
