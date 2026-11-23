package me.mioclient;

import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;

public class MioType1390 implements MioContract0199 {
   private final short[] m$$zB1li51bHizeJEtq1aYD264FwdYyDnyyhPYN6pWbk1ejRVUDbYfWdrvtfebqAWKlb8yma4tlHhvl5fDm9vkKoOJ51RI90tXTe;
   private final int m$$DBu7YFAKnKvIdC6piap2sjiSvLx5rcsdyGAINHzHfzp3HLIWxbUh833uEqUUajsvVqp7vnZBhfRmSOQudXVsUbi4Jkakf5h4P;

   public MioType1390(int var1, InputStream var2) {
      this.m$$DBu7YFAKnKvIdC6piap2sjiSvLx5rcsdyGAINHzHfzp3HLIWxbUh833uEqUUajsvVqp7vnZBhfRmSOQudXVsUbi4Jkakf5h4P = var1;

      try {
         byte[] var3 = var2.readAllBytes();
         this.m$$zB1li51bHizeJEtq1aYD264FwdYyDnyyhPYN6pWbk1ejRVUDbYfWdrvtfebqAWKlb8yma4tlHhvl5fDm9vkKoOJ51RI90tXTe = m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(
            var3, 317649511
         );
      } catch (Throwable var4) {
         throw new RuntimeException("Couldn't accumulate character range.");
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1148 var1) {
      int var2 = this.m$$DBu7YFAKnKvIdC6piap2sjiSvLx5rcsdyGAINHzHfzp3HLIWxbUh833uEqUUajsvVqp7vnZBhfRmSOQudXVsUbi4Jkakf5h4P;

      for (short var6 : this.m$$zB1li51bHizeJEtq1aYD264FwdYyDnyyhPYN6pWbk1ejRVUDbYfWdrvtfebqAWKlb8yma4tlHhvl5fDm9vkKoOJ51RI90tXTe) {
         var2 += var6;
         var1.accept((char)var2);
      }
   }

   private static short[] m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(byte[] var0, int var1) {
      ShortBuffer var2 = ByteBuffer.wrap(var0).asShortBuffer();
      short[] var3 = new short[var2.remaining()];
      var2.get(var3);
      return var3;
   }
}
