package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0382 {
   RU("ru", Color.white, Color.blue, Color.red),
   UA("ua", new Color(0, 102, 204), new Color(239, 208, 12)),
   BY("by", Color.red, Color.red, new Color(73, 165, 86)),
   LT("lt", new Color(211, 171, 11), new Color(38, 117, 47), Color.red.darker()),
   GOOD_DAY("good_day", new Color(30, 30, 30), new Color(214, 102, 17), new Color(30, 30, 30), new Color(214, 102, 17), new Color(30, 30, 30)),
   HALLOWEEN("halloween") {
      @Override
      public List m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt() {
         Color var1 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            new Color(255, 121, 50), new Color(147, 61, 50), 3000.0, 0.0
         );
         return Collections.singletonList(var1);
      }
   },
   DEFAULT("") {
      @Override
      public List m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt() {
         Color var1 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            new Color(199, 146, 234), new Color(255, 49, 93), 1500.0, 0.0
         );
         return Collections.singletonList(var1);
      }
   };

   private final String m$$hHbeIGpUYjjbuXFZLuCDhTUrf60xf3OEADxOZBLOBcR4gYOQaSNz1fssnFClUJ3wfbxxfx5wluZeYaAXNfpysx4pMrIsVYWEu;
   private final List m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN = new ArrayList();

   MioEnum0382(String var3, Color... var4) {
      this.m$$hHbeIGpUYjjbuXFZLuCDhTUrf60xf3OEADxOZBLOBcR4gYOQaSNz1fssnFClUJ3wfbxxfx5wluZeYaAXNfpysx4pMrIsVYWEu = var3;
      List var10000 = this.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN;
      Color[] var5 = var4;
      List var7 = List.of(var5);
      List var6 = var10000;
      var6.addAll(var7);
   }

   public static MioEnum0382 m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(String var0) {
      for (MioEnum0382 var4 : values()) {
         String var6 = var0;
         String var5 = var4.m$$hHbeIGpUYjjbuXFZLuCDhTUrf60xf3OEADxOZBLOBcR4gYOQaSNz1fssnFClUJ3wfbxxfx5wluZeYaAXNfpysx4pMrIsVYWEu;
         if (var5.equalsIgnoreCase(var6)) {
            return var4;
         }
      }

      return DEFAULT;
   }

   public List m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt() {
      return this.m$$JXMGRDTMaIdW4wvTuZZs4QeW8QTgJwKubpw1XvcswY2Ch2FFvAfxGAsfAw66BBYItr38tJYiaIKUUDBODYAnUjJdwU6CD22pN;
   }

   // $VF: synthetic method
   private static MioEnum0382[] m$$jxxABJVJA14dut4GDeJ4YAfNuymueSKC6yfabvAyGSwdPkh44R8CG1KXgG1bntwNCZtsKFpeb1mnm1AoP6G2X2cfFHHp95daQ() {
      return new MioEnum0382[]{RU, UA, BY, LT, GOOD_DAY, HALLOWEEN, DEFAULT};
   }



   private static CrashException a(CrashException var0) {
      return var0;
   }
}
