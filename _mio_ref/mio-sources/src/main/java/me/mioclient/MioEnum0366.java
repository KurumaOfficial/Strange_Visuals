package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum0366 {
   INTERACT,
   MINING,
   HIT;

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AntiCheatModule var1) {
      MioType0042 var2 = var1.m$$AzULV9isOtuVJyZvJWI6a7WY4Ij3GYKjVO5jYH7yp9hmbLD5ibqlXqNq2TtW2kRWbWEe2qdoFz9QaneyKM74GDRVIeDPRJFhY;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         return false;
      } else if (this == MINING) {
         MioType0042 var4 = var1.m$$nKQdEsoEo5JOKmmJW1OREGGK7IBX6SeasJu8KINBx2xaXTLGBBYI94EDwwOJNw47y2vBl7gW82AYAFWIJsE2fbA9RLZCkTdzM;
         Boolean var5 = (Boolean)var4.getValue();
         return var5;
      } else if (this == HIT) {
         MioType0042 var6 = var1.m$$pY58YTwIKYGo2KtkkpCnb1PHNNomBYPcVgraPkKaiS6PV4W7366NJSGNMGIHAw10RIZ6MVPfeE82AzX7o3NZVnIOYNQC9mgCs;
         Boolean var7 = (Boolean)var6.getValue();
         return var7;
      } else {
         MioType0042 var8 = var1.m$$GfQuvgVIiI1L9Jpl6UFmijYHoChVCjy7KoqLXiQ7o1WGYRgE514W1YYtUzvCBs2e9qTvN2D1KrsZaZhw0Q42V98PQ2wwQCRGf;
         Boolean var9 = (Boolean)var8.getValue();
         return var9 && this == INTERACT;
      }
   }

   // $VF: synthetic method
   private static MioEnum0366[] m$$baFCG1f07dJ1IV9asuWu8YRt0o3LptlQP7WshJC1V2K9NrSCdqZYUwZRTOYqVGhE4WndUwq3sNVTnUcDTSF0t7no8nhCSBrtK() {
      return new MioEnum0366[]{INTERACT, MINING, HIT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
