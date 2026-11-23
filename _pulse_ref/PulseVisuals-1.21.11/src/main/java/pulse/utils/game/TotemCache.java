package pulse.utils.game;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@Environment(EnvType.CLIENT)
public final class TotemCache {
   private static final Map<UUID, ItemStack> a = new HashMap<>();

   private TotemCache() {
   }

   public static void a() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.world != null) {
         for (Entity var2 : var0.world.getEntities()) {
            if (var2 instanceof LivingEntity var3) {
               ItemStack var4 = var3.getMainHandStack();
               ItemStack var5 = var3.getOffHandStack();
               ItemStack var6;
               if (var4.getItem() == Items.TOTEM_OF_UNDYING) {
                  var6 = var4;
               } else {
                  if (var5.getItem() != Items.TOTEM_OF_UNDYING) {
                     continue;
                  }

                  var6 = var5;
               }

               UUID var7 = var3.getUuid();
               ItemStack var8 = a.get(var7);
               if (var8 == null || !ItemStack.areItemsAndComponentsEqual(var8, var6)) {
                  a.put(var7, var6.copy());
               }
            }
         }
      }
   }

   public static ItemStack a(UUID var0) {
      ItemStack var1 = a.remove(var0);
      return var1 != null ? var1 : new ItemStack(Items.TOTEM_OF_UNDYING);
   }

   public static void b() {
      a.clear();
   }
}
