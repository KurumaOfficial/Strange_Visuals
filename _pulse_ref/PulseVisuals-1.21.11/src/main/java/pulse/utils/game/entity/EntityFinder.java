package pulse.utils.game.entity;

import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Predicate;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import pulse.core.api.IMinecraft;

@Environment(EnvType.CLIENT)
public final class EntityFinder implements IMinecraft {
   public static CopyOnWriteArrayList<Entity> a(Predicate<Entity> var0, EntityTags... var1) {
      if (d.world == null) {
         return new CopyOnWriteArrayList<>();
      } else {
         boolean var2 = false;
         boolean var3 = false;
         boolean var4 = false;
         boolean var5 = false;
         boolean var6 = false;
         boolean var7 = false;

         for (EntityTags var11 : var1) {
            switch (var11) {
               case a:
                  var2 = true;
                  break;
               case b:
                  var3 = true;
                  break;
               case c:
                  var4 = true;
                  break;
               case d:
                  var5 = true;
                  break;
               case e:
                  var6 = true;
                  break;
               case f:
                  var7 = true;
            }
         }

         ArrayList var12 = new ArrayList();

         for (Entity var14 : d.world.getEntities()) {
            if (var0.test(var14) && !(var14 instanceof ClientPlayerEntity)) {
               if (var14 instanceof PlayerEntity && var2) {
                  var12.add(var14);
               }

               if (var14 instanceof VillagerEntity && var3) {
                  var12.add(var14);
               }

               if (var14 instanceof AnimalEntity && var4) {
                  var12.add(var14);
               }

               if (var14 instanceof MobEntity && var5) {
                  var12.add(var14);
               }

               if (var14 instanceof ItemEntity && var6) {
                  var12.add(var14);
               }

               if (var7) {
                  var12.add(var14);
               }
            }
         }

         return new CopyOnWriteArrayList<>(var12);
      }
   }

   public static boolean a(Entity var0) {
      if (d.world == null) {
         return false;
      } else {
         for (Entity var2 : d.world.getEntities()) {
            if (var2 == var0) {
               return true;
            }
         }

         return false;
      }
   }

   @Generated
   private EntityFinder() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
