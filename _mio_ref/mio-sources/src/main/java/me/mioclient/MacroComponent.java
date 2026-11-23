package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.StringRange;
import com.mojang.brigadier.suggestion.Suggestion;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import net.minecraft.client.Keyboard;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.util.Formatting;

public final class MacroComponent extends MioType0758 {
   private boolean m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf;
   private String m$$bcr8G5IqI7SUJIgv4JulXl59i1V3o8MXhWSZZidb6kYVmC39iQzC1KY6XDY3ebNtdshi7ZFPIA9UbwpzzBnhAaIfUkyLYbK93;
   private MioEnum1688 m$$rcOtvLaqLI5WYn93NJu0XQJXCmhB1hYOSCWBEQG0OzatS4nypLiUEE05hGuACTmL6cg5Rc7PYwr9gP1l3r4yXOu5t5ADHfheR;

   public MacroComponent() {
      super(recoveredText$0());
      MacroComponent var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10002 = recoveredText$1();
      Consumer<RequiredArgumentBuilder> lambdaLocal4 = var0 -> {
         Command var2x = var0x -> {
            String var10001x = recoveredText$0();
            Class<MioType1579> var4x = MioType1579.class;
            String var3x = var10001x;
            CommandContext<?> var2xx = var0x;
            MioType1579 var1xx = var2xx.getArgument(var3x, var4x);
            MioType1579 var6x = var1xx;
            MioType0509 var5x = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
            var5x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6x);
            MioType1579 var7x = var1xx;
            String var8x = MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(var7x.getName());
            MutableText var10000x = Text.literal(var8x);
            String var10x = recoveredText$47();
            MutableText var9x = var10000x;
            var10000x = var9x.append(var10x);
            MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var11x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
            return 1;
         };
         RequiredArgumentBuilder var1x = var0;
         var1x.executes(var2x);
      };
      String var3 = var10002;
      MacroComponent var2 = this;
      LiteralArgumentBuilder var6 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var3, lambdaLocal4
      );
      LiteralArgumentBuilder var5 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var5.then(var6);
      var10002 = recoveredText$2();
      Consumer<RequiredArgumentBuilder> lambdaLocal9 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      String var8 = var10002;
      MacroComponent var7 = this;
      LiteralArgumentBuilder var11 = var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var8, lambdaLocal9
      );
      LiteralArgumentBuilder var10 = var10000;
      var10000 = (LiteralArgumentBuilder)var10.then(var11);
      String var12 = recoveredText$3();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var12);
      var10002 = recoveredText$4();
      int var13 = -931208301;
      MioType0278 var15 = MioType0278.fancyString(var13);
      String var14 = var10002;
      RequiredArgumentBuilder var74 = MioType0758.argument(var14, var15);
      String var10003 = recoveredText$5();
      MioType1228 var17 = new MioType1228(MioEnum1688.class, recoveredText$6());
      String var16 = var10003;
      RequiredArgumentBuilder var79 = MioType0758.argument(var16, var17);
      String var10004 = recoveredText$7();
      MioType1190 var19 = new MioType1190();
      String var18 = var10004;
      RequiredArgumentBuilder var81 = MioType0758.argument(var18, var19);
      int var21 = -632777146;
      MacroComponent var20 = this;
      RequiredArgumentBuilder var10005 = var20.m$$q0uGMYhpLYZd5UQLPDBqGLyrCMBPn4mpPznNVf1oHGfR16ecZsS8o73UIHcnTBFBp2bkr2rdZh4XxZHk6GbWskYxp2he7utHQ(var21);
      Command var23 = var0 -> {
         String var10001x = recoveredText$4();
         Class<String> var8x = String.class;
         String var7x = var10001x;
         CommandContext<?> var6x = var0;
         String var1x = var6x.getArgument(var7x, var8x);
         var10001x = recoveredText$33();
         Class<String> var11x = String.class;
         String var10x = var10001x;
         CommandContext<?> var9x = var0;
         String var2x = var9x.getArgument(var10x, var11x);
         var10001x = recoveredText$5();
         Class<MioEnum1688> var14x = MioEnum1688.class;
         String var13x = var10001x;
         CommandContext<?> var12x = var0;
         MioEnum1688 var3x = var12x.getArgument(var13x, var14x);
         var10001x = recoveredText$7();
         Class<Keybind> var17x = Keybind.class;
         String var16x = var10001x;
         CommandContext<?> var15x = var0;
         Keybind var4x = var15x.getArgument(var16x, var17x);
         short var10000x = -8085;
         Keybind var20x = var4x;
         String var19x = var1x;
         MioEnum1688 var18x = var3x;
         MioType1579 var5x = var18x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19x, var20x);
         short var41x = -17645;
         int var22x = 1801099145;
         MioType1579 var21x = var5x;
         List var10002x = var21x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var22x);
         String var24x = var2x;
         List var23x = var10002x;
         var23x.add(var24x);
         MioType1579 var26x = var5x;
         MioType0509 var25x = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         var25x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var26x);
         String var27x = recoveredText$34();
         MutableText var35x = Text.literal(var27x);
         MioType1579 var28x = var5x;
         Text var30x = var28x.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf();
         MutableText var29x = var35x;
         MutableText var36x = var29x.append(var30x);
         String var32x = recoveredText$35();
         MutableText var31x = var36x;
         MutableText var37x = var31x.append(var32x);
         MessageSignatureData var34x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var33x = var37x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var33x, var34x);
         return 1;
      };
      RequiredArgumentBuilder var22 = var10005;
      ArgumentBuilder var25 = var22.executes(var23);
      RequiredArgumentBuilder var24 = var81;
      RequiredArgumentBuilder var82 = (RequiredArgumentBuilder)var24.then(var25);
      Command var27 = var0 -> {
         String var10001x = recoveredText$4();
         Class<String> var7x = String.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         String var1x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$5();
         Class<MioEnum1688> var10x = MioEnum1688.class;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         MioEnum1688 var2x = var8x.getArgument(var9x, var10x);
         var10001x = recoveredText$7();
         Class<Keybind> var13x = Keybind.class;
         String var12x = var10001x;
         CommandContext<?> var11x = var0;
         Keybind var3x = var11x.getArgument(var12x, var13x);
         short var10000x = -8103;
         Keybind var16x = var3x;
         String var15x = var1x;
         MioEnum1688 var14x = var2x;
         MioType1579 var4x = var14x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15x, var16x);
         short var32x = 21991;
         MioType1579 var18x = var4x;
         MioType0509 var17x = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         var17x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18x);
         String var19x = recoveredText$34();
         MutableText var27x = Text.literal(var19x);
         MioType1579 var20x = var4x;
         Text var22x = var20x.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf();
         MutableText var21x = var27x;
         MutableText var28x = var21x.append(var22x);
         String var24x = recoveredText$35();
         MutableText var23x = var28x;
         MutableText var29x = var23x.append(var24x);
         MessageSignatureData var26x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var25x = var29x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var25x, var26x);
         return 1;
      };
      RequiredArgumentBuilder var26 = var82;
      ArgumentBuilder var29 = var26.executes(var27);
      RequiredArgumentBuilder var28 = var79;
      RequiredArgumentBuilder var80 = (RequiredArgumentBuilder)var28.then(var29);
      Command var31 = var1x -> {
         String var10002x = recoveredText$4();
         Class<String> var4x = String.class;
         String var3x = var10002x;
         CommandContext<?> var2x = var1x;
         this.m$$bcr8G5IqI7SUJIgv4JulXl59i1V3o8MXhWSZZidb6kYVmC39iQzC1KY6XDY3ebNtdshi7ZFPIA9UbwpzzBnhAaIfUkyLYbK93 = var2x.getArgument(var3x, var4x);
         var10002x = recoveredText$5();
         Class<MioEnum1688> var7x = MioEnum1688.class;
         String var6x = var10002x;
         CommandContext<?> var5x = var1x;
         this.m$$rcOtvLaqLI5WYn93NJu0XQJXCmhB1hYOSCWBEQG0OzatS4nypLiUEE05hGuACTmL6cg5Rc7PYwr9gP1l3r4yXOu5t5ADHfheR = var5x.getArgument(var6x, var7x);
         String var8x = recoveredText$46();
         MutableText var10000x = Text.literal(var8x);
         MessageSignatureData var10x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var9x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var9x, var10x);
         MioType0530 var13x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var12x = () -> this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf = true;
         MioType0530 var11x = var13x;
         var11x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12x);
         return 1;
      };
      RequiredArgumentBuilder var30 = var80;
      ArgumentBuilder var33 = var30.executes(var31);
      RequiredArgumentBuilder var32 = var74;
      ArgumentBuilder var35 = var32.then(var33);
      LiteralArgumentBuilder var34 = var10001;
      ArgumentBuilder var37 = var34.then(var35);
      LiteralArgumentBuilder var36 = var10000;
      var10000 = (LiteralArgumentBuilder)var36.then(var37);
      String var38 = recoveredText$8();
      var10001 = MioType0758.literal(var38);
      Command var40 = var0 -> {
         short var10000x = -8083;
         int var1x = 0;
         String var5x = recoveredText$45();
         MutableText var26x = Text.literal(var5x);
         MessageSignatureData var7x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var6x = var26x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var6x, var7x);
         MioType0509 var8x = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         List var9x = (List)var8x.getRegistry();
         Iterator var2x = var9x.iterator();

         while (true) {
            Iterator var10x = var2x;
            if (!var10x.hasNext()) {
               return 0;
            }

            Iterator var11x = var2x;
            MioType1579 var3x = (MioType1579)var11x.next();
            String var27x = recoveredText$36();
            Object[] var10001x = new Object[2];
            MioType1579 var12x = var3x;
            var10001x[0] = var12x.getName();
            int var14x = -29587343;
            MioType1579 var13x = var3x;
            Keybind var15x = var13x.getKeybind(var14x);
            var10001x[1] = var15x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
            Object[] var17x = var10001x;
            String var16x = var27x;
            String var4x = var16x.formatted(var17x);
            int var19x = -746138069;
            MioType1579 var18x = var3x;
            if (!var18x.isToggled(var19x)) {
               Formatting var20x = Formatting.GRAY;
               var4x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4x)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var20x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$37());
            }

            String var21x = var4x;
            MutableText var28x = Text.literal(var21x);
            int var29x = -var1x - 2;
            int var23x = -627233106;
            int var22x = var29x;
            MessageSignatureData var25x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var22x, var23x
            );
            MutableText var24x = var28x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24x, var25x);
            var1x++;
         }
      };
      LiteralArgumentBuilder var39 = var10001;
      ArgumentBuilder var42 = var39.executes(var40);
      LiteralArgumentBuilder var41 = var10000;
      var41.then(var42);
      var10002 = recoveredText$9();
      Consumer<RequiredArgumentBuilder> lambdaLocal45 = this::m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs;
      String var44 = var10002;
      MacroComponent var43 = this;
      LiteralArgumentBuilder var47 = var43.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var44, lambdaLocal45
      );
      LiteralArgumentBuilder var46 = var1;
      var46.then(var47);
      var10002 = recoveredText$10();
      Consumer<RequiredArgumentBuilder> lambdaLocal50 = this::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
      String var49 = var10002;
      MacroComponent var48 = this;
      LiteralArgumentBuilder var52 = var48.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var49, lambdaLocal50
      );
      LiteralArgumentBuilder var51 = var1;
      var51.then(var52);
      String var53 = recoveredText$11();
      var10001 = MioType0758.literal(var53);
      var10002 = recoveredText$0();
      MioType1573 var55 = new MioType1573();
      String var54 = var10002;
      RequiredArgumentBuilder var78 = MioType0758.argument(var54, var55);
      Command var57 = this::m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW;
      RequiredArgumentBuilder var56 = var78;
      ArgumentBuilder var59 = var56.executes(var57);
      LiteralArgumentBuilder var58 = var10001;
      ArgumentBuilder var61 = var58.then(var59);
      LiteralArgumentBuilder var60 = var1;
      var60.then(var61);
      String var62 = recoveredText$12();
      var10001 = MioType0758.literal(var62);
      Command var64 = this::m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA;
      LiteralArgumentBuilder var63 = var10001;
      ArgumentBuilder var66 = var63.executes(var64);
      LiteralArgumentBuilder var65 = var1;
      var65.then(var66);
   }

   private int m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1579> var7 = MioType1579.class;
      String var6 = var10001;
      CommandContext<?> var5 = var1;
      MioType1579 var2 = var5.getArgument(var6, var7);
      short var10000 = -8071;
      MioType1579 var8 = var2;
      String var3 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
      short var29 = 15802;
      Encoder var10002 = Base64.getEncoder();
      Charset var10 = StandardCharsets.UTF_8;
      String var9 = var3;
      byte[] var12 = var9.getBytes(var10);
      Encoder var11 = var10002;
      String var4 = var11.encodeToString(var12);
      String var14 = var4;
      Keyboard var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard;
      var13.setClipboard(var14);
      String var15 = recoveredText$13();
      MutableText var26 = Text.literal(var15);
      MioType1579 var16 = var2;
      String var17 = var16.getName();
      MutableText var30 = Text.literal(var17);
      Formatting var19 = Formatting.GRAY;
      MutableText var18 = var30;
      MutableText var21 = var18.formatted(var19);
      MutableText var20 = var26;
      MutableText var27 = var20.append((Text)var21);
      String var23 = recoveredText$14();
      MutableText var22 = var27;
      MutableText var28 = var22.append(var23);
      MessageSignatureData var25 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var24 = var28;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24, var25);
      return 1;
   }

   private static String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1579 var0) {
      JsonObject var1 = new JsonObject();
      String var10001 = recoveredText$4();
      MioType1579 var5 = var0;
      String var8 = var5.getName();
      String var7 = var10001;
      JsonObject var6 = var1;
      var6.addProperty(var7, var8);
      var10001 = recoveredText$5();
      int var10 = -2124723063;
      MioType1579 var9 = var0;
      MioEnum1688 var11 = var9.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10);
      String var14 = var11.getName();
      String var13 = var10001;
      JsonObject var12 = var1;
      var12.addProperty(var13, var14);
      var10001 = recoveredText$7();
      int var16 = -29587343;
      MioType1579 var15 = var0;
      Keybind var10002 = var15.getKeybind(var16);
      int var18 = -1423410056;
      Keybind var17 = var10002;
      int var19 = var17.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var18);
      Integer var22 = var19;
      String var21 = var10001;
      JsonObject var20 = var1;
      var20.addProperty(var21, var22);
      var10001 = recoveredText$15();
      int var24 = -29587343;
      MioType1579 var23 = var0;
      var10002 = var23.getKeybind(var24);
      int var26 = -235941614;
      Keybind var25 = var10002;
      boolean var27 = var25.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var26);
      Boolean var30 = var27;
      String var29 = var10001;
      JsonObject var28 = var1;
      var28.addProperty(var29, var30);
      JsonArray var2 = new JsonArray();
      int var32 = 1801099145;
      MioType1579 var31 = var0;
      List var33 = var31.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var32);
      Iterator var3 = var33.iterator();

      while (true) {
         Iterator var34 = var3;
         if (!var34.hasNext()) {
            var10001 = recoveredText$2();
            JsonArray var40 = var2;
            String var39 = var10001;
            JsonObject var38 = var1;
            var38.add(var39, var40);
            MioType1579 var41 = var0;
            return var41.toString();
         }

         Iterator var35 = var3;
         String var4 = (String)var35.next();
         String var37 = var4;
         JsonArray var36 = var2;
         var36.add(var37);
      }
   }

   private int m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(CommandContext var1) {
      Keyboard var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard;
      String var2 = var13.getClipboard();

      try {
         Decoder var10002 = Base64.getDecoder();
         String var14 = var2;
         byte[] var16 = var14.getBytes();
         Decoder var15 = var10002;
         String var3 = new String(var15.decode(var16));
         String var17 = var3;
         JsonObject var4 = (JsonObject)JsonParser.parseString(var17);
         String[] var19 = new String[]{recoveredText$4(), recoveredText$5(), recoveredText$7(), recoveredText$15(), recoveredText$2()};
         JsonObject var18 = var4;
         if (!MioType1380.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19)) {
            throw new RuntimeException();
         }

         String var21 = recoveredText$5();
         JsonObject var20 = var4;
         JsonElement var22 = var20.get(var21);
         String var5 = var22.getAsString();
         String var23 = var5;
         MioEnum1688 var6 = MioEnum1688.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var23);
         String var25 = recoveredText$4();
         JsonObject var24 = var4;
         JsonElement var26 = var24.get(var25);
         String var7 = var26.getAsString();
         String var28 = recoveredText$7();
         JsonObject var27 = var4;
         JsonElement var29 = var27.get(var28);
         int var8 = var29.getAsInt();
         String var31 = recoveredText$15();
         JsonObject var30 = var4;
         JsonElement var32 = var30.get(var31);
         boolean var9 = var32.getAsBoolean();
         boolean var34 = var9;
         int var33 = var8;
         Keybind var37 = Keybind.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33, var34);
         String var36 = var7;
         MioEnum1688 var35 = var6;
         MioType1579 var10 = var35.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var36, var37);
         String var39 = recoveredText$2();
         JsonObject var38 = var4;
         JsonElement var40 = var38.get(var39);
         JsonArray var41 = var40.getAsJsonArray();
         Iterator var11 = var41.iterator();

         while (true) {
            Iterator var42 = var11;
            if (!var42.hasNext()) {
               if (var6 == MioEnum1688.HOLD) {
                  while (true) {
                     int var50 = 1801099145;
                     MioType1579 var49 = var10;
                     List var51 = var49.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var50);
                     if (var51.size() <= 2) {
                        break;
                     }

                     int var53 = 1801099145;
                     MioType1579 var52 = var10;
                     List var54 = var52.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var53);
                     var54.removeLast();
                  }
               }

               MioType0509 var79 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
               Predicate<MioType1579> lambdaLocal56 = var1x -> {
                  MioType1579 var2x = var1x;
                  String var10000x = var2x.getName();
                  MioType1579 var3x = var10;
                  String var5x = var3x.getName();
                  String var4x = var10000x;
                  return var4x.equalsIgnoreCase(var5x);
               };
               MioType0509 var55 = var79;
               Optional var80 = var55.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal56);
               MioType0509 var57;
               Consumer<MioType1579> lambdaLocal59 = (var57 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3)::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
               Optional var58 = var80;
               var58.ifPresent(lambdaLocal59);
               short var81 = -8117;
               MioType1579 var61 = var10;
               MioType0509 var60 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
               var60.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var61);
               String var62 = recoveredText$16();
               MutableText var82 = Text.literal(var62);
               MioType1579 var63 = var10;
               String var64 = var63.getName();
               MutableText var85 = Text.literal(var64);
               Formatting var66 = Formatting.GRAY;
               MutableText var65 = var85;
               MutableText var68 = var65.formatted(var66);
               MutableText var67 = var82;
               MutableText var83 = var67.append((Text)var68);
               String var70 = recoveredText$17();
               MutableText var69 = var83;
               MutableText var84 = var69.append(var70);
               MessageSignatureData var72 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var71 = var84;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var71, var72);
               break;
            }

            Iterator var43 = var11;
            JsonElement var12 = (JsonElement)var43.next();
            int var45 = 1801099145;
            MioType1579 var44 = var10;
            List var78 = var44.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var45);
            JsonElement var46 = var12;
            String var48 = var46.getAsString();
            List var47 = var78;
            var47.add(var48);
         }
      } catch (Throwable var77) {
         String var73 = recoveredText$18();
         MutableText var10000 = Text.literal(var73);
         MioType0941.MioEnum0942 var76 = MioType0941.MioEnum0942.MID;
         MessageSignatureData var75 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var74 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var74, var75, var76);
      }

      return 1;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(RequiredArgumentBuilder var1) {
      String var2 = recoveredText$19();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      int var4 = -632777146;
      MacroComponent var3 = this;
      RequiredArgumentBuilder var10002 = var3.m$$q0uGMYhpLYZd5UQLPDBqGLyrCMBPn4mpPznNVf1oHGfR16ecZsS8o73UIHcnTBFBp2bkr2rdZh4XxZHk6GbWskYxp2he7utHQ(var4);
      Command var6 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var6x = MioType1579.class;
         String var5x = var10001x;
         CommandContext<?> var4x = var0;
         MioType1579 var1x = var4x.getArgument(var5x, var6x);
         var10001x = recoveredText$33();
         Class<String> var9x = String.class;
         String var8x = var10001x;
         CommandContext<?> var7x = var0;
         String var2x = var7x.getArgument(var8x, var9x);
         int var11x = -2124723063;
         MioType1579 var10x = var1x;
         if (var10x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var11x) == MioEnum1688.HOLD) {
            int var13x = 1801099145;
            MioType1579 var12x = var1x;
            List var14x = var12x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13x);
            if (var14x.size() >= 2) {
               Formatting var15x = Formatting.RED;
               String var3x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var15x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$44());
               String var16x = var3x;
               MutableText var23x = Text.literal(var16x);
               MessageSignatureData var18x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var17x = var23x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var17x, var18x);
               return 1;
            }
         }

         int var20x = 1801099145;
         MioType1579 var19x = var1x;
         List var10000x = var19x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var20x);
         String var22x = var2x;
         List var21x = var10000x;
         var21x.add(var22x);
         return 1;
      };
      RequiredArgumentBuilder var5 = var10002;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var10001;
      ArgumentBuilder var10 = var7.then(var8);
      RequiredArgumentBuilder var9 = var1;
      RequiredArgumentBuilder var10000 = (RequiredArgumentBuilder)var9.then(var10);
      String var11 = recoveredText$20();
      var10001 = MioType0758.literal(var11);
      String var48 = recoveredText$21();
      byte var12 = 1;
      IntegerArgumentType var14 = IntegerArgumentType.integer(var12);
      String var13 = var48;
      var10002 = MioType0758.argument(var13, var14);
      Command var16 = var1x -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var7x = MioType1579.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var1x;
         MioType1579 var2x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$21();
         Class<Integer> var10x = Integer.class;
         String var9x = var10001x;
         CommandContext<?> var8x = var1x;
         Integer var11x = var8x.getArgument(var9x, var10x);
         int var3x = var11x - 1;
         int var13x = 1801099145;
         MioType1579 var12x = var2x;
         List var14x = var12x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var13x);
         if (var3x < var14x.size() && var3x >= 0) {
            int var16x = 1801099145;
            MioType1579 var15x = var2x;
            List var17x = var15x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var16x);
            if (!var17x.isEmpty()) {
               int var28x = 1801099145;
               MioType1579 var27x = var2x;
               List var33x = var27x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var28x);
               int var30x = var3x;
               List var29x = var33x;
               var29x.remove(var30x);
               return 1;
            }
         }

         Formatting var18x = Formatting.RED;
         String var10000x = String.valueOf(var18x);
         Formatting var19x = Formatting.WHITE;
         String var4x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var19x))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$43());
         String var20x = var4x;
         MutableText var31x = Text.literal(var20x);
         MioType1579 var22x = var2x;
         MacroComponent var21x = this;
         Text var24x = var21x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var22x);
         MutableText var23x = var31x;
         MutableText var32x = var23x.append(var24x);
         MessageSignatureData var26x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var25x = var32x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var25x, var26x);
         return 1;
      };
      RequiredArgumentBuilder var15 = var10002;
      ArgumentBuilder var18 = var15.executes(var16);
      LiteralArgumentBuilder var17 = var10001;
      ArgumentBuilder var20 = var17.then(var18);
      RequiredArgumentBuilder var19 = var10000;
      var10000 = (RequiredArgumentBuilder)var19.then(var20);
      String var21 = recoveredText$22();
      var10001 = MioType0758.literal(var21);
      Command var23 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var4x = MioType1579.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         MioType1579 var1x = var2x.getArgument(var3x, var4x);
         int var6x = 1801099145;
         MioType1579 var5x = var1x;
         List var7x = var5x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6x);
         var7x.clear();
         return 1;
      };
      LiteralArgumentBuilder var22 = var10001;
      ArgumentBuilder var25 = var22.executes(var23);
      RequiredArgumentBuilder var24 = var10000;
      var10000 = (RequiredArgumentBuilder)var24.then(var25);
      String var26 = recoveredText$23();
      var10001 = MioType0758.literal(var26);
      String var50 = recoveredText$21();
      byte var27 = 1;
      IntegerArgumentType var29 = IntegerArgumentType.integer(var27);
      String var28 = var50;
      var10002 = MioType0758.argument(var28, var29);
      int var31 = -632777146;
      MacroComponent var30 = this;
      RequiredArgumentBuilder var10003 = var30.m$$q0uGMYhpLYZd5UQLPDBqGLyrCMBPn4mpPznNVf1oHGfR16ecZsS8o73UIHcnTBFBp2bkr2rdZh4XxZHk6GbWskYxp2he7utHQ(var31);
      Command var33 = var1x -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var8x = MioType1579.class;
         String var7x = var10001x;
         CommandContext<?> var6x = var1x;
         MioType1579 var2x = var6x.getArgument(var7x, var8x);
         var10001x = recoveredText$33();
         Class<String> var11x = String.class;
         String var10x = var10001x;
         CommandContext<?> var9x = var1x;
         String var3x = var9x.getArgument(var10x, var11x);
         var10001x = recoveredText$21();
         Class<Integer> var14x = Integer.class;
         String var13x = var10001x;
         CommandContext<?> var12x = var1x;
         Integer var15x = var12x.getArgument(var13x, var14x);
         int var4x = var15x - 1;
         int var17x = 1801099145;
         MioType1579 var16x = var2x;
         List var18x = var16x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var17x);
         if (var4x >= var18x.size()) {
            Formatting var19x = Formatting.RED;
            String var33x = String.valueOf(var19x);
            Formatting var20x = Formatting.WHITE;
            String var5x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var20x))
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var33x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$43());
            String var21x = var5x;
            MutableText var34x = Text.literal(var21x);
            MioType1579 var23x = var2x;
            MacroComponent var22x = this;
            Text var25x = var22x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var23x);
            MutableText var24x = var34x;
            MutableText var35x = var24x.append(var25x);
            MessageSignatureData var27x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var26x = var35x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26x, var27x);
            return 1;
         } else {
            int var29x = 1801099145;
            MioType1579 var28x = var2x;
            List var10000x = var28x.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var29x);
            String var32x = var3x;
            int var31x = var4x;
            List var30x = var10000x;
            var30x.set(var31x, var32x);
            return 1;
         }
      };
      RequiredArgumentBuilder var32 = var10003;
      ArgumentBuilder var35 = var32.executes(var33);
      RequiredArgumentBuilder var34 = var10002;
      ArgumentBuilder var37 = var34.then(var35);
      LiteralArgumentBuilder var36 = var10001;
      ArgumentBuilder var39 = var36.then(var37);
      RequiredArgumentBuilder var38 = var10000;
      var10000 = (RequiredArgumentBuilder)var38.then(var39);
      Command var41 = var1x -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var5x = MioType1579.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         MioType1579 var2x = var3x.getArgument(var4x, var5x);
         MioType1579 var7x = var2x;
         MacroComponent var6x = this;
         Text var10000x = var6x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7x);
         MessageSignatureData var9x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         Text var8x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8x, var9x);
         return 1;
      };
      RequiredArgumentBuilder var40 = var10000;
      var40.executes(var41);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(RequiredArgumentBuilder var1) {
      String var10001 = recoveredText$24();
      BoolArgumentType var3 = BoolArgumentType.bool();
      String var2 = var10001;
      RequiredArgumentBuilder var10 = MioType0758.argument(var2, var3);
      Command var5 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var5x = MioType1579.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         MioType1579 var1x = var3x.getArgument(var4x, var5x);
         String var7x = recoveredText$24();
         CommandContext<?> var6x = var0;
         boolean var9x = BoolArgumentType.getBool(var6x, var7x);
         MioType1579 var8x = var1x;
         var8x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9x);
         int var11 = -746138069;
         MioType1579 var10x = var1x;
         String var2x = var10x.isToggled(var11) ? recoveredText$40() : recoveredText$41();
         String var10000x = recoveredText$42();
         Object[] var19 = new Object[2];
         MioType1579 var12 = var1x;
         var19[0] = var12.getName();
         var19[1] = var2x;
         Object[] var14 = var19;
         String var13 = var10000x;
         String var15 = var13.formatted(var14);
         MutableText var18 = Text.literal(var15);
         MessageSignatureData var17 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var16 = var18;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17);
         return 1;
      };
      RequiredArgumentBuilder var4 = var10;
      ArgumentBuilder var7 = var4.executes(var5);
      RequiredArgumentBuilder var6 = var1;
      RequiredArgumentBuilder var10000 = (RequiredArgumentBuilder)var6.then(var7);
      Command var9 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var5x = MioType1579.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         MioType1579 var1x = var3x.getArgument(var4x, var5x);
         int var7x = -746138069;
         MioType1579 var6x = var1x;
         boolean var9x = !var6x.isToggled(var7x);
         MioType1579 var8x = var1x;
         var8x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var9x);
         int var11 = -746138069;
         MioType1579 var10x = var1x;
         String var2x = var10x.isToggled(var11) ? recoveredText$40() : recoveredText$41();
         String var10000x = recoveredText$42();
         Object[] var19 = new Object[2];
         MioType1579 var12 = var1x;
         var19[0] = var12.getName();
         var19[1] = var2x;
         Object[] var14 = var19;
         String var13 = var10000x;
         String var15 = var13.formatted(var14);
         MutableText var18 = Text.literal(var15);
         MessageSignatureData var17 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var16 = var18;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17);
         return 1;
      };
      RequiredArgumentBuilder var8 = var10000;
      var8.executes(var9);
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(RequiredArgumentBuilder var1) {
      String var10001 = recoveredText$7();
      MioType1190 var3 = new MioType1190();
      String var2 = var10001;
      RequiredArgumentBuilder var10 = MioType0758.argument(var2, var3);
      Command var5 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var6x = MioType1579.class;
         String var5x = var10001x;
         CommandContext<?> var4x = var0;
         MioType1579 var1x = var4x.getArgument(var5x, var6x);
         var10001x = recoveredText$7();
         Class<Keybind> var9x = Keybind.class;
         String var8x = var10001x;
         CommandContext<?> var7x = var0;
         Keybind var2x = var7x.getArgument(var8x, var9x);
         short var10000x = -8115;
         int var11 = -2124723063;
         MioType1579 var10x = var1x;
         MioEnum1688 var38 = var10x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var11);
         MioType1579 var12 = var1x;
         String var10002 = var12.getName();
         Keybind var15 = var2x;
         String var14 = var10002;
         MioEnum1688 var13 = var38;
         MioType1579 var3x = var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15);
         short var39 = -31394;
         int var17 = -746138069;
         MioType1579 var16 = var1x;
         boolean var19 = var16.isToggled(var17);
         MioType1579 var18 = var3x;
         var18.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19);
         int var21 = 1801099145;
         MioType1579 var20 = var1x;
         List var41 = var20.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var21);
         Consumer<String> lambdaLocal23 = var1xx -> {
            int var3xx = 1801099145;
            MioType1579 var2xx = var3x;
            List var10000xx = var2xx.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3xx);
            String var5xx = var1xx;
            List var4xx = var10000xx;
            var4xx.add(var5xx);
         };
         List var22 = var41;
         var22.forEach(lambdaLocal23);
         MioType1579 var25 = var1x;
         MioType0509 var24 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         var24.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var25);
         MioType1579 var27 = var3x;
         MioType0509 var26 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27);
         String var35 = recoveredText$39();
         Object[] var40 = new Object[2];
         MioType1579 var28 = var1x;
         var40[0] = var28.getName();
         Keybind var29 = var2x;
         var40[1] = var29.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
         Object[] var31 = var40;
         String var30 = var35;
         String var32 = var30.formatted(var31);
         MutableText var36 = Text.literal(var32);
         MessageSignatureData var34 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var33 = var36;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var33, var34);
         return 1;
      };
      RequiredArgumentBuilder var4 = var10;
      ArgumentBuilder var7 = var4.executes(var5);
      RequiredArgumentBuilder var6 = var1;
      RequiredArgumentBuilder var10000 = (RequiredArgumentBuilder)var6.then(var7);
      Command var9 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1579> var5x = MioType1579.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         MioType1579 var1x = var3x.getArgument(var4x, var5x);
         String var10000x = recoveredText$36();
         Object[] var20 = new Object[2];
         MioType1579 var6x = var1x;
         var20[0] = var6x.getName();
         int var8x = -29587343;
         MioType1579 var7x = var1x;
         Keybind var9x = var7x.getKeybind(var8x);
         var20[1] = var9x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
         Object[] var11 = var20;
         String var10x = var10000x;
         String var2x = var10x.formatted(var11);
         int var13 = -746138069;
         MioType1579 var12 = var1x;
         if (!var12.isToggled(var13)) {
            Formatting var14 = Formatting.GRAY;
            var2x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var14))
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$37());
         }

         var2x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$38());
         String var15 = var2x;
         MutableText var19 = Text.literal(var15);
         MessageSignatureData var17 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var16 = var19;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17);
         return 1;
      };
      RequiredArgumentBuilder var8 = var10000;
      var8.executes(var9);
   }

   private LiteralArgumentBuilder m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      String var1, Consumer var2
   ) {
      String var10000 = recoveredText$0();
      MioType1573 var5 = new MioType1573();
      String var4 = var10000;
      RequiredArgumentBuilder var3 = MioType0758.argument(var4, var5);
      RequiredArgumentBuilder var7 = var3;
      Consumer var6 = var2;
      var6.accept(var7);
      String var8 = var1;
      LiteralArgumentBuilder var11 = MioType0758.literal(var8);
      RequiredArgumentBuilder var10 = var3;
      LiteralArgumentBuilder var9 = var11;
      return (LiteralArgumentBuilder)var9.then(var10);
   }

   private Text m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1579 var1) {
      MioType1579 var4 = var1;
      String var5 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4.getName())
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$25());
      MutableText var2 = Text.literal(var5);
      int var3 = 1;

      while (true) {
         int var7 = 1801099145;
         MioType1579 var6 = var1;
         List var8 = var6.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7);
         if (var3 > var8.size()) {
            return var2;
         }

         int var9 = var3;
         String var11 = String.valueOf(var9);
         MutableText var10 = var2;
         var10.append(var11);
         String var13 = recoveredText$26();
         MutableText var12 = var2;
         var12.append(var13);
         int var15 = 1801099145;
         MioType1579 var14 = var1;
         List var10001 = var14.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var15);
         int var17 = var3 - 1;
         List var16 = var10001;
         String var19 = (String)var16.get(var17);
         MutableText var18 = var2;
         var18.append(var19);
         String var21 = " ";
         MutableText var20 = var2;
         var20.append(var21);
         int var24 = var3;
         MioType1579 var23 = var1;
         MacroComponent var22 = this;
         Text var26 = var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23, var24);
         MutableText var25 = var2;
         var25.append(var26);
         String var28 = " ";
         MutableText var27 = var2;
         var27.append(var28);
         int var31 = var3;
         MioType1579 var30 = var1;
         MacroComponent var29 = this;
         Text var33 = var29.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var30, var31);
         MutableText var32 = var2;
         var32.append(var33);
         int var35 = 1801099145;
         MioType1579 var34 = var1;
         List var36 = var34.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var35);
         if (var3 != var36.size()) {
            String var38 = "\n";
            MutableText var37 = var2;
            var37.append(var38);
         }

         var3++;
      }
   }

   private Text m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1579 var1, int var2) {
      String var10000 = recoveredText$27();
      Object[] var10001 = new Object[2];
      MioType1579 var5 = var1;
      var10001[0] = var5.getName();
      int var6 = var2;
      var10001[1] = var6;
      Object[] var8 = var10001;
      String var7 = var10000;
      String var3 = var7.formatted(var8);
      String var4 = recoveredText$28();
      String var9 = recoveredText$29();
      MutableText var18 = Text.literal(var9);
      Formatting var10 = Formatting.GRAY;
      Integer var11 = var10.getColorValue();
      int var13 = var11;
      MutableText var12 = var18;
      MutableText var19 = var12.withColor(var13);
      UnaryOperator<Style> lambdaLocal15 = var1x -> {
         SuggestCommand var3x = new SuggestCommand(var3);
         Style var2x = var1x;
         return var2x.withClickEvent((ClickEvent)var3x);
      };
      MutableText var14 = var19;
      MutableText var20 = var14.styled(lambdaLocal15);
      UnaryOperator<Style> lambdaLocal17 = var1x -> {
         String var2x = var4;
         ShowText var4x = new ShowText(Text.literal(var2x));
         Style var3x = var1x;
         return var3x.withHoverEvent((HoverEvent)var4x);
      };
      MutableText var16 = var20;
      return var16.styled(lambdaLocal17);
   }

   private Text m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1579 var1, int var2) {
      String var10000 = recoveredText$30();
      Object[] var10001 = new Object[2];
      MioType1579 var5 = var1;
      var10001[0] = var5.getName();
      int var6 = var2;
      var10001[1] = var6;
      Object[] var8 = var10001;
      String var7 = var10000;
      String var3 = var7.formatted(var8);
      String var4 = recoveredText$31();
      String var9 = recoveredText$32();
      MutableText var18 = Text.literal(var9);
      Formatting var10 = Formatting.GRAY;
      Integer var11 = var10.getColorValue();
      int var13 = var11;
      MutableText var12 = var18;
      MutableText var19 = var12.withColor(var13);
      UnaryOperator<Style> lambdaLocal15 = var1x -> {
         SuggestCommand var3x = new SuggestCommand(var3);
         Style var2x = var1x;
         return var2x.withClickEvent((ClickEvent)var3x);
      };
      MutableText var14 = var19;
      MutableText var20 = var14.styled(lambdaLocal15);
      UnaryOperator<Style> lambdaLocal17 = var1x -> {
         String var2x = var4;
         ShowText var4x = new ShowText(Text.literal(var2x));
         Style var3x = var1x;
         return var3x.withHoverEvent((HoverEvent)var4x);
      };
      MutableText var16 = var20;
      return var16.styled(lambdaLocal17);
   }

   private RequiredArgumentBuilder m$$q0uGMYhpLYZd5UQLPDBqGLyrCMBPn4mpPznNVf1oHGfR16ecZsS8o73UIHcnTBFBp2bkr2rdZh4XxZHk6GbWskYxp2he7utHQ(int var1) {
      String var10000 = recoveredText$33();
      StringArgumentType var3 = StringArgumentType.greedyString();
      String var2 = var10000;
      RequiredArgumentBuilder var6 = MioType0758.argument(var2, var3);
      SuggestionProvider var5 = this::m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ;
      RequiredArgumentBuilder var4 = var6;
      return var4.suggests(var5);
   }

   private CompletableFuture m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      CommandContext var1, SuggestionsBuilder var2
   ) {
      try {
         SuggestionsBuilder var10 = var2;
         int var3 = var10.getStart();
         int var4 = 0;
         StringBuilder var5 = new StringBuilder();
         SuggestionsBuilder var11 = var2;
         String var12 = var11.getRemaining();

         for (char var9 : var12.toCharArray()) {
            var4++;
            int var13 = -1391744199;
            if (var9 != MioType1681.m$$WYGLFpz2GtMFYezyEuBKXHWT3wUBgoPUvvsSaAMpWRPjElIg16wGsqs7d74VR6Em1n4sGVO8TqawMPXJzTP0KsnunZS1LgWiK(var13)
               && (var4 != 1 || var9 != ' ')) {
               char var17 = var9;
               StringBuilder var16 = var5;
               var16.append(var17);
            } else {
               var3 += var4;
               var4 = 0;
               byte var15 = 0;
               StringBuilder var14 = var5;
               var14.setLength(var15);
            }
         }

         int var29 = var4;
         int var30 = var3;
         CommandDispatcher var10000 = MioType1681.m$$wo75fin3uG4mbkkCYGX40yMRqka0zNgpJUd4RNvqJH1YO45rnHtzek86tmGcxJYxxq8jvFGzFeyg4jo6XTXISkZEPVaNzxjpA;
         CommandDispatcher var10001 = MioType1681.m$$wo75fin3uG4mbkkCYGX40yMRqka0zNgpJUd4RNvqJH1YO45rnHtzek86tmGcxJYxxq8jvFGzFeyg4jo6XTXISkZEPVaNzxjpA;
         StringBuilder var18 = var5;
         String var10002 = var18.toString();
         Object var21 = null;
         String var20 = var10002;
         CommandDispatcher var19 = var10001;
         ParseResults var32 = var19.parse(var20, var21);
         int var24 = var29;
         ParseResults var23 = var32;
         CommandDispatcher var22 = var10000;
         CompletableFuture var31 = var22.getCompletionSuggestions(var23, var24);
         Function<Suggestions, Suggestions> lambdaLocal26 = var1x -> {
            Suggestions var4x = var1x;
            StringRange var2x = var4x.getRange();
            StringRange var5x = var2x;
            int var10002x = var5x.getStart() + var30;
            StringRange var6 = var2x;
            var2x = new StringRange(var10002x, var6.getEnd() + var30);
            Suggestions var7 = var1x;
            List var8 = var7.getList();
            Stream var10000x = var8.stream();
            Function<Suggestion, Suggestion> lambdaLocal10 = var1xx -> {
               Suggestion var3xx = var1xx;
               StringRange var4xx = var3xx.getRange();
               int var10002xx = var4xx.getStart() + var30;
               Suggestion var5xx = var1xx;
               StringRange var6x = var5xx.getRange();
               StringRange var2xx = new StringRange(var10002xx, var6x.getEnd() + var30);
               Suggestion var7x = var1xx;
               String var10003 = var7x.getText();
               Suggestion var8x = var1xx;
               return new Suggestion(var2xx, var10003, var8x.getTooltip());
            };
            Stream var9x = var10000x;
            Stream var11x = var9x.map(lambdaLocal10);
            List var3x = var11x.toList();
            return new Suggestions(var2x, var3x);
         };
         CompletableFuture var25 = var31;
         return var25.thenApply(lambdaLocal26);
      } catch (Exception var28) {
         SuggestionsBuilder var27 = var2;
         return var27.buildFuture();
      }
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1009 var1) {
      if (this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf
         && this.m$$rcOtvLaqLI5WYn93NJu0XQJXCmhB1hYOSCWBEQG0OzatS4nypLiUEE05hGuACTmL6cg5Rc7PYwr9gP1l3r4yXOu5t5ADHfheR != null
         && this.m$$bcr8G5IqI7SUJIgv4JulXl59i1V3o8MXhWSZZidb6kYVmC39iQzC1KY6XDY3ebNtdshi7ZFPIA9UbwpzzBnhAaIfUkyLYbK93 != null) {
         MioEnum1688 var10000 = this.m$$rcOtvLaqLI5WYn93NJu0XQJXCmhB1hYOSCWBEQG0OzatS4nypLiUEE05hGuACTmL6cg5Rc7PYwr9gP1l3r4yXOu5t5ADHfheR;
         String var10001 = this.m$$bcr8G5IqI7SUJIgv4JulXl59i1V3o8MXhWSZZidb6kYVmC39iQzC1KY6XDY3ebNtdshi7ZFPIA9UbwpzzBnhAaIfUkyLYbK93;
         MioType1009 var3 = var1;
         int var10004 = var3.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR();
         MioType1009 var4 = var1;
         Keybind var7 = new Keybind(
            var10004, Keybind.MioEnum1293.TOGGLE, var4.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G()
         );
         String var6 = var10001;
         MioEnum1688 var5 = var10000;
         MioType1579 var2 = var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
         short var18 = -8085;
         MioType1579 var9 = var2;
         MioType0509 var8 = MioClient.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9);
         String var10 = recoveredText$34();
         MutableText var19 = Text.literal(var10);
         MioType1579 var11 = var2;
         Text var13 = var11.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf();
         MutableText var12 = var19;
         MutableText var20 = var12.append(var13);
         String var15 = recoveredText$35();
         MutableText var14 = var20;
         MutableText var21 = var14.append(var15);
         MessageSignatureData var17 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var16 = var21;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16, var17);
         this.m$$uviITVzeiYoHi6gAHPYeVGwqzfyy5OF3xTt9gZLJSVhRoBXgFwJLVaYL2hGZA3jSgIgnQnCWILe2FTWetu292d03fhsxa7kwf = false;
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "macro";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "commands";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "new";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "type";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Macro";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "key";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "bind";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "toggle";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "export";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "import";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Successfully copied ";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return " macro to your clipboard";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "mouse";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Successfully loaded ";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return " config from your clipboard";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "Failed to load macro from your clipboard";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "index";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$23() {
      return "edit";
   }

   // $VF: synthetic method
   private static String recoveredText$24() {
      return "state";
   }

   // $VF: synthetic method
   private static String recoveredText$25() {
      return "\u0001' command list: \n";
   }

   // $VF: synthetic method
   private static String recoveredText$26() {
      return ". ";
   }

   // $VF: synthetic method
   private static String recoveredText$27() {
      return ";macro commands %s edit %d ";
   }

   // $VF: synthetic method
   private static String recoveredText$28() {
      return "click to edit";
   }

   // $VF: synthetic method
   private static String recoveredText$29() {
      return "[Edit]";
   }

   // $VF: synthetic method
   private static String recoveredText$30() {
      return ";macro commands %s remove %d ";
   }

   // $VF: synthetic method
   private static String recoveredText$31() {
      return "click to remove";
   }

   // $VF: synthetic method
   private static String recoveredText$32() {
      return "[Remove]";
   }

   // $VF: synthetic method
   private static String recoveredText$33() {
      return "command";
   }

   // $VF: synthetic method
   private static String recoveredText$34() {
      return "Macro ";
   }

   // $VF: synthetic method
   private static String recoveredText$35() {
      return " has been created";
   }

   // $VF: synthetic method
   private static String recoveredText$36() {
      return "%s (%s)";
   }

   // $VF: synthetic method
   private static String recoveredText$37() {
      return "\u0001\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$38() {
      return "Macro: \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$39() {
      return "Macro %s key has been changed to %s";
   }

   // $VF: synthetic method
   private static String recoveredText$40() {
      return "enabled";
   }

   // $VF: synthetic method
   private static String recoveredText$41() {
      return "disabled";
   }

   // $VF: synthetic method
   private static String recoveredText$42() {
      return "Macro %s has been %s";
   }

   // $VF: synthetic method
   private static String recoveredText$43() {
      return "\u0001Invalid index\u0001\n";
   }

   // $VF: synthetic method
   private static String recoveredText$44() {
      return "\u0001You've reached the command limit of Hold Macro";
   }

   // $VF: synthetic method
   private static String recoveredText$45() {
      return "Macro list:";
   }

   // $VF: synthetic method
   private static String recoveredText$46() {
      return "Press a key";
   }

   // $VF: synthetic method
   private static String recoveredText$47() {
      return " has been deleted";
   }
}
