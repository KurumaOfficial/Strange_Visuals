package me.mioclient;

import java.util.Collection;
import net.minecraft.util.crash.CrashException;

public enum MioEnum1089 implements MioContract1193 {
   ANY("Any"),
   WHITELIST("WhiteList") {
      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Object var1, Collection var2) {
         Object var4 = var1;
         Collection var3 = var2;
         return var3.contains(var4);
      }
   },
   BLACKLIST("BlackList") {
      @Override
      public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Object var1, Collection var2) {
         Collection var5 = var2;
         Object var4 = var1;
         MioEnum1089 var3 = MioEnum1089.WHITELIST;
         return !var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      }

      private static CrashException b(CrashException var0) {
         return var0;
      }
   };

   private final String m$$7cewYH7qmvMmt40MaxUJCnzzTGZ1jZ9idOrzGzkwR5aiAx7cWrX52MSvQiZliJdNin9d1JVvIjdr7I3gybp1FRLb92GDrvJdW;

   MioEnum1089(String var3) {
      this.m$$7cewYH7qmvMmt40MaxUJCnzzTGZ1jZ9idOrzGzkwR5aiAx7cWrX52MSvQiZliJdNin9d1JVvIjdr7I3gybp1FRLb92GDrvJdW = var3;
   }

   @Override
   public String getName() {
      return this.m$$7cewYH7qmvMmt40MaxUJCnzzTGZ1jZ9idOrzGzkwR5aiAx7cWrX52MSvQiZliJdNin9d1JVvIjdr7I3gybp1FRLb92GDrvJdW;
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Object var1, Collection var2) {
      return true;
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Object var1, MioType0042 var2) {
      MioType0042 var3 = var2;
      Collection var6 = (Collection)var3.getValue();
      Object var5 = var1;
      MioEnum1089 var4 = this;
      return var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
   }

   public boolean m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB() {
      return this == ANY;
   }

   public boolean m$$PxFxSvRuH7Jspd5eabaQvwr9u0drhfpIJioLAVqxjNTYbVn0CPoqkEfTnJ4CZFfhXhPwq7vXtdBYrSb4kyu4TtAg0nIgrrEbU() {
      MioEnum1089 var1 = this;
      return !var1.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB();
   }

   // $VF: synthetic method
   private static MioEnum1089[] m$$gqfbK6v7wIOaswTz0dBcFG1iglEchXFt34MCxiJppEvQ7EinoXoOddGsf1NJdJ4edRvMNR2EBEUnDrlCfZH8Zauy4mk4hQR0g() {
      return new MioEnum1089[]{ANY, WHITELIST, BLACKLIST};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
