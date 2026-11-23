package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Set;
import net.minecraft.command.CommandSource;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class MioType0026 extends MioType0758 {
   public MioType0026() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$2();
      StringArgumentType var4 = StringArgumentType.word();
      String var3 = var10002;
      RequiredArgumentBuilder var23 = MioType0758.argument(var3, var4);
      Command var6 = var0 -> {
         String var10001x = recoveredText$2();
         Class<String> var4x = String.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         String var5x = var2x.getArgument(var3x, var4x);
         String var1x = var5x.toLowerCase();
         int var7x = 439699255;
         MioType0494 var6x = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
         Set var10000x = var6x.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var7x);
         String var9x = var1x;
         Set var8x = var10000x;
         if (var8x.contains(var9x)) {
            String var10x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
            MutableText var20x = Text.literal(var10x);
            MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var11x = var20x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
         } else {
            int var14x = 439699255;
            MioType0494 var13x = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
            var10000x = var13x.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var14x);
            String var16x = var1x;
            Set var15x = var10000x;
            var15x.add(var16x);
            String var17x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
            MutableText var22x = Text.literal(var17x);
            MessageSignatureData var19x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var18x = var22x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18x, var19x);
         }

         return 1;
      };
      RequiredArgumentBuilder var5 = var23;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var10001;
      ArgumentBuilder var10 = var7.then(var8);
      LiteralArgumentBuilder var9 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var9.then(var10);
      String var11 = recoveredText$3();
      var10001 = MioType0758.literal(var11);
      var10002 = recoveredText$2();
      StringArgumentType var13 = StringArgumentType.word();
      String var12 = var10002;
      RequiredArgumentBuilder var25 = MioType0758.argument(var12, var13);
      SuggestionProvider var15 = (var0, var1x) -> {
         int var3x = 439699255;
         MioType0494 var2x = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
         Set var10000x = var2x.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var3x);
         SuggestionsBuilder var5x = var1x;
         Set var4x = var10000x;
         return CommandSource.suggestMatching(var4x, var5x);
      };
      RequiredArgumentBuilder var14 = var25;
      RequiredArgumentBuilder var26 = var14.suggests(var15);
      Command var17 = var0 -> {
         String var10001x = recoveredText$2();
         Class<String> var4x = String.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         String var5x = var2x.getArgument(var3x, var4x);
         String var1x = var5x.toLowerCase();
         int var7x = 439699255;
         MioType0494 var6x = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
         Set var10000x = var6x.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var7x);
         String var9x = var1x;
         Set var8x = var10000x;
         if (var8x.contains(var9x)) {
            String var10x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$4());
            MutableText var20x = Text.literal(var10x);
            MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var11x = var20x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
            int var14x = 439699255;
            MioType0494 var13x = MioClient.m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3;
            var10000x = var13x.m$$7adEFfz1IooMAgGKODPgTgTI9V2LY3yngNHwSOk1I9dkZvTehK55OohLYfGvyg51jf3UtDsQRxKZCFi26BjpedXKinbx8jOwA(var14x);
            String var16x = var1x;
            Set var15x = var10000x;
            var15x.remove(var16x);
         } else {
            String var17x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$5());
            MutableText var22x = Text.literal(var17x);
            MessageSignatureData var19x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var18x = var22x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18x, var19x);
         }

         return 1;
      };
      RequiredArgumentBuilder var16 = var26;
      ArgumentBuilder var19 = var16.executes(var17);
      LiteralArgumentBuilder var18 = var10001;
      ArgumentBuilder var21 = var18.then(var19);
      LiteralArgumentBuilder var20 = var10000;
      var20.then(var21);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "ignore";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "\u0001 is no longer ignored";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "You are not ignoring \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "You are already ignoring \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Player \u0001 has been ignored";
   }
}
