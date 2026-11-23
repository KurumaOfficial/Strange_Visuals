package me.mioclient;

import java.util.Locale;
import java.util.Set;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.potion.Potion;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

class MioType1221 extends MioType0695 {
   public final MioType1557 m$$is9O8IsB0SrJoo4kQAczWqpOSmZVMZWmXChw7gXhAELhcEeRi5rJduQQPZxkdC5uJ5UySFOjHsS3XAZna05pF2Y63ZGw24ti2 = new MioType1557(
      () -> (Float)this.m$$aQaAOC6aaaWVFY1tTM1ItzeIQxWBz6Q5pehi2w2pwX6HoIMMhPW1PvKe3GihxfaEyL8VI03wkIxjJYikFHXXUeJxdhGN86Roa()
            .m$$MMLVyy2cCmbOks9x7F9uyMiqWXKBSJGgeXFo9WqNkq7XqQ7WUkPdspTfLZWSC6ouHWKnKI9TesILYXNNymVD5Hu3MOzU7Bgvb
            .getValue()
         * 2.0F,
      true
   );
   protected final MioType1456 m$$f7QUsS6oqGfbVAIGEZRL3DXACJqBN2bh0wqccavitfEOjcBPPuGEkHkqxVxqxsFBRy3vNNXSWvuFacNwf1NYL0LCAOiUJ2nKJ = new MioType1456();
   private final MioType1044 m$$8FUei2Z2nxEOnfOsLnNlAToKudDkNjUWrMslfPlgi4ydsoS34IofVSFxYP19SncebOr3bhYZmRHuIEUY7E50HbjeyNYs0NLtR;
   private final Object m$$8OWzuv3sheGAXnJPPjEYpLqOFAIiRMlu5nv6Tq149fAV1o98ESL9Rf16syb3qzgCErAepWTlkoxdqt5HuUMq2WyjcAZH2ZN61;
   private final Item m$$vzLlPtChFG45VcdU59L4zG5xzmXwdXwQJVTynaML4dRCW7udSczFG6I5Ch84aupniEFRJUXsvJGkvSEoZ78JIHIZqGuGNyYYF;
   private final ItemStack m$$nDLBqeGG3LU1wsAyw48l0jJ1OYTv1i3qZJ77YmwP6w9RHB3C69yH5FG6Gd4Nf5p1DC3zr8eEWlUt4EuBSgzefxnh4izOQzvxt;
   private final boolean m$$OPT5NvagndwvZV5C7BATBnpjO7RLnCOzKBv0nhzWY59iwhG3MC0Yyc0cpH41IY61KqORKmmjlnPepwUPnHaxXoZuk4m25O7qe;
   private boolean m$$F3HseduMNn9j26WaLuU1NBCarGJmWhdq2IIxfXryDcWGaHFWveUyBHDX8SPoHdNOOsLqTR8p7Q7V6UhUJg3pdnxpBzvQ1gIm6 = true;
   private boolean m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps;

