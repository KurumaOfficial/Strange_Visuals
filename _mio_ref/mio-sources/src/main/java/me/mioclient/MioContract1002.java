package me.mioclient;

import java.util.function.Function;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;

public interface MioContract1002 {
   long mio$getLastEatingTime();

   MioEnum1439 mio$getRole();

   void mio$setRole(MioEnum1439 var1);

   boolean mio$isNextToWall();

   boolean mio$wasCrawling();

   float mio$getHealthFactor();

   float mio$getHealthFactor(Function var1);

   int mio$getLastAttackedTicksServer();

   void mio$resetLastAttackedServer();

   default float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ItemStack var1, LivingEntity var2) {
      long var10000 = System.currentTimeMillis();
      MioContract1002 var3 = this;
      float var6 = (float)(var10000 - var3.mio$getLastEatingTime());
      LivingEntity var5 = var2;
      ItemStack var4 = var1;
      return var6 / (var4.getMaxUseTime(var5) * 50.0F + 50.0F);
   }
}
