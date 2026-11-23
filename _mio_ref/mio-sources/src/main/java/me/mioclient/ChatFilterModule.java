package me.mioclient;

import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class ChatFilterModule extends Module {
   public MioType0042 m$$G2jM7oMsSb8CHQRIygMuwINECcizoB9VZTuvBM0mQYCINCOFJF5MEFBjscJl9ucXlWpdS6d8GEPMmQFuhWDEXXpaQPWqugvxF;
   private MioType0042 m$$bGv7MCDxdAMJ9gzYwRqqEik1wyDqmvMqUZnt7HaPrP5eG67XQalM3GfGJt5zgYCQkdSj665B5oXvpNrLBpWgV7SjDGVGSxDOq;
   private MioType0042 m$$DXaAQJFpfg6nWNa0Z8Zw734sB48im46IvGF36Wn438MQvmB939scEZ9JSeLLYdpAwmtiBRE6iyockksuRsWtHPXQj9NBC6LVO;
   private String m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn;

   public ChatFilterModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MISC);
      ChatFilterModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn = null;
   }

   @Override
   public void onEnable() {
      ChatFilterModule var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var4 = 449347163;
         MioType1451 var3 = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
         if (var3.isEmpty(var4)) {
            String var10000 = recoveredText$2();
            Object[] var10001 = new Object[1];
            int var5 = -1547762605;
            var10001[0] = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var5);
            Object[] var7 = var10001;
            String var6 = var10000;
            String var1 = var6.formatted(var7);
            String var8 = var1;
            Text var13 = Text.of(var8);
            ChatFilterModule var9 = this;
            MessageSignatureData var14 = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);
            MioType0941.MioEnum0942 var12 = MioType0941.MioEnum0942.LOW;
            MessageSignatureData var11 = var14;
            Text var10 = var13;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11, var12);
         }
      }

      this.m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn = null;
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 200)
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0202 var1) {
      MioType0202 var4 = var1;
      if (var4.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
         MioType0202 var5 = var1;
         if (var5.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP() != null) {
            MioType0202 var6 = var1;
            MessageIndicator var2 = var6.m$$IQzEA2fcXDgP5LvuQrDJTb1Al1Ts0SkI98x7HjoiPnvfRkqNHZajEYvOBWTYMqyK8vxG5nmW5EsXtJ9a9A2gcjkFaRGIoA47G();
            if (var2 != null && var2 != MessageIndicator.system() && var2 != MessageIndicator.singlePlayer() && var2 != MessageIndicator.notSecure()) {
               return;
            }

            MioType0202 var7 = var1;
            Text var8 = var7.m$$8FvRdaEkUA8SOtkPTwajL7omp7JFVoJ1vXqt9231MsmEkBQp94eK8jqKbFQnhr1tuaAtNoRVwlwoPlb3GTzArWbchAzcTFNXP();
            String var3 = var8.getString();
            if (var3 != null) {
               MioType0042 var9 = this.m$$bGv7MCDxdAMJ9gzYwRqqEik1wyDqmvMqUZnt7HaPrP5eG67XQalM3GfGJt5zgYCQkdSj665B5oXvpNrLBpWgV7SjDGVGSxDOq;
               Boolean var10 = (Boolean)var9.getValue();
               if (var10 && this.m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn != null) {
                  String var12 = this.m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn;
                  String var11 = var3;
                  if (var11.contains(var12)) {
                     this.m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn = null;
                     return;
                  }
               }

               MioType0042 var13 = this.m$$DXaAQJFpfg6nWNa0Z8Zw734sB48im46IvGF36Wn438MQvmB939scEZ9JSeLLYdpAwmtiBRE6iyockksuRsWtHPXQj9NBC6LVO;
               Boolean var14 = (Boolean)var13.getValue();
               if (var14) {
                  int var16 = -890549407;
                  String var15 = var3;
                  if (MioType0941.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var15, var16)) {
                     return;
                  }
               }

               int var18 = 449347163;
               MioType1451 var17 = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
               if (!var17.isEmpty(var18)) {
                  int var21 = -740362866;
                  String var20 = var3;
                  MioType1451 var19 = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
                  if (var19.m$$RO51h0wRQcVICYbRwRjohGxCcg3TjsghK4Iw0M1AS9VV9CL4IObiM3tBAHZektI792BsaSwDVo1bj0YIQHSZFHDvicVMUVaIL(var20, var21)) {
                     MioType0202 var22 = var1;
                     var22.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                  }
               }
            }

            return;
         }
      }
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0576 var1) {
      MioType0576 var2 = var1;
      if (!var2.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
         MioType0576 var3 = var1;
         if (var3.m$$F28vhrC95ZXNgj74MIeaEcnuUfjbsfjqV0oyv25EUjKQZ7KT7qtLn831OcpLL1ThNTPotcGhoOYackWaFcZZlYUWGwR1JBSXS() != null) {
            MioType0042 var4 = this.m$$bGv7MCDxdAMJ9gzYwRqqEik1wyDqmvMqUZnt7HaPrP5eG67XQalM3GfGJt5zgYCQkdSj665B5oXvpNrLBpWgV7SjDGVGSxDOq;
            Boolean var5 = (Boolean)var4.getValue();
            if (var5) {
               MioType0576 var6 = var1;
               this.m$$SkjSvc4g8lRbCh7xomzBlb5gsYuDh0S2JbqIsSjIOA4XIfT1NN8VYgXOYTadqUnk5DOo10LyC4lILMMwdsHiUEHUcydT6bLAn = var6.m$$F28vhrC95ZXNgj74MIeaEcnuUfjbsfjqV0oyv25EUjKQZ7KT7qtLn831OcpLL1ThNTPotcGhoOYackWaFcZZlYUWGwR1JBSXS();
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ChatFilter";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Filters chat messages based on your filters.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "You don't have any chat filters set. Use the \"%schatfilter add <id> <filter>\" command to add new filters.";
   }
}