   public MioType1221(MioType1044 var1, MioType0051 var2, Identifier var3, Object var4, boolean var5) {
      super(var2, m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4));
      this.m$$8FUei2Z2nxEOnfOsLnNlAToKudDkNjUWrMslfPlgi4ydsoS34IofVSFxYP19SncebOr3bhYZmRHuIEUY7E50HbjeyNYs0NLtR = var1;
      this.m$$8OWzuv3sheGAXnJPPjEYpLqOFAIiRMlu5nv6Tq149fAV1o98ESL9Rf16syb3qzgCErAepWTlkoxdqt5HuUMq2WyjcAZH2ZN61 = var4;
      this.m$$OPT5NvagndwvZV5C7BATBnpjO7RLnCOzKBv0nhzWY59iwhG3MC0Yyc0cpH41IY61KqORKmmjlnPepwUPnHaxXoZuk4m25O7qe = var5;
      this.m$$nDLBqeGG3LU1wsAyw48l0jJ1OYTv1i3qZJ77YmwP6w9RHB3C69yH5FG6Gd4Nf5p1DC3zr8eEWlUt4EuBSgzefxnh4izOQzvxt = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var3, var4
      );
      this.m$$vzLlPtChFG45VcdU59L4zG5xzmXwdXwQJVTynaML4dRCW7udSczFG6I5Ch84aupniEFRJUXsvJGkvSEoZ78JIHIZqGuGNyYYF = this.m$$nDLBqeGG3LU1wsAyw48l0jJ1OYTv1i3qZJ77YmwP6w9RHB3C69yH5FG6Gd4Nf5p1DC3zr8eEWlUt4EuBSgzefxnh4izOQzvxt
         .getItem();
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum1256.SILENT_HOVER);
   }

   @Override
   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3) {
      this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps = ((Set)this.m$$8FUei2Z2nxEOnfOsLnNlAToKudDkNjUWrMslfPlgi4ydsoS34IofVSFxYP19SncebOr3bhYZmRHuIEUY7E50HbjeyNYs0NLtR
            .m$$u1DUrvjXkIR4qIzyKptzYSf5fxPs3V4Cx8CtBQQibC3WmbFFabyWmoWCMHMrwtjud8GYJyhHoJ3qfKlbAVyr1x9kdKd8UFDfB
            .getValue())
         .contains(this.m$$8OWzuv3sheGAXnJPPjEYpLqOFAIiRMlu5nv6Tq149fAV1o98ESL9Rf16syb3qzgCErAepWTlkoxdqt5HuUMq2WyjcAZH2ZN61);
      if (this.m$$OPT5NvagndwvZV5C7BATBnpjO7RLnCOzKBv0nhzWY59iwhG3MC0Yyc0cpH41IY61KqORKmmjlnPepwUPnHaxXoZuk4m25O7qe) {
         this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps = !this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps;
         String var5 = this.m$$8FUei2Z2nxEOnfOsLnNlAToKudDkNjUWrMslfPlgi4ydsoS34IofVSFxYP19SncebOr3bhYZmRHuIEUY7E50HbjeyNYs0NLtR
            .m$$hY47S9A5ZrEOck4hweGzvB2Q5VzYR3EZd4kXhTbsibhDu5DSZEpT2TRTcsdOGr17Kx4DLBMDC5TzAS8w9khjhGU97g2LpeyPy
            .m$$H0jxoBmvnCjwQQLq41YvdiHdfd3LDIBy9edaDQlHo2DKwJyxyz5wjzD0s8lt5beoGzvoUKJtPW1QdHktLJ6DCTzQCmHPNGR1B(-1548846238);
         if (!var5.isEmpty()
            && !this.m$$QPmDWZp1fL0FMGc2CriyUoHRLaPFbX7LuLbiZlzsrbDzv4DcapXG5XExne1ZrfEOpMwKDhE9omMBCflbc5yDg5PALCjH2TYOq()
               .toLowerCase()
               .contains(var5.toLowerCase(Locale.ROOT))) {
            this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps = false;
            this.m$$F3HseduMNn9j26WaLuU1NBCarGJmWhdq2IIxfXryDcWGaHFWveUyBHDX8SPoHdNOOsLqTR8p7Q7V6UhUJg3pdnxpBzvQ1gIm6 = true;
            this.m$$is9O8IsB0SrJoo4kQAczWqpOSmZVMZWmXChw7gXhAELhcEeRi5rJduQQPZxkdC5uJ5UySFOjHsS3XAZna05pF2Y63ZGw24ti2
               .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(false, 522785955);
            return;
         }
      }

      if (this.m$$F3HseduMNn9j26WaLuU1NBCarGJmWhdq2IIxfXryDcWGaHFWveUyBHDX8SPoHdNOOsLqTR8p7Q7V6UhUJg3pdnxpBzvQ1gIm6) {
         this.m$$is9O8IsB0SrJoo4kQAczWqpOSmZVMZWmXChw7gXhAELhcEeRi5rJduQQPZxkdC5uJ5UySFOjHsS3XAZna05pF2Y63ZGw24ti2
            .m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(
               this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps, 522785955
            );
         this.m$$F3HseduMNn9j26WaLuU1NBCarGJmWhdq2IIxfXryDcWGaHFWveUyBHDX8SPoHdNOOsLqTR8p7Q7V6UhUJg3pdnxpBzvQ1gIm6 = false;
      } else {
         this.m$$is9O8IsB0SrJoo4kQAczWqpOSmZVMZWmXChw7gXhAELhcEeRi5rJduQQPZxkdC5uJ5UySFOjHsS3XAZna05pF2Y63ZGw24ti2
            .m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(
               this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps, 612736200
            );
         this.m$$is9O8IsB0SrJoo4kQAczWqpOSmZVMZWmXChw7gXhAELhcEeRi5rJduQQPZxkdC5uJ5UySFOjHsS3XAZna05pF2Y63ZGw24ti2
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2();
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
      if (this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3) && var5 == 0) {
         if (this.m$$OPT5NvagndwvZV5C7BATBnpjO7RLnCOzKBv0nhzWY59iwhG3MC0Yyc0cpH41IY61KqORKmmjlnPepwUPnHaxXoZuk4m25O7qe) {
            this.m$$8FUei2Z2nxEOnfOsLnNlAToKudDkNjUWrMslfPlgi4ydsoS34IofVSFxYP19SncebOr3bhYZmRHuIEUY7E50HbjeyNYs0NLtR
               .m$$u1DUrvjXkIR4qIzyKptzYSf5fxPs3V4Cx8CtBQQibC3WmbFFabyWmoWCMHMrwtjud8GYJyhHoJ3qfKlbAVyr1x9kdKd8UFDfB
               .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                  this.m$$8OWzuv3sheGAXnJPPjEYpLqOFAIiRMlu5nv6Tq149fAV1o98ESL9Rf16syb3qzgCErAepWTlkoxdqt5HuUMq2WyjcAZH2ZN61
               );
         } else {
            this.m$$8FUei2Z2nxEOnfOsLnNlAToKudDkNjUWrMslfPlgi4ydsoS34IofVSFxYP19SncebOr3bhYZmRHuIEUY7E50HbjeyNYs0NLtR
               .m$$u1DUrvjXkIR4qIzyKptzYSf5fxPs3V4Cx8CtBQQibC3WmbFFabyWmoWCMHMrwtjud8GYJyhHoJ3qfKlbAVyr1x9kdKd8UFDfB
               .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                  this.m$$8OWzuv3sheGAXnJPPjEYpLqOFAIiRMlu5nv6Tq149fAV1o98ESL9Rf16syb3qzgCErAepWTlkoxdqt5HuUMq2WyjcAZH2ZN61, 1131042174
               );
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      if (this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps) {
         float var6 = 0.0F;
         if (this.m$$vzLlPtChFG45VcdU59L4zG5xzmXwdXwQJVTynaML4dRCW7udSczFG6I5Ch84aupniEFRJUXsvJGkvSEoZ78JIHIZqGuGNyYYF != null
            && this.m$$vzLlPtChFG45VcdU59L4zG5xzmXwdXwQJVTynaML4dRCW7udSczFG6I5Ch84aupniEFRJUXsvJGkvSEoZ78JIHIZqGuGNyYYF != Items.AIR) {
            MioType0235.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               this.m$$nDLBqeGG3LU1wsAyw48l0jJ1OYTv1i3qZJ77YmwP6w9RHB3C69yH5FG6Gd4Nf5p1DC3zr8eEWlUt4EuBSgzefxnh4izOQzvxt,
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + 3,
               (int)(
                  this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
                        + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx
                     + this.m$$GxhN2UcrRR25FWhZq9RwOs9hgXtEZkff5inwkVG34wg4xEmTiuJ0iFQHd0SMKDYtCh59AYjlpW3YVKraUZSiro79TGveMXH6G()
                     - 2.0F
               ),
               0.0F
            );
            var6 = 20.0F;
         }

         var1.push();
         var1.translate(var6, 1.5F, 0.0F);
         boolean var7 = this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var4);
         this.m$$f7QUsS6oqGfbVAIGEZRL3DXACJqBN2bh0wqccavitfEOjcBPPuGEkHkqxVxqxsFBRy3vNNXSWvuFacNwf1NYL0LCAOiUJ2nKJ
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, 500L);
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var6 + 3.0F, var2, var4);
         var1.pop();
      }
   }

   @Override
   public int m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt() {
      return Math.max(
         (int)(
            16.0F
               * this.m$$is9O8IsB0SrJoo4kQAczWqpOSmZVMZWmXChw7gXhAELhcEeRi5rJduQQPZxkdC5uJ5UySFOjHsS3XAZna05pF2Y63ZGw24ti2
                  .m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD()
         ),
         this.m$$3TXYDfQZRbbxx7Df36M5Q2ppPNBx82Y29qNLOqZFDPH6zas9FiwUwGwFkBaCIMJTKXj7rTK7gBMCVFMKP2jRcPcPX4p7SRCps ? 1 : 0
      );
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MatrixStack var1, float var2, double var3, double var5
   ) {
      float var7 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
               this.m$$QPmDWZp1fL0FMGc2CriyUoHRLaPFbX7LuLbiZlzsrbDzv4DcapXG5XExne1ZrfEOpMwKDhE9omMBCflbc5yDg5PALCjH2TYOq()
            )
         + var2;
      float var8 = this.m$$f7QUsS6oqGfbVAIGEZRL3DXACJqBN2bh0wqccavitfEOjcBPPuGEkHkqxVxqxsFBRy3vNNXSWvuFacNwf1NYL0LCAOiUJ2nKJ
         .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(-87863182);
      int var9 = var8 > 0.0F ? 0 : 2;
      if (var7
            >= this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
               .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
         && var8 > 0.0F) {
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1636.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            (int)(this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getX(-1624988687) + var2),
            this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc.getY(977417090)
               + this.m$$Knn4nh7UdyVqYVfmH7wG509VKVPrT50lFIBCbf1M233IY6uOEy2vnXbQAn7nAV3EA9vxhJfme0RhUrzNNEdveR6LGXOSea5Hx,
            (int)(
               this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                     .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
                  - var2
                  - var9
            ),
            this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
         );
         var1.translate(
            -(
                  var7
                     - this.m$$gROe8PEi0KXYLkZKlIIcrxaKLwNg3rPzMxaH0RTEyoT2qNK38XwDHDIAmmpotkGSVylnJV6FWkLpRaJaXDwebfdX14iVdbbKc
                        .m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo()
               )
               * var8,
            0.0F,
            0.0F
         );
         super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var3, var5);
         MioType0235.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
         MioType1636.m$$u3oNiiYo1UunB9vBY6XHFmZT8RcQ1bPnFA59U0IqEVoG4sDVFePecTU21zpWNJxlnGmjsND7NZd7bfCGw80aA2fuwgmfEM1F0();
      } else {
         super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var3, var5);
      }
   }

   private static ItemStack m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Identifier var0, Object var1) {
      if (var1 instanceof EntityType var2) {
         if (var2 == EntityType.ITEM) {
            return Items.STICK.getDefaultStack();
         }

         SpawnEggItem var3 = SpawnEggItem.forEntity(var2);
         if (var3 != null) {
            return var3.getDefaultStack();
         }
      }

      if (var1 instanceof Potion var4) {
         RegistryEntry var5 = Registries.POTION.getEntry(var4);
         return PotionContentsComponent.createStack(Items.SPLASH_POTION, var5);
      } else if (var1 instanceof SoundEvent) {
         if (var0.toShortTranslationKey().startsWith("music_disc") && var0.getNamespace().equals("minecraft")) {
            return ((Item)Registries.ITEM.get(Identifier.ofVanilla(var0.toShortTranslationKey().replace(".", "_")))).getDefaultStack();
         } else {
            return var0.toShortTranslationKey().startsWith("music") ? Items.JUKEBOX.getDefaultStack() : Items.NOTE_BLOCK.getDefaultStack();
         }
      } else {
         return ((Item)Registries.ITEM.get(var0)).getDefaultStack();
      }
   }

   private static String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Identifier var0, Object var1) {
      return var1 instanceof SoundEvent
         ? var0.toShortTranslationKey()
         : MioType0674.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
            var0.toShortTranslationKey().replace("_", " ")
         );
   }
}
