package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class HelpComponent extends MioType0758 {
   public HelpComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      File var2 = new File(recoveredText$1());
      if (!var2.exists()) {
         MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var10001 = () -> {
            String var1x = recoveredText$5();
            MutableText var10000x = Text.literal(var1x);
            int var3x = -627233106;
            short var2x = -1001;
            MessageSignatureData var5x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var2x, var3x
            );
            MutableText var4x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var4x, var5x);
            String var6x = recoveredText$6();
            var10000x = Text.literal(var6x);
            UIModule var7x = UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc;
            Keybind var8 = var7x.getKeybind();
            String var10002 = var8.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
            int var11 = 748611929;
            String var10 = var10002;
            HelpComponent var9 = this;
            MutableText var13 = var9.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10, var11);
            MutableText var12 = var10000x;
            var10000x = var12.append((Text)var13);
            int var15 = -627233106;
            short var14 = -1002;
            MessageSignatureData var17 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var14, var15
            );
            MutableText var16 = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17);
            String var18 = recoveredText$7();
            var10000x = Text.literal(var18);
            int var19 = -1547762605;
            var10002 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var19);
            int var22 = 748611929;
            String var21 = var10002;
            HelpComponent var20 = this;
            MutableText var24 = var20.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var21, var22);
            MutableText var23 = var10000x;
            var10000x = var23.append((Text)var24);
            int var26 = -627233106;
            short var25 = -1003;
            MessageSignatureData var28 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var25, var26
            );
            MutableText var27 = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var27, var28);
         };
         byte var5 = 0;
         Runnable var4 = var10001;
         MioType0530 var3 = var10000;
         var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5);
      }

      Command var7 = var0 -> {
         ArrayList var1x = new ArrayList();
         MioType1681 var3x = MioClient.m$$ekoFkoxrNbpTPfptwSYFSqrCIi7OGixyjCXEdw2ZXrtdU1FY3yt8ZQVISZrI0VJFwzTbwbuMgVOyMcSRGnyN1yxcRhB1RCrYW;
         List var10000x = (List)var3x.getRegistry();
         Consumer<MioType0758> lambdaLocal5 = var1xx -> {
            MioType0758 var2xx = var1xx;
            String var4xx = var2xx.getName();
            List var3xx = var1x;
            var3xx.add(var4xx);
         };
         List var4x = var10000x;
         var4x.forEach(lambdaLocal5);
         MutableText var2x = Text.empty();
         String var10001x = recoveredText$2();
         Object[] var10002 = new Object[1];
         ArrayList var6x = var1x;
         int var7x = var6x.size();
         var10002[0] = var7x;
         Object[] var9 = var10002;
         String var8 = var10001x;
         String var11 = var8.formatted(var9);
         MutableText var10 = var2x;
         var10.append(var11);
         var10001x = recoveredText$3();
         ArrayList var13 = var1x;
         String var12 = var10001x;
         String var14 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.join(var12, var13))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4());
         Text var16 = Text.of(var14);
         MutableText var15 = var2x;
         var15.append(var16);
         MessageSignatureData var18 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var17 = var2x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var17, var18);
         return 1;
      };
      LiteralArgumentBuilder var6 = var1;
      var6.executes(var7);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "help";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "mio-fabric";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Commands (%d): ";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "\u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Welcome to Mio!";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "The UI bind is ";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "The command prefix is ";
   }
}
