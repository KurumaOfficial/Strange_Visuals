package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;

public enum MioEnum0663 implements MioContract1193, MioContract1424 {
   BOTH("Both"),
   FILL("Fill") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1) {
         Color[] var10000 = new Color[]{m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf, null};
         MioType0042 var2 = var1.m$$Ga9zP4rvuA4ZxlMMJZ1rDhuYhNskJFtyUGekwI8klIuLgFQ1YNNA3SzDL5fWUWRtYKI66LUAZ45Yaci5qut3lE2HqpYgvm2XQ;
         var10000[1] = (Color)var2.getValue();
         return var10000;
      }
   },
   LINE("Line") {
      @Override
      public Color[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ChamsModule var1) {
         Color[] var10000 = new Color[2];
         MioType0042 var2 = var1.m$$NkCCJIK5x4croQDpllZygEnRCEh7xFOgie2BsswsKlyyhVfvvgW00v7gBdoB6UPBwbwoeXhFdyRJurZVx4bWXO8TtXiVqKVsw;
         var10000[0] = (Color)var2.getValue();
         var10000[1] = m$$8yLuYCFIp07aV1eya1kieKLlxmIrayIgEhnKAvxwloyjaHUXNprCXM0gCjvKUx3vR5fBWG025UY9W1Lv6imKJ8QV2H4327uqf;
         return var10000;
      }
   },
   PLAIN("Plain") {
      @Override
      public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         ChamsModule var1, Entity var2, MatrixStack var3
      ) {
      }
   },
   OFF("Off");

   private final String m$$4wouJcFMXzK0l6xnOaGSSHVHUtN1Nd2ZCI8kPafCYSGclKcACBDyQblmCSqzLXUm0wIcQ3LnYcS0wzZDaN6WbN9Lwfg6l6Hgk;

   MioEnum0663(String var3) {
      this.m$$4wouJcFMXzK0l6xnOaGSSHVHUtN1Nd2ZCI8kPafCYSGclKcACBDyQblmCSqzLXUm0wIcQ3LnYcS0wzZDaN6WbN9Lwfg6l6Hgk = var3;
   }

   @Override
   public String getName() {
      return this.m$$4wouJcFMXzK0l6xnOaGSSHVHUtN1Nd2ZCI8kPafCYSGclKcACBDyQblmCSqzLXUm0wIcQ3LnYcS0wzZDaN6WbN9Lwfg6l6Hgk;
   }

   @Override
   public boolean m$$XJfe8zasPrE52WENVpPE5Py1YmwKcwiKOo77Qq4d8hwIo3Kq5FDA5nxl0RjVJpxGAzI6i00YE6ZPxXzZt2j3qPOKTKCWKyPDf() {
      return this != OFF;
   }

   // $VF: synthetic method
   private static MioEnum0663[] m$$mJZI4sawFKyAsOGiviaiu9ZfVTYR8GIXZbTreTFheVhODJrLojdjvJbSg98FTeb0o9aNrnF0n98AD0phkS8m86wN90B6WjyN7() {
      return new MioEnum0663[]{BOTH, FILL, LINE, PLAIN, OFF};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
