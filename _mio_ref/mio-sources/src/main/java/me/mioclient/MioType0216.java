package me.mioclient;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;

public record MioType0216(BlockPos a, LivingEntity b, double c, MioEnum1690 d) {
   public MioType0216 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0216 var1) {
      if (var1 == null) {
         return this;
      } else {
         MioEnum1690 var2 = this.d;
         int var10000 = var2.ordinal();
         MioEnum1690 var3 = var1.d;
         if (var10000 < var3.ordinal()) {
            return this;
         } else {
            MioEnum1690 var4 = this.d;
            var10000 = var4.ordinal();
            MioEnum1690 var5 = var1.d;
            if (var10000 > var5.ordinal()) {
               return var1;
            } else {
               return var1.c > this.c ? var1 : this;
            }
         }
      }
   }

   public BlockPos m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(int var1) {
      return this.a;
   }

   public LivingEntity m$$UJebOqU10d2j4XMgXNRUGiGkac0eXRO0DxtUY2OO3w82wVGT4aE8Z3edPwiMHNj9C1AYWPzxs2BWONDRBlIHaV1O7UMGkjU5h(int var1) {
      return this.b;
   }

   public double m$$MMAvog5pcG2Sl7C3LwueicZGrlA9XvNyAh9XVZEmJrGKrDvPd7PVRjdCMrriRDY5MZza3mPSLAqcJKm6lPuCQLddWJobZTQ1J(int var1) {
      return this.c;
   }

   public MioEnum1690 m$$wKbZjKxyb5YeDuao8fsqcRYmEXjg9tzznouc646zxM0RRyjLNQPyIBeZZjEMqNaZsTuWFnL7N9LtWFWMdMjyHG30cNnHgbab3(int var1) {
      return this.d;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
