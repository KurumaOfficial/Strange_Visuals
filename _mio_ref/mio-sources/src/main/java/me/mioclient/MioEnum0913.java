package me.mioclient;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0913 implements MioContract1416 {
   NONE(false),
   INTERSECTION(false),
   POP(true),
   KILL(true);

   final boolean m$$rK4wMBHEfb20LLxKVH0Ea1kdnOS6aIXJoYXaY1IikoUQiG4SuQ88Th8BKgAcPDsYDFyWDt6AkEUsU162aNSdoTsEohvJz5mjV;

   MioEnum0913(boolean var3) {
      this.m$$rK4wMBHEfb20LLxKVH0Ea1kdnOS6aIXJoYXaY1IikoUQiG4SuQ88Th8BKgAcPDsYDFyWDt6AkEUsU162aNSdoTsEohvJz5mjV = var3;
   }

   public static MioEnum0913 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      LivingEntity var0, double var1
   ) {
      boolean var3;
      boolean var13;
      label26: {
         LivingEntity var5 = var0;
         var3 = var1 >= MioType0869.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((Entity)var5);
         LivingEntity var6 = var0;
         ItemStack var10000 = var6.getOffHandStack();
         Item var8 = Items.TOTEM_OF_UNDYING;
         ItemStack var7 = var10000;
         if (!var7.isOf(var8)) {
            LivingEntity var9 = var0;
            ItemStack var12 = var9.getMainHandStack();
            Item var11 = Items.TOTEM_OF_UNDYING;
            ItemStack var10 = var12;
            if (!var10.isOf(var11)) {
               var13 = false;
               break label26;
            }
         }

         var13 = true;
      }

      boolean var4 = var13;
      if (var3) {
         return var4 ? POP : KILL;
      } else {
         return NONE;
      }
   }

   public boolean m$$PlMUFEE9cdXCZYc0bztdFk2E6v5WGA8SYsmUtVM5f3blz7Dg0TFAbRyBWlK3cHtsqatFaInooRF8N0zfhPN5AZKLGimNQWs5D() {
      return this == KILL;
   }

   public boolean m$$vmbvrglC54eDaNBmpVdQABfvWj1BiX5yyQ3Itwm9ct9BPWQueiLp8YzD1DkypJ6IVpegsA6WOqoX6geOifyFDoumCw5YvBRUw() {
      return this == INTERSECTION;
   }

   // $VF: synthetic method
   private static MioEnum0913[] m$$5Ha7f8JEuCEUodiEUVLsmnlILZPIYuyG9DW60NG9P08smhj4sa5xh9epc5G8D8P8gq7nOFTD1zYbAfyHIUp9oK33g5kZfxk6l() {
      return new MioEnum0913[]{NONE, INTERSECTION, POP, KILL};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
