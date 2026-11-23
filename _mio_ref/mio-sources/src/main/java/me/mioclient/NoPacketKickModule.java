package me.mioclient;

import org.slf4j.Logger;

public class NoPacketKickModule extends Module {
   public MioType0042 m$$lioYuPaw96zlxG4JAPiC3lI0B54mWbvhpJ8AGwUFwTcJuV2JCx8Iq7kyMQGN0J9EzqlOB1j6kbpYCY96wkIlnq2OJBbg0Abvn;

   public NoPacketKickModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      NoPacketKickModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var4 = 11325847;
      boolean var3 = false;
      NoPacketKickModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   public void m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Throwable var1, int var2) {
      MioType0042 var4 = this.m$$lioYuPaw96zlxG4JAPiC3lI0B54mWbvhpJ8AGwUFwTcJuV2JCx8Iq7kyMQGN0J9EzqlOB1j6kbpYCY96wkIlnq2OJBbg0Abvn;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         try {
            Logger var10000 = m$$7yOAzy6zUaDtL14XyGYNTibaj5Toijy12FvVVGU117D1GMXOsx6Wbs70mn44utMnlkBJf88TpWH5zqbKf2yX2hO0HWrqnP8CZ;
            String var10001 = recoveredText$2();
            Throwable var6 = var1;
            String var9 = var6.getLocalizedMessage();
            String var8 = var10001;
            Logger var7 = var10000;
            var7.warn(var8, var9);
         } catch (Throwable var10) {
         }
      }
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "NoPacketKick";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Cancels broken packets that may cause you getting kicked.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Intercepted exception: {}";
   }
}
