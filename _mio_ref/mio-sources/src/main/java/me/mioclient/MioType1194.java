package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class MioType1194 extends MioType0371 {
   static final ItemStack m$$81eK0kW9EmuYHexQu5i9Axbt6PJVrTaz1Y4r1cyhRUAW24g32MczpW42511qNirP50XoBPAg8N2YQFf7uPQkwLYPLme2n28gN = Items.ENCHANTED_BOOK
      .getDefaultStack();
   private static int protectionSeed = -1874135292;

   public MioType1194(MioType0051 var1, Predicate<MioType1488> var2) {
      super(var1, var2, 256);
   }

   @Override
   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3) {
      this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X.clear();
      Registry var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world
         .getRegistryManager()
         .getOrThrow(RegistryKeys.ENCHANTMENT);

      for (RegistryKey var7 : ((java.util.Set<net.minecraft.registry.RegistryKey>) (java.util.Set) (var5.getKeys()))) {
         Identifier var8 = var7.getValue();
         Enchantment var9 = (Enchantment)var5.get(var8);
         int var10 = var9.getMaxLevel();

         for (int var11 = 1; var11 <= var10; var11++) {
            this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X
               .add(new MioType1488(var7, var11, var9.description().getString()));
         }
      }

      this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X
         .removeIf(this.m$$lD9xil8psO7BC99YDx0vZP0jC6470EVch5MsFiobyOLqTGYDPVwkG0JXVocW5OQBTqkjW1W4gOj7w8MlhSQRo5EFo2cpbTFm1.negate());
   }

   public String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1488 var1) {
      String var2 = Text.translatable(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var1.m$$xvcI09HHhw3m8iD9yAz2yql1kvSrlGH1bZg3X9It7nUJgxfBXT8dmt15HqQl2Jr3FWMNS3FRk0vfgGtDT6HvCOJ1vDLR2bmEj(-1639848919)
               )
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("enchantment.level.\u0001")
         )
         .getString();
      return ((Enchantment)MioType1060.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var1.m$$oxRaIIJTUdKRVkdpgKgpZjtMZl2zHjXipDbIHX3TvsSrAbTDbF5JEuHANfWj7pm0i2ixFRhlDVmd2xbEFT3bVsOJ6nTWMzSJj(-1986260243)
                  )
                  .value())
               .getMaxLevel()
            == 1
         ? var1.m$$lNDKt6F3t61j501tnwwB3ghfVADja1hjhOuUqb3jEFwYIQeeJUGbOHPr1ydoH5l3b3UAzBMz9QteKPIsB4MjzUUFkAi2HXe3B(1107618233)
         : new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2)
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1.m$$lNDKt6F3t61j501tnwwB3ghfVADja1hjhOuUqb3jEFwYIQeeJUGbOHPr1ydoH5l3b3UAzBMz9QteKPIsB4MjzUUFkAi2HXe3B(1107618233)
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001 \u0001");
   }

   public ItemStack m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1488 var1) {
      return m$$81eK0kW9EmuYHexQu5i9Axbt6PJVrTaz1Y4r1cyhRUAW24g32MczpW42511qNirP50XoBPAg8N2YQFf7uPQkwLYPLme2n28gN;
   }

   // $VF: synthetic method
   @Override
   public ItemStack m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(Object var1) {
      return this.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((MioType1488)var1);
   }

   // $VF: synthetic method
   @Override
   public String m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(Object var1) {
      return this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((MioType1488)var1);
   }

   static {
      m$$81eK0kW9EmuYHexQu5i9Axbt6PJVrTaz1Y4r1cyhRUAW24g32MczpW42511qNirP50XoBPAg8N2YQFf7uPQkwLYPLme2n28gN.addEnchantment(
         MioType1060.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Enchantments.FORTUNE), 1337
      );
   }
}
