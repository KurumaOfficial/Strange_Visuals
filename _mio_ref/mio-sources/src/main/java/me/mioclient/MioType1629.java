package me.mioclient;

import java.util.LinkedList;
import java.util.Queue;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.crash.CrashException;

public class MioType1629 implements MioContract1416 {
   protected final Queue m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi = new LinkedList();
   private final WarpModule m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;

   public MioType1629(WarpModule var1) {
      MioType1629 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
      this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ = var1;
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var3 = 1653250477;
      WarpModule var2 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;
      if (!var2.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var3)) {
         MioType0042 var4 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
         if (var4.getValue() == WarpModule.MioEnum0295.PLAIN) {
            WarpModule var10000 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;
            MioType0042 var5 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$QmTUkfDJJjIKwyG6uMYrD2m8Xp2KGkjSouGhtdSSIFaHc8tGFW5WZ4UBdElomCcA8lV5qF8zxtd9btYJqtzIHcDeWIH1OGr14;
            Integer var6 = (Integer)var5.getValue();
            int var10001 = var6;
            int var10002 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG;
            MioType0042 var7 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$fUJORZrH5DytqccdZ6JEjn3YkfADUddjspqCBl4eCwA6C0hPlgobfGts7L4hH93zSiu6sWUZ6B4FaXUaCnYYioNlMBgFkXQr4;
            Integer var8 = (Integer)var7.getValue();
            int var10 = var10002 + var8;
            int var9 = var10001;
            var10000.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG = Math.min(var9, var10);
            return;
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1629 var4 = this;
      if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         WarpModule var5 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;
         if (var5.isToggled()) {
            MioType0042 var6 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
            if (var6.getValue() == WarpModule.MioEnum0295.ALTERNATIVE) {
               MioType1552.MioType1555 var7 = var1;
               if (var7.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommonPongC2SPacket var2
                  )
                {
                  int var9 = 1644981955;
                  WarpModule var8 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;
                  if (!var8.m$$8FEmC3zF1v6OjHbx6Fp5tgFZGKtEer736G0oeDxRgW8i1yk1w7SJSxoj6uofdfrMrPX3aBlhcd966qXCRSVZscRqVkr1zaMBG(var9)) {
                     Queue var10 = this.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
                     int var10000 = var10.size();
                     MioType0042 var11 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$QmTUkfDJJjIKwyG6uMYrD2m8Xp2KGkjSouGhtdSSIFaHc8tGFW5WZ4UBdElomCcA8lV5qF8zxtd9btYJqtzIHcDeWIH1OGr14;
                     Integer var12 = (Integer)var11.getValue();
                     if (var10000 < var12) {
                        MioType1552.MioType1555 var13 = var1;
                        var13.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                        CommonPongC2SPacket var15 = var2;
                        Queue var14 = this.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
                        var14.add(var15);
                     }
                  }

                  Queue var16 = this.m$$Y5rQyjUHVUyeNxjZJPGMVnsYjtYWLWIc8EV5zyBDVeWMZfap8oft86nGSnXXjX1HjTQjZ3nEFcYO1luvUj2zRd1KpUa6s5iCi;
                  if (!var16.isEmpty()) {
                     MioType1552.MioType1555 var17 = var1;
                     var17.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
                  }
               }
            }
         }

         MioType0042 var18 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$3sKULAMpTKoM1QCKj67Z6D9xtYdaSDwiNJc3BG82sMKvgPF8TWG6DvOQekexSlTYzDf7rW8r2vkofg8xuu44i5IX3njQb5Foj;
         if (var18.getValue() == WarpModule.MioEnum0295.PLAIN) {
            MioType1552.MioType1555 var19 = var1;
            if (var19.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerMoveC2SPacket) {
               int var21 = 1653250477;
               WarpModule var20 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;
               if (!var20.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var21)
                  || this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG
                     == 0) {
                  return;
               }

               WarpModule var22 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ;
               if (!var22.isToggled()) {
                  MioType0042 var23 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$rGwV7nwel1cZRCeU8PWsWrKofLvLjDFyD1yI7S07V8Hgp1y6vTgqXjznpzcv9LqLIhou9V4EJCI2S5AHPtBXWL8UBqhJR6MJd;
                  if (var23.getValue() == MioEnum0996.HOLD) {
                     return;
                  }
               }

               int var25 = this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG
                  - 1;
               byte var24 = 0;
               this.m$$PJrKX3StigmgcEU6cBy1Mck6IXtZsnMahIl3Qa9I3L8tVmUATerqLgkKe8zqHTGLsjKV7ipGYYSjktKoWWZYgfioKuTdj6TyQ.m$$C1dw22zXlOVj5Zbo944BewsqgckxVcmqpRQ3W8jjE5FytdNDxEB6XLd6sRCrfs4bEfqOIxXRsBKSwHkrRctD35uiPAC1tPPEG = Math.max(
                  var24, var25
               );
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
