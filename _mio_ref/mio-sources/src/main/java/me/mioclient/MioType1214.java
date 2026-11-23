package me.mioclient;

import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.MathHelper;

public class MioType1214 extends MioType0618 {
   private static final NumberFormat m$$2emTbXK8VuJAuiUSFmnuid7MFBoUEcYkhfjxUvss3aOTU7Ru85w8o8OUjzJfzglwgkR6Stz6W5WpxisL9cdClyzkxOEv2QMw5 = NumberFormat.getNumberInstance();
   private final MioType0150 m$$PEwAkG4h7hHWTU5tQZWIzRyQQbOQjXcAXakQy5SN3TMfMx4W5Sr1TpeQ04qgFCaFYjfOM9vMlKgEQQqRRxZbz0rzdfl95nJ20 = new MioType0150(6.0F, false);
   private final MioType0557 m$$5UB8N9GyR8yd5lsE8l4bEmuVc50wfWW2O0lHZvQtusnJVHI5NgwhlSzOfbFuLSSAe5mJcOj3DlMBcJlRN4LQG6JcbshmsNSVe = new MioType0557();
   private int m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk;
   private int m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn;
   private boolean m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K;
   private boolean m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa = false;
   private float m$$yNFO9V6v9YJNous7gH71cfBqpvFnjcC2118UBHrXVJmUDGulgY5QoFQaXtTZnokKiePt5DXygk4zmYc1npMUGc6TA1ml52FDz;
   private String m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = "";
   private static int protectionSeed = 374075258;

   public MioType1214(MioType0051 var1, MioContract0389 var2, MioType0042 var3) {
      super(var1, var2, var3);
   }

   private static double m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(double var0) {
      BigDecimal var2 = new BigDecimal(var0);
      var2 = var2.setScale(4, RoundingMode.HALF_UP);
      return var2.doubleValue();
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      if (this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
      } else {
         super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
            && var5 == 0
            && this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc()) {
            if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
               this.m$$LbZzoxVpBhHxmk8bR3fpt5X2EewNJqlNAOSH9zhzaWLDpyCJVjd9INu07FU0dSMzgGQY6oAL0kIOxzB0UGOIEmLHk2JBr0Pei(1622168862);
            } else {
               this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K = true;
            }
         }

