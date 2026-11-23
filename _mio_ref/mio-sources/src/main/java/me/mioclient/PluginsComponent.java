package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.awt.Color;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;
import net.minecraft.util.crash.CrashException;

public final class PluginsComponent extends MioType0758 {
   private static final String m$$wuzJdtay7xHfnpgEly6NbNpPf2vMWkHcwNhBGjEZXW2X9uGFcroT6AjjzWYiFb3EbOJfxR9S2qE0HNEpWxZBCaEWYfN9jdrlS = "fabric-command-api-v2";
   private final MioType0557 stopwatch = new MioType0557();
   private boolean m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh;

   public PluginsComponent() {
      super(recoveredText$0());
      PluginsComponent var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      Command var3 = var1x -> {
         short var10000 = -4197;
         RequestCommandCompletionsC2SPacket var2x = new RequestCommandCompletionsC2SPacket(0, "/");
         MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var2x);
         String var3x = recoveredText$5();
         MutableText var10 = Text.literal(var3x);
         int var5 = -627233106;
         byte var4 = -3;
         MessageSignatureData var7 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var4, var5
         );
         MutableText var6 = var10;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var6, var7);
         int var9 = -1036018400;
         MioType0557 var8 = this.stopwatch;
         var8.reset(var9);
         this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = true;
         return 1;
      };
      LiteralArgumentBuilder var2 = var1;
      var2.executes(var3);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      if (this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh) {
         int var7 = -1642444778;
         long var5 = 3000L;
         MioType0557 var4 = this.stopwatch;
         if (var4.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var7)) {
            this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
            ClientPlayNetworkHandler var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            CommandDispatcher var9 = var8.getCommandDispatcher();
            RootCommandNode var10 = var9.getRoot();
            Collection var11 = var10.getChildren();
            Stream var10000 = var11.stream();
            Function<CommandNode, String> lambdaLocal13 = CommandNode::getName;
            Stream var12 = var10000;
            var10000 = var12.map(lambdaLocal13);
            Predicate<String> lambdaLocal15 = var0 -> {
               String var2x = recoveredText$4();
               String var1x = var0;
               return !var1x.contains(var2x);
            };
            Stream var14 = var10000;
            Stream var16 = var14.filter(lambdaLocal15);
            List var2 = var16.toList();
            List var17 = var2;
            if (var17.isEmpty()) {
               String var18 = recoveredText$1();
               MutableText var46 = Text.literal(var18);
               int var20 = -627233106;
               byte var19 = -3;
               MessageSignatureData var22 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  var19, var20
               );
               MutableText var21 = var46;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var21, var22);
            } else {
               int var25 = -1433588972;
               List var24 = var2;
               PluginsComponent var23 = this;
               Text var47 = var23.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var24, var25);
               int var27 = -627233106;
               byte var26 = -3;
               MessageSignatureData var29 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  var26, var27
               );
               Text var28 = var47;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
            }
         }

         MioType1552.MioType1554 var30 = var1;
         if (var30.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof CommandSuggestionsS2CPacket var44
            )
          {
            this.m$$Qnkst0faaXAuCZF1hzH3AHLBixZTsgPPvsNqDh71j9OisQtmULg3Lvkq4x3j1hmT84X5bBaiW1Zmcs2VgQuCF7KXTJImIjFPh = false;
            CommandSuggestionsS2CPacket var31 = var44;
            Suggestions var32 = var31.getSuggestions();
            List var33 = var32.getList();
            Stream var10001 = var33.stream();
            Function<Suggestion, String> lambdaLocal35 = Suggestion::getText;
            Stream var34 = var10001;
            Stream var36 = var34.map(lambdaLocal35);
            List var49 = var36.toList();
            int var39 = -1433588972;
            List var38 = var49;
            PluginsComponent var37 = this;
            Text var48 = var37.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var38, var39);
            int var41 = -627233106;
            byte var40 = -3;
            MessageSignatureData var43 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var40, var41
            );
            Text var42 = var48;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43);
         }
      }
   }

   private Text m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Iterable var1, int var2) {
      HashSet var3 = new HashSet();
      Iterable var7 = var1;
      Iterator var4 = var7.iterator();

      while (true) {
         Iterator var8 = var4;
         if (!var8.hasNext()) {
            Function<String, Text> lambdaLocal16 = var0 -> {
               String var1x = var0;
               MutableText var10000x = Text.literal(var1x);
               UnaryOperator<Style> lambdaLocal3 = var0x -> {
                  Supplier<Integer> lambdaLocal2 = () -> {
                     Color var0xx = MioType1030.m$$4XZ2ozYHCTKJWLcJeAkzdlAzcgCwmxEyPKFbrAfCQQ1oHrlHtgV7AYqW8rkR4Npxh62J1gPVs5m0Cj5vVxgOw510vF9iRqU1v();
                     int var1xxx = var0xx.hashCode();
                     return var1xxx;
                  };
                  Style var1xx = var0x;
                  return MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1xx, lambdaLocal2);
               };
               MutableText var2x = var10000x;
               return var2x.styled(lambdaLocal3);
            };
            HashSet var15 = var3;
            Text var30 = Texts.join(var15, lambdaLocal16);
            MutableText var10000 = Text.empty();
            String var18 = recoveredText$2();
            MutableText var17 = var10000;
            var10000 = var17.append(var18);
            HashSet var19 = var3;
            int var20 = var19.size();
            String var21 = String.valueOf(var20);
            MutableText var10001 = Text.literal(var21);
            Formatting var23 = Formatting.GRAY;
            MutableText var22 = var10001;
            MutableText var25 = var22.formatted(var23);
            MutableText var24 = var10000;
            var10000 = var24.append((Text)var25);
            String var27 = recoveredText$3();
            MutableText var26 = var10000;
            var10000 = var26.append(var27);
            Text var29 = var30;
            MutableText var28 = var10000;
            return var28.append(var29);
         }

         Iterator var9 = var4;
         String var5 = (String)var9.next();
         String var11 = ":";
         String var10 = var5;
         String[] var6 = var10.split(var11);
         if (var6.length > 1) {
            String var12 = var6[0];
            if (!var12.isEmpty()) {
               String var14 = var6[0];
               HashSet var13 = var3;
               var13.add(var14);
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "plugins";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Couldn't get plugins";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Found plugins [";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "]: ";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "fabric-command-api-v2";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Fetching plugins...";
   }
}
