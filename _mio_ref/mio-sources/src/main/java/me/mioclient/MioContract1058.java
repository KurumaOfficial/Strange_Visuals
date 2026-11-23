package me.mioclient;

import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public interface MioContract1058 {
   String a = "Failed to compile shader, check Minecraft logs for more details.";

   MioType0600 m$$aGVWehyiEvh7KMq11a1Z6Wk4pM8ApHvED1ujSIzExHLbKWeP5o5rVCJrWVoXPkQGMgt8eZ9GS2yoqe4hQNUaKz7I5OnOt3WFC();

   default void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0546 var1) {
      if (var1.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7 != null) {
         int var5 = 176800035;
         MioType0476 var4 = var1.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7;
         var4.close(var5);
      }

      try {
         MioContract1058 var6 = this;
         var1.m$$WmWl8gdhwRrh36puxmVP7AXEsVDO5l2JQJUK1KYbzp8yZ9zhr2ekZ69opFNJsA6QUYfzBupjuOOZODN96ZpHyNMj6BP280mFd = var6.m$$aGVWehyiEvh7KMq11a1Z6Wk4pM8ApHvED1ujSIzExHLbKWeP5o5rVCJrWVoXPkQGMgt8eZ9GS2yoqe4hQNUaKz7I5OnOt3WFC();
      } catch (Throwable var22) {
         String var3 = a;
         String var10000 = var22.getMessage();
         int var9 = 1938615242;
         String var8 = var10000;
         MioType0997.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var8, var9);
         String var10 = var3;
         MutableText var23 = Text.literal(var10);
         Formatting var12 = Formatting.RED;
         MutableText var11 = var23;
         MutableText var24 = var11.formatted(var12);
         int var14 = -627233106;
         byte var13 = -99;
         MessageSignatureData var10001 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var13, var14
         );
         MioType0941.MioEnum0942 var17 = MioType0941.MioEnum0942.HIGH;
         MessageSignatureData var16 = var10001;
         MutableText var15 = var24;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var15, var16, var17);
         String var10002 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
            var1.m$$XzFV1udFd61DBVFmRkXDSTmTP74GoU9fFXTCS5gXjLLcCWwTuZi5F6EKUwgrx0FU1Sb1UNX1U73kwLuBFXIuOWWik6tzqh3w7
         );
         String var10003 = MioType0590.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(
            var1.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u
         );
         int var21 = -599533593;
         String var20 = var10003;
         String var19 = var10002;
         MioType0546 var18 = var1;
         var1.m$$WmWl8gdhwRrh36puxmVP7AXEsVDO5l2JQJUK1KYbzp8yZ9zhr2ekZ69opFNJsA6QUYfzBupjuOOZODN96ZpHyNMj6BP280mFd = var18.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(
            var19, var20, var21
         );
      }

      var1.m$$I7M6u5339GmCqA8x3j93kNCJa8SJRqc7O3DCPreVbH99tWqegIu20BfZr3rUEJl6xb3sYmZrm3hZIQO57XaaRdH96NagakeV7 = new MioType0476(
         var1.m$$W7IhYPs0fZ08Uz9aNb2hGjcM4LjPYJd6umvhEACecVPiuFOQFvuR6L7qBsmMWUPcmo7QS7DKiETuriK9vW7SSuwEGhpYRiX6u
      );
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }
}
