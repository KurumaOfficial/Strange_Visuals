package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

public class MioType1146 extends MioType0371 {
   public MioType1146(MioType0051 var1, Predicate<Item> var2) {
      super(var1, var2, Registries.ITEM.size());
   }

   @Override
   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3) {
      this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X.clear();
      Registries.ITEM
         .stream()
         .filter(this.m$$lD9xil8psO7BC99YDx0vZP0jC6470EVch5MsFiobyOLqTGYDPVwkG0JXVocW5OQBTqkjW1W4gOj7w8MlhSQRo5EFo2cpbTFm1)
         .forEach(this.m$$hoCzDqtXhHjwurTnz2ob1KTPfCfo5ujX4Vsgaha9t3rKzchHhtVwtH7FrdZTl74kMEG6Pv7jAaOTwfk9mGRaXNGbBcW9MIW4X::add);
   }

   public String m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(Item var1, int var2) {
      return var1.getName().getString();
   }

   public ItemStack m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(Item var1, int var2) {
      return var1.getDefaultStack();
   }

   // Recovered synthetic delegation, including its captured protection key.
   public net.minecraft.item.ItemStack m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(java.lang.Object arg0) {
      return this.m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(((net.minecraft.item.Item) arg0), 1976092213);
   }

   // Recovered synthetic delegation, including its captured protection key.
   public java.lang.String m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(java.lang.Object arg0) {
      return this.m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(((net.minecraft.item.Item) arg0), -1114230630);
   }
}