         if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
            && var5 == 1
            && this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc()) {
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
               this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                     .getValue())
                  .toString();
            } else if (this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                  .m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(1965474447)
               == this) {
               this.m$$LbZzoxVpBhHxmk8bR3fpt5X2EewNJqlNAOSH9zhzaWLDpyCJVjd9INu07FU0dSMzgGQY6oAL0kIOxzB0UGOIEmLHk2JBr0Pei(1622168862);
               this.m$$7rlcMqXbOHS0jMB5xVKMgPGFVyHJJtwhM8bgelp5Lq71GepDh7SmxX9bU1t021xmJsWZ72FxBtrzaSpfFkvbloIzEK1Ta38uW()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(null);
            }
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(double var1, double var3, int var5) {
      this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K = false;
   }

   @Override
   public void m$$nDArp4INhbbDeY63ZEO4LuqP9YJa5h3shU2J5aFHV1otuWhosmT2Frt07iBfuVE9YB6oLEVGL96DlxKCNwIBlQsY9xwqxrS8E(int var1) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC
            && this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc()) {
            switch (var1) {
               case 256:
                  this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
                  MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA(-264121043)
                     .m$$l9h7AzKN90ZgpurBkX5J0iL5ZrEA7Yf3hWxoWQZJrq3mXsjgsHCujgtIKnA8qc0IPScX9ixh7NccjXpK6EkgBCLfp8yYfcIlC(-1217706016);
                  break;
               case 257:
               case 335:
                  this.m$$LbZzoxVpBhHxmk8bR3fpt5X2EewNJqlNAOSH9zhzaWLDpyCJVjd9INu07FU0dSMzgGQY6oAL0kIOxzB0UGOIEmLHk2JBr0Pei(1622168862);
                  break;
               case 259:
                  if (!this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.isEmpty()) {
                     this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
                        .substring(0, this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.length() - 1);
                  }
            }
         }
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(char var1) {
      if (!this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         String var2 = "1234567890.,-";
         if (var1 == ',') {
            var1 = '.';
         }

         if (this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC
            && this.m$$ABuJLvbusxnpAvaj9CpO67fkhQv9UDVMh88AL9IF2A69DKsw9YUfWfXbdHV15BJB0Ru6ERtQKFiQ4vLzQIWC8R5F3WQ48umNo
               .m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc()
            && MioType0674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var1)) {
            if (var1 == '.'
               && MioType0674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY, var1
               )) {
               return;
            }

            String var10001 = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY;
            this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001");
         }
      }
   }

   @Override
   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3) {
      if (this.m$$j6yTMuHhyVndboTROLp6cZfOe4mjN50QKk7WDYjKa9cV8nchZ4SFspXrFubB0JnWUHht2FzpYf9NzF0TaGbTkD2qg3u4LiMSM()) {
         this.m$$PEwAkG4h7hHWTU5tQZWIzRyQQbOQjXcAXakQy5SN3TMfMx4W5Sr1TpeQ04qgFCaFYjfOM9vMlKgEQQqRRxZbz0rzdfl95nJ20
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(0.0F, 329914885);
      }

      this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn = this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
            .getY(977417090)
         + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx;
      this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk = this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
         .getX(-1624988687);
      double var5 = this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
            .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
         - 2;
      double var7 = Math.min(
         var5, Math.max(0.0, var1 - this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk)
      );
      double var9 = ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(1436193584))
         .doubleValue();
      double var11 = ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(-661211107))
         .doubleValue();
      double var13 = ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue())
            .getClass()
            .getSimpleName()
            .equalsIgnoreCase("Integer")
         ? 1.0
         : 0.1;
      this.m$$yNFO9V6v9YJNous7gH71cfBqpvFnjcC2118UBHrXVJmUDGulgY5QoFQaXtTZnokKiePt5DXygk4zmYc1npMUGc6TA1ml52FDz = (float)(
         var5
            * (
               (
                     var13 == 1.0
                        ? ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue())
                           .intValue()
                        : ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue())
                           .floatValue()
                  )
                  - var9
            )
            / (var11 - var9)
      );
      if (this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K) {
         if (var7 == 0.0) {
            if (var13 == 1.0) {
               this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     (int)((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                           .m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(1436193584))
                        .floatValue()
                  );
            } else {
               this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                           .m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC(1436193584))
                        .floatValue()
                  );
            }
         } else {
            float var15 = (float)(var7 / var5 * (var11 - var9) + var9);
            float var16 = (float)(1.0 / var13);
            double var17 = Math.max(var9, Math.min(var11, var15));
            if (var13 == 0.1) {
               this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
                        (float)Math.round(var17 * var16) / var16
                     )
                  );
            } else {
               this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var17)
                  );
            }
         }
      }

      if (((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).floatValue()
         >= ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
               .m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(-661211107))
            .floatValue()) {
         this.m$$yNFO9V6v9YJNous7gH71cfBqpvFnjcC2118UBHrXVJmUDGulgY5QoFQaXtTZnokKiePt5DXygk4zmYc1npMUGc6TA1ml52FDz = this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
            - 2;
      }

      this.m$$PEwAkG4h7hHWTU5tQZWIzRyQQbOQjXcAXakQy5SN3TMfMx4W5Sr1TpeQ04qgFCaFYjfOM9vMlKgEQQqRRxZbz0rzdfl95nJ20
         .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
            this.m$$yNFO9V6v9YJNous7gH71cfBqpvFnjcC2118UBHrXVJmUDGulgY5QoFQaXtTZnokKiePt5DXygk4zmYc1npMUGc6TA1ml52FDz
         );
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
         if (this.m$$aULPPDDrJcA4hdWuaVQ5lP3Tlh3pmbQ5bFZMABFU7jq0Gq5m1oqhVBCDJ9k5fJMgurE9Fdbf89mHPBqw5kE0EnhdWEl9SwUYI
            && this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC) {
            MioType0380.m$$k1YgVsW6y11HLvrDDiEhnYiPrOIPcos4kVe5XxluJfWh2r9a00j09lZ9DmrBYA48Avi5w6iIIf3rb8sLTWc0fCjqdypfR63bZ = MioEnum0743.INPUT;
         }

         MioType0235.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
            var1,
            this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk
               + this.m$$sSY4fwbAFjkkvpwjN0A7V7rGht06HDaJM1VPxDJbEdmEzg78MhRxiIdAzVx9K3kWi1pCzb0q70SA005nkrogbvpO0B3bcm5cm(),
            this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn + 0.5F,
            (int)(
               this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk
                  + MathHelper.clamp(
                     this.m$$PEwAkG4h7hHWTU5tQZWIzRyQQbOQjXcAXakQy5SN3TMfMx4W5Sr1TpeQ04qgFCaFYjfOM9vMlKgEQQqRRxZbz0rzdfl95nJ20
                        .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(),
                     0.0F,
                     this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                           .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                        - 3
                  )
                  + 2.0F
            ),
            this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn
                  + this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
               - 0.5F,
            (Color)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
               .m$$yAJitryRU6qfE9uMpw4vMF4KiEulGLRqij6MyYdzPRSv56YBsd5QFIn8ldQArgMQ8wpMfhgP53ComG9lWGhhzHpxsCIrE91Ut
               .getValue()
         );
         String var6 = ((MioType0535)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP)
            .m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(-655480839);
         String var7 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6)
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$2emTbXK8VuJAuiUSFmnuid7MFBoUEcYkhfjxUvss3aOTU7Ru85w8o8OUjzJfzglwgkR6Stz6W5WpxisL9cdClyzkxOEv2QMw5.format(
                  ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()).doubleValue()
               )
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001");
         if (this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(-984622757)) {
            var7 = this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
               .m$$gWLRruIVNX5DdQpgJXT5vDSS1VmYwbmHPWpd5RIjpvBLCywqDnN4wmjglVEnyOvCUp0lUpzmJr2ePJSWuK9sxCt9oTB6utFYr(-2006275291);
         }

         String var8 = this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC
            ? this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY
            : String.format("%s: %s", this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getName(), var7);
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1,
            this.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O(var8, -1142414330),
            () -> MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1,
                  new MioType1511()
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        this.m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe(1967915016)
                     )
                     .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8)
                     .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001"),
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

   @Override
   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3) {
      return super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
         || this.m$$gB2tQvBWjgtC0vdsnPnmJYiupwu3MebPsV20Sk0vBFth1Bb3L7AC9wnSEwKfhxdSDTjPIppqiQ32EqLnLDYkNqISxBpPDPc9K;
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      return !this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
            .m$$rrTPq1eGmebRz98bzMCPuSQhegHU6GLBJiQMRWHT5yBQdYezkuIfrCOgxhUVrAEIiYIlNLzOLYUNngRE4YbegmllGwEGofX4J(-198902423)
         ? 0
         : this.m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci();
   }

   private void m$$LbZzoxVpBhHxmk8bR3fpt5X2EewNJqlNAOSH9zhzaWLDpyCJVjd9INu07FU0dSMzgGQY6oAL0kIOxzB0UGOIEmLHk2JBr0Pei(int var1) {
      this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC = false;
      boolean var2 = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY.isBlank();

      try {
         String var3 = ((Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue())
            .getClass()
            .getSimpleName();
         int var4 = -1;
         switch (var3.hashCode()) {
            case -672261858:
               if (var3.equals("Integer")) {
                  var4 = 0;
               }
               break;
            case 67973692:
               if (var3.equals("Float")) {
                  var4 = 1;
               }
               break;
            case 2052876273:
               if (var3.equals("Double")) {
                  var4 = ((342242050 + var1 >>> 15 | 342242050 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
               }
         }

         switch (var4) {
            case 0:
               this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var2
                        ? (Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue()
                        : Math.round(
                           Double.parseDouble(this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY)
                        )
                  );
               break;
            case 1:
               MioType0042 var6 = this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP;
               Number var8;
               if (var2) {
                  var8 = (Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue();
               } else {
                  String var9 = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY;
                  var8 = Float.parseFloat(
                     new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001f")
                  );
               }

               var6.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var8);
               break;
            case 2:
               MioType0042 var10000 = this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP;
               Number var10001;
               if (var2) {
                  var10001 = (Number)this.m$$kgS1fHcDMWVS8bfPv7ly6WEt8setwZakzwyjTIaVOUMEmavFI0CEa0t0xRypLelllXaw11j130KG1ghNIMEIrRaXGfrGhtxKP.getValue();
               } else {
                  String var7 = this.m$$QTzL6NdgctBan4RHahh4gXh08wGd8E7Gv72Oh4LQ8cCcoIxNZlmKeVWcORv6tie3X5s27khTIDssxs6DcYnK7AOMfqMlQiyQY;
                  var10001 = Double.parseDouble(
                     new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001d")
                  );
               }

               var10000.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var10001);
         }
      } catch (Exception var5) {
      }
   }

   private String m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O(String var1, int var2) {
      String var10001 = this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC ? "_" : "";
      return new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001");
   }

   private String m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe(int var1) {
      if (this.m$$5UB8N9GyR8yd5lsE8l4bEmuVc50wfWW2O0lHZvQtusnJVHI5NgwhlSzOfbFuLSSAe5mJcOj3DlMBcJlRN4LQG6JcbshmsNSVe
         .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            500L, Integer.reverse((-689300874 ^ var1 << 3) + 1461231 ^ var1) - protectionSeed
         )) {
         this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa = !this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa;
         this.m$$5UB8N9GyR8yd5lsE8l4bEmuVc50wfWW2O0lHZvQtusnJVHI5NgwhlSzOfbFuLSSAe5mJcOj3DlMBcJlRN4LQG6JcbshmsNSVe
            .reset((2048073532 ^ var1 >>> 4) - -1496301036 ^ protectionSeed & var1);
      }

      return this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa
            && this.m$$sVfsnqtuVpabUKrL6dQRDnJqngPl32u0PttREpA6C8uueUEUseqbZiXAx6zrxoczjPFUe7TPtUEgrJ15iJR5VU1Go3OyOMOQC
         ? "_"
         : "";
   }

   static {
      m$$2emTbXK8VuJAuiUSFmnuid7MFBoUEcYkhfjxUvss3aOTU7Ru85w8o8OUjzJfzglwgkR6Stz6W5WpxisL9cdClyzkxOEv2QMw5.setMinimumFractionDigits(1);
      m$$2emTbXK8VuJAuiUSFmnuid7MFBoUEcYkhfjxUvss3aOTU7Ru85w8o8OUjzJfzglwgkR6Stz6W5WpxisL9cdClyzkxOEv2QMw5.setMaximumFractionDigits(4);
      m$$2emTbXK8VuJAuiUSFmnuid7MFBoUEcYkhfjxUvss3aOTU7Ru85w8o8OUjzJfzglwgkR6Stz6W5WpxisL9cdClyzkxOEv2QMw5.setGroupingUsed(false);
   }
}
