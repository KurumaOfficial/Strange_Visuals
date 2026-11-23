package me.mioclient;

import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public interface MioContract1193 {
   String getName();

   default MioContract1193 m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(String var1) {
      return () -> var1;
   }

   default Text m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf() {
      MioContract1193 var1 = this;
      String var2 = var1.getName();
      return Text.literal(var2);
   }

   static boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(Object var0) {
      return var0 instanceof MioContract1193;
   }

   static Enum m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Enum[] var0, String var1) {
      for (Enum var5 : var0) {
         MioContract1193 var6 = (MioContract1193)var5;
         String var8 = var6.getName();
         String var7 = var1;
         if (var7.equalsIgnoreCase(var8)) {
            return var5;
         }
      }

      return null;
   }

   private static CrashException c(CrashException var0) {
      return var0;
   }
}
