package pulse.utils.game;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.player.ItemCooldownManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class CooldownUtil {
   private static final Map<Identifier, Integer> b = new HashMap<>();
   private static final Map<Item, ItemStack> c = new ConcurrentHashMap<>();
   public static final CooldownUtil.CooldownInfo a = new CooldownUtil.CooldownInfo(0, 0, 0);

   public static void a(Identifier var0, int var1) {
      b.put(var0, var1);
   }

   public static CooldownUtil.CooldownInfo a(ItemCooldownManager var0, ItemStack var1) {
      try {
         float var2 = var0.getCooldownProgress(var1, 0.0F);
         if (var2 <= 0.0F) {
            return a;
         } else {
            Identifier var3 = var0.getGroup(var1);
            Integer var4 = b.get(var3);
            if (var4 == null) {
               return new CooldownUtil.CooldownInfo(0, 0, 1);
            } else {
               int var5 = Math.max(1, Math.round(var2 * var4.intValue()));
               byte var6 = 0;
               int var8 = var5 - var4;
               return new CooldownUtil.CooldownInfo(var6, var8, var5);
            }
         }
      } catch (Throwable var9) {
         return a;
      }
   }

   public static CooldownUtil.CooldownInfo a(ItemCooldownManager var0, Item var1) {
      return a(var0, c.computeIfAbsent(var1, Item::getDefaultStack));
   }

   @Environment(EnvType.CLIENT)
   public static class CooldownInfo {
      public final int a;
      public final int b;
      public final int c;

      public CooldownInfo(int var1, int var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      public boolean a() {
         return this.c > this.a;
      }

      public float b() {
         return this.a() ? (this.c - this.a) / 20.0F : 0.0F;
      }

      public float c() {
         return this.c <= this.a ? 0.0F : (float)(this.c - this.a) / (this.c - this.b);
      }
   }
}
