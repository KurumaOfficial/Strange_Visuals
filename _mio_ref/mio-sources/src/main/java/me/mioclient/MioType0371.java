package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.MathHelper;

public abstract class MioType0371 extends MioType0797 {
   protected final List m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X;
   protected final Predicate m$$lD9xil8psO7BC99YDx0vZP0jC6470EVch5MsFiobyOLqTGYDPVwkG0JXVocW5OQBTqkjW1W4gOj7w8MlhSQRo5EFo2cpbTFm1;
   private Object m$$emX1MXQIuVaZMULhSMEjZpa8lallyokOmHT6KXJP6SmJ7XxTaXYGnIDTN8cERWnHBj7iQTus3YZvfYD9E5t06Iirzu5iSVHgP = null;
   private int m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL;
   private static int protectionSeed = 17027224;

   public MioType0371(MioType0051 var1, Predicate var2, int var3) {
      super(var1);
      this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X = new ArrayList(var3);
      this.m$$lD9xil8psO7BC99YDx0vZP0jC6470EVch5MsFiobyOLqTGYDPVwkG0JXVocW5OQBTqkjW1W4gOj7w8MlhSQRo5EFo2cpbTFm1 = var2;
   }

   public abstract String m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(Object var1);

   public abstract ItemStack m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(Object var1);

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      var1.push();
      var1.translate(
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 1,
         this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
         0.0F
      );
      this.m$$tALUGEkGTulVGjDLvuYKWDKr4mkSQS05LqAeUfbMjgFWmNnmh1tzo7OdJQHKArYt6SM9zAzYQvgGWZYA9idvVF6IkNuymMhQM(419821308);
      MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();

      for (int var6 = 0;
         var6 < 8
            && this.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL + var6
               < this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X.size();
         var6++
      ) {
         Object var7 = this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X
            .get(this.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL + var6);
         Color var8 = Color.white;
         String var9 = this.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(var7);
         int var10 = this.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var2, var4, var6) ? 0 : 1;
         MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var1, this.m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(var7), 1.0F, 16 * var6, 0.0F
         );
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               this.m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(var9, 723641491),
               20.0F,
               (
                        16
                           - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                              .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
                     )
                     / 2.0F
                  + var10
                  + 16 * var6,
               var8
            );
      }

      var1.pop();
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)
         && !this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X.isEmpty()) {
         int var6 = (int)(
            var3
               - this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               - this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
         );
         this.m$$emX1MXQIuVaZMULhSMEjZpa8lallyokOmHT6KXJP6SmJ7XxTaXYGnIDTN8cERWnHBj7iQTus3YZvfYD9E5t06Iirzu5iSVHgP = this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X
            .get(
               MathHelper.clamp(
                  this.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL + var6 / 16,
                  0,
                  this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X.size() - 1
               )
            );
      }
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(double var1, double var3, double var5) {
      super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1, var3, var5);
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3)) {
         this.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL -= (int)var5;
         ((MioType0380)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen)
            .m$$tEyo79SPWJCyXZIbgiQFH12CAl7GfO61wimjPZIOCcaJJ4m2YV3z6jmTQ3A5VFMDAW70xptRlBsa8xrtNrKwypZwujobhFs3S(1119335864);
      }
   }

   private boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3, int var5) {
      int var6 = (int)(
         var3
            - this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
            - this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
      );
      return this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3) && var6 / 16 == var5;
   }

   private void m$$tALUGEkGTulVGjDLvuYKWDKr4mkSQS05LqAeUfbMjgFWmNnmh1tzo7OdJQHKArYt6SM9zAzYQvgGWZYA9idvVF6IkNuymMhQM(int var1) {
      this.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL = MathHelper.clamp(
         this.m$$XnO6v3Ea0gEh7SFsr4en2pMoU7HpVt95IqPrnjy3FoLJXyWZeDdr67EprTPGG3kQmCZWuZ82usptsadQOh29E6GaUZD8aV5UL,
         0,
         Math.max(
            this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X.size()
               - (((173323204 + var1 >>> 5 | 173323204 + var1 << 27) ^ var1 >>> 8) - protectionSeed),
            0
         )
      );
   }

   private String m$$G4SnYLpQyQdinzg23gTunnsHY3HYIBEWXPXKQJbNwWFRx0Mi0qQqyJEfLaxGiPK9TDpZEdqJI123xALAogSIpE9aEB19B0V3X(String var1, int var2) {
      if (MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var1)
            + Float.intBitsToFloat((-1769870332 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2))
         < this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
            .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()) {
         return var1;
      }

      for (int var3 = 0; var3 < var1.length(); var3++) {
         if (MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                  .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
                     new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.substring(0, var3).trim())
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001...")
                  )
               + Float.intBitsToFloat(
                  ((2069299377 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (2069299377 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 17027241
               )
            >= this.m$$fFnW4tzipXPM4FuNX4w0qJNvyeTlkI6LnPE9FbCvgnjuvvVviGMo3HgczaVNzsSAapLDzmufcgaYvWTpvQMqkkyFOsphRwQ40()
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()) {
            return new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1.substring(0, var3 - 1).trim())
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001...");
         }
      }

      return var1;
   }

   public Object m$$AOzbK3xJgiBxPvw5PqeLRKMne9eJ2c6IxwMCEyyG01k2n9PVyZuOUX29cW5EPfH7VUTOyr8UM1OP5ZzYhfNIxDkKakCmc5yW2(int var1) {
      return this.m$$emX1MXQIuVaZMULhSMEjZpa8lallyokOmHT6KXJP6SmJ7XxTaXYGnIDTN8cERWnHBj7iQTus3YZvfYD9E5t06Iirzu5iSVHgP;
   }

   @Override
   public int m$$QfwDyF15CqBiMJBoYUyljUbyrjssMll9nthlSo1flQkv1fXa4n7C92Lzil8BcfGUHeyQZs9jF2iNKhQKbZ7TmlXbEdrnUy6ci() {
      return 128;
   }
}
