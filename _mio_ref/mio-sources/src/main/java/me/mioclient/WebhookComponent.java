package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.net.URI;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class WebhookComponent extends MioType0758 {
   public WebhookComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      Command var4 = var1x -> {
         int var4x = -495590945;
         MioType0906 var3x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
         MioContract1666 var2x = var3x.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK(var4x);
         if (var2x == null) {
            String var5x = recoveredText$16();
            MutableText var10000x = Text.literal(var5x);
            int var7x = -1035361;
            MutableText var6x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var6x, var7x);
         } else {
            String var8x = recoveredText$17();
            MutableText var18x = Text.literal(var8x);
            int var10x = -772590768;
            MioType0906 var9x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
            String var10002x = var9x.m$$ngxOTYPExjZUUQCa1NnVRD7QgLBBNmD4uB5eR4C2j3gjz9uCIbxNv5QyqG10FMToOaVEMs24M1itVrYMIsTnAK4lw8SpcKIHR(var10x);
            int var13x = 748611929;
            String var12x = var10002x;
            WebhookComponent var11x = this;
            MutableText var15x = var11x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12x, var13x);
            MutableText var14x = var18x;
            var18x = var14x.append((Text)var15x);
            int var17x = -1035361;
            MutableText var16x = var18x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16x, var17x);
         }

         return 1;
      };
      LiteralArgumentBuilder var3 = var10001;
      ArgumentBuilder var6 = var3.executes(var4);
      LiteralArgumentBuilder var5 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var5.then(var6);
      String var7 = recoveredText$2();
      var10001 = MioType0758.literal(var7);
      String var10002 = recoveredText$0();
      StringArgumentType var9 = StringArgumentType.greedyString();
      String var8 = var10002;
      RequiredArgumentBuilder var39 = MioType0758.argument(var8, var9);
      Command var11 = var1x -> {
         String var10001x = recoveredText$0();
         Class<String> var6x = String.class;
         String var5x = var10001x;
         CommandContext<?> var4x = var1x;
         String var2x = var4x.getArgument(var5x, var6x);

         try {
            String var8x = var2x;
            MioType0906.MioEnum0907 var7x = MioType0906.MioEnum0907.TELEGRAM;
            MioType0906.MioEnum0907 var3x;
            if (var7x.m$$jxxABJVJA14dut4GDeJ4YAfNuymueSKC6yfabvAyGSwdPkh44R8CG1KXgG1bntwNCZtsKFpeb1mnm1AoP6G2X2cfFHHp95daQ(var8x)) {
               var3x = MioType0906.MioEnum0907.TELEGRAM;
            } else {
               String var10x = recoveredText$10();
               String var9x = var2x;
               if (!var9x.startsWith(var10x)) {
                  String var12x = recoveredText$11();
                  String var11x = var2x;
                  if (!var11x.startsWith(var12x)) {
                     var2x = new MioType1511()
                        .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x)
                        .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$12());
                  }
               }

               String var13x = var2x;
               URI.create(var13x);
               var3x = MioType0906.MioEnum0907.DISCORD;
            }

            MioType0906.MioEnum0907 var14x = var3x;
            switch (WebhookComponentEnumSwitches.m$$ngxOTYPExjZUUQCa1NnVRD7QgLBBNmD4uB5eR4C2j3gjz9uCIbxNv5QyqG10FMToOaVEMs24M1itVrYMIsTnAK4lw8SpcKIHR[var14x.ordinal()]) {
               case 1:
                  MioType0906 var40x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
                  MioType1003 var16x = new MioType1003(var2x);
                  MioType0906 var15x = var40x;
                  var15x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16x);
                  break;
               case 2:
                  MioType0906 var39x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
                  MioType0668 var18x = new MioType0668(var2x, "");
                  MioType0906 var17x = var39x;
                  var17x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18x);
            }

            String var19x = recoveredText$13();
            MutableText var41x = Text.literal(var19x);
            int var21x = -772590768;
            MioType0906 var20x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
            String var10002x = var20x.m$$ngxOTYPExjZUUQCa1NnVRD7QgLBBNmD4uB5eR4C2j3gjz9uCIbxNv5QyqG10FMToOaVEMs24M1itVrYMIsTnAK4lw8SpcKIHR(var21x);
            int var24x = 748611929;
            String var23x = var10002x;
            WebhookComponent var22x = this;
            MutableText var26x = var22x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var23x, var24x);
            MutableText var25x = var41x;
            var41x = var25x.append((Text)var26x);
            int var28x = -1035362;
            MutableText var27x = var41x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var27x, var28x);
            if (var3x == MioType0906.MioEnum0907.TELEGRAM) {
               String var29x = recoveredText$14();
               var41x = Text.literal(var29x);
               int var31x = -627233106;
               int var30x = -1035363;
               MessageSignatureData var44 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                  var30x, var31x
               );
               MioType0941.MioEnum0942 var34x = MioType0941.MioEnum0942.MID;
               MessageSignatureData var33x = var44;
               MutableText var32x = var41x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var32x, var33x, var34x);
            }
         } catch (Exception var38x) {
            String var35x = recoveredText$15();
            MutableText var10000x = Text.literal(var35x);
            int var37x = -1035362;
            MutableText var36x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var36x, var37x);
         }

         return 1;
      };
      RequiredArgumentBuilder var10 = var39;
      ArgumentBuilder var13 = var10.executes(var11);
      LiteralArgumentBuilder var12 = var10001;
      ArgumentBuilder var15 = var12.then(var13);
      LiteralArgumentBuilder var14 = var10000;
      var10000 = (LiteralArgumentBuilder)var14.then(var15);
      String var16 = recoveredText$3();
      var10001 = MioType0758.literal(var16);
      var10002 = recoveredText$4();
      int var17 = -931208301;
      MioType0278 var19 = MioType0278.fancyString(var17);
      String var18 = var10002;
      RequiredArgumentBuilder var41 = MioType0758.argument(var18, var19);
      Command var21 = var1x -> {
         int var5x = -495590945;
         MioType0906 var4x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
         if (var4x.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK(var5x) instanceof MioType0668 var2x) {
            String var31x = recoveredText$4();
            Class<String> var14x = String.class;
            String var13x = var31x;
            CommandContext<?> var12x = var1x;
            String var27x = var12x.getArgument(var13x, var14x);
            short var28x = 7470;
            MioType0906 var32x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
            int var16x = 614384484;
            MioType0668 var15x = var2x;
            MioType0668 var18x = new MioType0668(
               var15x.m$$ZNDTlPxu5HlFtKCgLyUxvHR4wnFS5lXI3xgh606YBPiX00fzTy4gouOLQAZNAB6bgo9kZHhFONAzwiAdshS0qcJwBCqpaRkMC(var16x), var27x
            );
            MioType0906 var17x = var32x;
            var17x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18x);
            String var19x = recoveredText$9();
            MutableText var29x = Text.literal(var19x);
            int var22x = 748611929;
            String var21x = var27x;
            WebhookComponent var20x = this;
            MutableText var24x = var20x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var21x, var22x);
            MutableText var23x = var29x;
            MutableText var30x = var23x.append((Text)var24x);
            int var26x = -1035363;
            MutableText var25x = var30x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var25x, var26x);
            return 1;
         } else {
            String var6x = recoveredText$7();
            MutableText var10000x = Text.literal(var6x);
            int var8x = -627233106;
            int var7x = -1035363;
            MessageSignatureData var10001x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var7x, var8x
            );
            MioType0941.MioEnum0942 var11x = MioType0941.MioEnum0942.MID;
            MessageSignatureData var10x = var10001x;
            MutableText var9x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var9x, var10x, var11x);
            return 1;
         }
      };
      RequiredArgumentBuilder var20 = var41;
      ArgumentBuilder var23 = var20.executes(var21);
      LiteralArgumentBuilder var22 = var10001;
      var10001 = (LiteralArgumentBuilder)var22.then(var23);
      Command var25 = var1x -> {
         int var5x = -495590945;
         MioType0906 var4x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
         if (var4x.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK(var5x) instanceof MioType0668 var2x) {
            int var13x = 1441706774;
            MioType0668 var12x = var2x;
            String var22x = var12x.m$$urAAUlCojbi6TZfQnZLkOvOMcoB3bmysato9mj3C0VAE2ftgLQ5fWYKgphrhY5ZCtUYFP2kdlQVblB9ImGyrT7IqHm4a9zzO5(var13x);
            String var14x = recoveredText$8();
            MutableText var23x = Text.literal(var14x);
            int var17x = 748611929;
            String var16x = var22x;
            WebhookComponent var15x = this;
            MutableText var19x = var15x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var16x, var17x);
            MutableText var18x = var23x;
            var23x = var18x.append((Text)var19x);
            int var21x = -1035363;
            MutableText var20x = var23x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var20x, var21x);
            return 1;
         } else {
            String var6x = recoveredText$7();
            MutableText var10000x = Text.literal(var6x);
            int var8x = -627233106;
            int var7x = -1035363;
            MessageSignatureData var10001x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var7x, var8x
            );
            MioType0941.MioEnum0942 var11x = MioType0941.MioEnum0942.MID;
            MessageSignatureData var10x = var10001x;
            MutableText var9x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var9x, var10x, var11x);
            return 1;
         }
      };
      LiteralArgumentBuilder var24 = var10001;
      ArgumentBuilder var27 = var24.executes(var25);
      LiteralArgumentBuilder var26 = var10000;
      var10000 = (LiteralArgumentBuilder)var26.then(var27);
      String var28 = recoveredText$5();
      var10001 = MioType0758.literal(var28);
      Command var30 = var0 -> {
         short var10000x = 7469;
         Object var2x = null;
         MioType0906 var1x = MioClient.m$$hZh8yFKF1B1B3xuG7nwCWVoVRceAY2MwUMhl7QMQn4JBzkpjRfBhqdV4qjom1PVFqpmMWCTgUCMX0Vc5uRn6RYOn99G5FXHFl;
         var1x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((MioContract1666)var2x);
         String var3x = recoveredText$6();
         MutableText var6x = Text.literal(var3x);
         int var5x = -1035363;
         MutableText var4x = var6x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var4x, var5x);
         return 1;
      };
      LiteralArgumentBuilder var29 = var10001;
      ArgumentBuilder var32 = var29.executes(var30);
      LiteralArgumentBuilder var31 = var10000;
      var31.then(var32);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "webhook";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "get";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "set";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "chatid";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "id";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Your webhook URL has been cleared out";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Chat ID is not supported for current webhook.";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Your webhook Chat ID is ";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Your webhook Chat ID has been updated to ";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "http://";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "https://";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "https://\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Your webhook has been updated to ";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "You need to setup a Chat ID for your webhook.";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "The provided webhook URL is invalid";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "You don't have a webhook URL set";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "Your webhook URL is ";
   }
}
