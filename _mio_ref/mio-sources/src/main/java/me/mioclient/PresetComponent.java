package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.util.Formatting;

public final class PresetComponent extends MioType0758 {
   public PresetComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1(), recoveredText$2()};
      PresetComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$3();
      MioType0768 var3 = new MioType0768();
      String var2 = var10001;
      RequiredArgumentBuilder var95 = MioType0758.argument(var2, var3);
      String var4 = recoveredText$4();
      LiteralArgumentBuilder var10002 = MioType0758.literal(var4);
      String var10003 = recoveredText$0();
      int var5 = -931208301;
      MioType0278 var7 = MioType0278.fancyString(var5);
      String var6 = var10003;
      RequiredArgumentBuilder var111 = MioType0758.argument(var6, var7);
      SuggestionProvider var9 = this::m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr;
      RequiredArgumentBuilder var8 = var111;
      RequiredArgumentBuilder var112 = var8.suggests(var9);
      Command var11 = var0 -> {
         String var10001x = recoveredText$0();
         Class<String> var7x = String.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         String var1x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$3();
         int var10x = -922731794;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         MioType0597 var2x = MioType0768.getManager(var8x, var9x, var10x);
         String var12x = var1x;
         MioType0597 var11x = var2x;
         MioContract0763 var3x = MioContract0763.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var11x, var12x
         );

         try {
      me.mioclient.portable.SourceExceptions.<java.io.IOException>declared();

            int var15x = 1769666614;
            String var14x = var1x;
            MioType0597 var13x = var2x;
            var13x.m$$1TKlmMIEI4yOIKGB0OSwpo9TbQS8LmXToVpsRrS3zO1xzSuIVntGw1q27XQ1S4DEfzCeKS0XVVcd33gNT2evnldK9e3N0U2SW(var14x, var15x);
            int var17x = 1373334633;
            MioType0151 var16x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
            MioType1276 var10000x = var16x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var17x);
            int var20x = 2686466;
            MioContract0763 var19x = var3x;
            MioType1276 var18x = var10000x;
            var18x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var19x, var20x);
         } catch (IOException var25x) {
            var25x.printStackTrace();
         }

         String var22x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$39());
         MutableText var26x = Text.literal(var22x);
         MessageSignatureData var24x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var23x = var26x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var23x, var24x);
         return 1;
      };
      RequiredArgumentBuilder var10 = var112;
      ArgumentBuilder var13 = var10.executes(var11);
      LiteralArgumentBuilder var12 = var10002;
      ArgumentBuilder var15 = var12.then(var13);
      RequiredArgumentBuilder var14 = var95;
      RequiredArgumentBuilder var96 = (RequiredArgumentBuilder)var14.then(var15);
      String var16 = recoveredText$5();
      var10002 = MioType0758.literal(var16);
      var10003 = recoveredText$0();
      MioType0118 var18 = new MioType0118();
      String var17 = var10003;
      RequiredArgumentBuilder var114 = MioType0758.argument(var17, var18);
      Command var20 = var0 -> {
         String var10001x = recoveredText$3();
         String var10002x = recoveredText$0();
         int var7x = 259865923;
         String var6x = var10002x;
         String var5x = var10001x;
         CommandContext<?> var4x = var0;
         MioType0962 var1x = MioType0118.getPreset(var4x, var5x, var6x, var7x);
         var10001x = recoveredText$3();
         int var10x = -922731794;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         MioType0597 var2x = MioType0768.getManager(var8x, var9x, var10x);
         int var12x = 1995417875;
         MioType0962 var11x = var1x;
         String var14x = var11x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var12x);
         MioType0597 var13x = var2x;
         MioContract0763 var3x = MioContract0763.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var13x, var14x
         );
         int var16x = 1995417875;
         MioType0962 var15x = var1x;
         var10001x = var15x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var16x);
         int var19x = -664279441;
         String var18x = var10001x;
         MioType0597 var17x = var2x;
         if (var17x.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi(var18x, var19x)) {
            int var21x = 1373334633;
            MioType0151 var20x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
            MioType1276 var10000x = var20x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var21x);
            int var24x = 2686466;
            MioContract0763 var23x = var3x;
            MioType1276 var22x = var10000x;
            var22x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var23x, var24x);
         }

         int var26x = 1995417875;
         MioType0962 var25x = var1x;
         String var27x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var25x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var26x)
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$38());
         MutableText var30x = Text.literal(var27x);
         MessageSignatureData var29x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var28x = var30x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var28x, var29x);
         return 1;
      };
      RequiredArgumentBuilder var19 = var114;
      ArgumentBuilder var22 = var19.executes(var20);
      LiteralArgumentBuilder var21 = var10002;
      ArgumentBuilder var24 = var21.then(var22);
      RequiredArgumentBuilder var23 = var96;
      RequiredArgumentBuilder var97 = (RequiredArgumentBuilder)var23.then(var24);
      String var25 = recoveredText$6();
      var10002 = MioType0758.literal(var25);
      var10003 = recoveredText$0();
      MioType0118 var27 = new MioType0118();
      String var26 = var10003;
      RequiredArgumentBuilder var116 = MioType0758.argument(var26, var27);
      String var10004 = recoveredText$7();
      StringArgumentType var29 = StringArgumentType.string();
      String var28 = var10004;
      RequiredArgumentBuilder var122 = MioType0758.argument(var28, var29);
      Command var31 = var0 -> {
         String var10001x = recoveredText$3();
         String var10002x = recoveredText$0();
         int var7x = 259865923;
         String var6x = var10002x;
         String var5x = var10001x;
         CommandContext<?> var4x = var0;
         MioType0962 var1x = MioType0118.getPreset(var4x, var5x, var6x, var7x);
         var10001x = recoveredText$3();
         int var10x = -922731794;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         MioType0597 var2x = MioType0768.getManager(var8x, var9x, var10x);
         int var12x = 1995417875;
         MioType0962 var11x = var1x;
         var10001x = var11x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var12x);
         String var10003x = recoveredText$7();
         Class<String> var15x = String.class;
         String var14x = var10003x;
         CommandContext<?> var13x = var0;
         String var18x = var13x.getArgument(var14x, var15x);
         String var17x = var10001x;
         MioType0597 var16x = var2x;
         MioContract0763 var3x = MioContract0763.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var16x, var17x, var18x
         );
         int var20x = 1995417875;
         MioType0962 var19x = var1x;
         var10001x = var19x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var20x);
         var10003x = recoveredText$7();
         Class<String> var23x = String.class;
         String var22x = var10003x;
         CommandContext<?> var21x = var0;
         var10002x = var21x.getArgument(var22x, var23x);
         int var27x = -844435998;
         String var26x = var10002x;
         String var25x = var10001x;
         MioType0597 var24x = var2x;
         if (var24x.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var25x, var26x, var27x)) {
            int var29x = 1373334633;
            MioType0151 var28x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
            MioType1276 var10000x = var28x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var29x);
            int var32x = 2686466;
            MioContract0763 var31x = var3x;
            MioType1276 var30x = var10000x;
            var30x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var31x, var32x);
         }

         int var34x = 1995417875;
         MioType0962 var33x = var1x;
         String var41x = var33x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var34x);
         var10002x = recoveredText$7();
         Class<String> var37x = String.class;
         String var36x = var10002x;
         CommandContext<?> var35x = var0;
         String var38x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35x.getArgument(var36x, var37x))
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$37());
         MutableText var42x = Text.literal(var38x);
         MessageSignatureData var40x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var39x = var42x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var39x, var40x);
         return 1;
      };
      RequiredArgumentBuilder var30 = var122;
      ArgumentBuilder var33 = var30.executes(var31);
      RequiredArgumentBuilder var32 = var116;
      ArgumentBuilder var35 = var32.then(var33);
      LiteralArgumentBuilder var34 = var10002;
      ArgumentBuilder var37 = var34.then(var35);
      RequiredArgumentBuilder var36 = var97;
      RequiredArgumentBuilder var98 = (RequiredArgumentBuilder)var36.then(var37);
      String var38 = recoveredText$8();
      var10002 = MioType0758.literal(var38);
      var10003 = recoveredText$0();
      MioType0118 var40 = new MioType0118();
      String var39 = var10003;
      RequiredArgumentBuilder var118 = MioType0758.argument(var39, var40);
      Command var42 = var1x -> {
         String var10001x = recoveredText$3();
         Class<MioEnum0077> var8x = MioEnum0077.class;
         String var7x = var10001x;
         CommandContext<?> var6x = var1x;
         MioEnum0077 var2x = var6x.getArgument(var7x, var8x);
         var10001x = recoveredText$3();
         String var10002x = recoveredText$0();
         int var12x = 259865923;
         String var11x = var10002x;
         String var10x = var10001x;
         CommandContext<?> var9x = var1x;
         MioType0962 var3x = MioType0118.getPreset(var9x, var10x, var11x, var12x);
         var10001x = recoveredText$3();
         int var15x = -922731794;
         String var14x = var10001x;
         CommandContext<?> var13x = var1x;
         MioType0597 var4x = MioType0768.getManager(var13x, var14x, var15x);
         int var17x = 1995417875;
         MioType0962 var16x = var3x;
         String var18x = var16x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var17x);
         MioContract0763 var5x = MioContract0763.m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(var18x);
         int var20x = -2128448820;
         MioType0597 var19x = var4x;
         var19x.m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi(var20x);
         int var22x = 1995417875;
         MioType0962 var21x = var3x;
         var10001x = var21x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var22x);
         int var25x = -1976417392;
         String var24x = var10001x;
         MioType0597 var23x = var4x;
         if (var23x.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg(var24x, var25x)) {
            int var27x = 1373334633;
            MioType0151 var26x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
            MioType1276 var10000x = var26x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var27x);
            int var30x = 2686466;
            MioContract0763 var29x = var5x;
            MioType1276 var28x = var10000x;
            var28x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var29x, var30x);
         }

         int var32x = 1995417875;
         MioType0962 var31x = var3x;
         String var33x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var31x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var32x)
            )
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$36());
         MutableText var38x = Text.literal(var33x);
         MessageSignatureData var35x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var34x = var38x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var34x, var35x);
         if (var2x == MioEnum0077.ALL) {
            Runnable var37x = PresetComponent::m$$SYQpIgXiifEgPMRGw4c09y8EwDL32PPqsacLg3dGmNEbj9Il4LAQYo21Wzc0peaSWi0wJ2EdZoVyN2V6aoVmu1SZPhkBjQCmI;
            PresetComponent var36x = this;
            var36x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37x);
         }

         return 1;
      };
      RequiredArgumentBuilder var41 = var118;
      ArgumentBuilder var44 = var41.executes(var42);
      LiteralArgumentBuilder var43 = var10002;
      ArgumentBuilder var46 = var43.then(var44);
      RequiredArgumentBuilder var45 = var98;
      RequiredArgumentBuilder var99 = (RequiredArgumentBuilder)var45.then(var46);
      String var47 = recoveredText$9();
      var10002 = MioType0758.literal(var47);
      var10003 = recoveredText$0();
      MioType0118 var49 = new MioType0118();
      String var48 = var10003;
      RequiredArgumentBuilder var120 = MioType0758.argument(var48, var49);
      var10004 = recoveredText$10();
      MioType1228 var51 = new MioType1228(MioEnum1311.class, recoveredText$11());
      String var50 = var10004;
      RequiredArgumentBuilder var124 = MioType0758.argument(var50, var51);
      Command var53 = var1x -> {
         String var10001x = recoveredText$3();
         String var10002x = recoveredText$0();
         int var9x = 259865923;
         String var8x = var10002x;
         String var7x = var10001x;
         CommandContext<?> var6x = var1x;
         MioType0962 var2x = MioType0118.getPreset(var6x, var7x, var8x, var9x);
         var10001x = recoveredText$3();
         int var12x = -922731794;
         String var11x = var10001x;
         CommandContext<?> var10x = var1x;
         MioType0597 var3x = MioType0768.getManager(var10x, var11x, var12x);
         var10001x = recoveredText$10();
         Class<MioEnum1311> var15x = MioEnum1311.class;
         String var14x = var10001x;
         CommandContext<?> var13x = var1x;
         MioEnum1311 var4x = var13x.getArgument(var14x, var15x);
         int var17x = -2128448820;
         MioType0597 var16x = var3x;
         var16x.m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi(var17x);
         int var19x = 1995417875;
         MioType0962 var18x = var2x;
         String var20x = var18x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var19x);
         MioContract0763 var5x = MioContract0763.m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(var20x);
         Predicate<Module> lambdaLocal23 = var1xx -> {
            int var3xx = -595181626;
            Module var2xx = var1xx;
            return var2xx.getCategory(var3xx) == var4x;
         };
         MioType0962 var22x = var2x;
         PresetComponent var21x = this;
         var21x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22x, lambdaLocal23);
         int var25x = 1373334633;
         MioType0151 var24x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
         MioType1276 var10000x = var24x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var25x);
         int var28x = 2686466;
         MioContract0763 var27x = var5x;
         MioType1276 var26x = var10000x;
         var26x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var27x, var28x);
         int var30x = 1995417875;
         MioType0962 var29x = var2x;
         String var35x = var29x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var30x);
         MioEnum1311 var31x = var4x;
         String var32x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31x.getName())
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$35());
         MutableText var36x = Text.literal(var32x);
         MessageSignatureData var34x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var33x = var36x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var33x, var34x);
         return 1;
      };
      RequiredArgumentBuilder var52 = var124;
      ArgumentBuilder var55 = var52.executes(var53);
      RequiredArgumentBuilder var54 = var120;
      RequiredArgumentBuilder var121 = (RequiredArgumentBuilder)var54.then(var55);
      var10004 = recoveredText$12();
      MioType1756 var57 = new MioType1756(new MioType1490(), Module.class);
      String var56 = var10004;
      RequiredArgumentBuilder var126 = MioType0758.argument(var56, var57);
      Command var59 = var1x -> {
         String var10001x = recoveredText$3();
         String var10002x = recoveredText$0();
         int var10x = 259865923;
         String var9x = var10002x;
         String var8x = var10001x;
         CommandContext<?> var7x = var1x;
         MioType0962 var2x = MioType0118.getPreset(var7x, var8x, var9x, var10x);
         var10001x = recoveredText$3();
         int var13x = -922731794;
         String var12x = var10001x;
         CommandContext<?> var11x = var1x;
         MioType0597 var3x = MioType0768.getManager(var11x, var12x, var13x);
         var10001x = recoveredText$12();
         Class<Module[]> var16x = Module[].class;
         String var15x = var10001x;
         CommandContext<?> var14x = var1x;
         Module[] var17x = var14x.getArgument(var15x, var16x);
         Stream var10000x = Arrays.stream(var17x);
         Function<Module, Class> lambdaLocal19 = Object::getClass;
         Stream var18x = var10000x;
         var10000x = var18x.map(lambdaLocal19);
         Collector var21x = Collectors.toSet();
         Stream var20x = var10000x;
         Set var4x = ((java.util.Set) (java.lang.Object) (var20x.collect(var21x)));
         int var23x = -2128448820;
         MioType0597 var22x = var3x;
         var22x.m$$cMILtcsn6pgmVorvas9fFTFPG1Ar9aMbF2AxVZRWJKLjF8BKceofHGcj9vgGY2WR2TkphYLy4wZPVIPkdIa9b6iwPKBOBdWQi(var23x);
         Predicate<Module> lambdaLocal5 = var1xx -> {
            Class var3xx = var1xx.getClass();
            Set var2xx = var4x;
            return var2xx.contains(var3xx);
         };
         int var25x = 1995417875;
         MioType0962 var24x = var2x;
         String var26x = var24x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var25x);
         MioContract0763 var6x = MioContract0763.m$$yx5gbWwuo07MenGjvRbVFVeyyJWSFj2AfIJHZbr6MJMwECx5ptttnwDfzsiRb8rqlhBdVpri2PcHIIJQrbexxt7GCjOTmf8UP(var26x);
         Predicate<Module> lambdaLocal29 = lambdaLocal5;
         MioType0962 var28x = var2x;
         PresetComponent var27x = this;
         var27x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28x, lambdaLocal29);
         int var31x = 1373334633;
         MioType0151 var30x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
         MioType1276 var44x = var30x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var31x);
         int var34x = 2686466;
         MioContract0763 var33x = var6x;
         MioType1276 var32x = var44x;
         var32x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var33x, var34x);
         int var36x = 1995417875;
         MioType0962 var35x = var2x;
         String var45x = var35x.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var36x);
         int var39x = -127550123;
         Predicate<Module> lambdaLocal38 = lambdaLocal5;
         PresetComponent var37x = this;
         String var40x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var37x.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(lambdaLocal38, var39x)
            )
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$35());
         MutableText var46x = Text.literal(var40x);
         MessageSignatureData var42x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var41x = var46x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var41x, var42x);
         return 1;
      };
      RequiredArgumentBuilder var58 = var126;
      ArgumentBuilder var61 = var58.executes(var59);
      RequiredArgumentBuilder var60 = var121;
      ArgumentBuilder var63 = var60.then(var61);
      LiteralArgumentBuilder var62 = var10002;
      ArgumentBuilder var65 = var62.then(var63);
      RequiredArgumentBuilder var64 = var99;
      RequiredArgumentBuilder var100 = (RequiredArgumentBuilder)var64.then(var65);
      String var66 = recoveredText$13();
      var10002 = MioType0758.literal(var66);
      Command var68 = var0 -> {
         String var10001x = recoveredText$3();
         int var4x = -922731794;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         MioType0597 var1x = MioType0768.getManager(var2x, var3x, var4x);
         String var5x = recoveredText$34();
         MutableText var10000x = Text.literal(var5x);
         MioType0597 var6x = var1x;
         Collection var17x = var6x.getRegistry();
         Function<MioType0962, Text> lambdaLocal8 = var0x -> {
            int var2xx = 1995417875;
            MioType0962 var1xx = var0x;
            String var3xx = var1xx.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var2xx);
            return Text.literal(var3xx);
         };
         Collection var7x = var17x;
         Text var10x = Texts.join(var7x, lambdaLocal8);
         MutableText var9x = var10000x;
         var10000x = var9x.append(var10x);
         String var12x = ".";
         MutableText var11x = var10000x;
         var10000x = var11x.append(var12x);
         MessageSignatureData var14x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var13x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var13x, var14x);
         return 1;
      };
      LiteralArgumentBuilder var67 = var10002;
      ArgumentBuilder var70 = var67.executes(var68);
      RequiredArgumentBuilder var69 = var100;
      ArgumentBuilder var72 = var69.then(var70);
      LiteralArgumentBuilder var71 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var71.then(var72);
      String var73 = recoveredText$14();
      LiteralArgumentBuilder var101 = MioType0758.literal(var73);
      String var109 = recoveredText$15();
      MioType1490 var75 = new MioType1490();
      String var74 = var109;
      RequiredArgumentBuilder var110 = MioType0758.argument(var74, var75);
      Command var77 = var0 -> {
         String var10001x = recoveredText$15();
         Class<Module> var5x = Module.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         Module var1x = var3x.getArgument(var4x, var5x);
         short var10000x = 3989;
         int var7x = 1801347793;
         MioType0151 var6x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
         MioType0028 var2x = var6x.m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf(var7x);
         short var27x = -8951;
         Keyboard var10002x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard;
         int var10x = 1116580749;
         Module var9x = var1x;
         MioType0028 var8x = var2x;
         String var12x = var8x.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var9x, var10x);
         Keyboard var11x = var10002x;
         var11x.setClipboard(var12x);
         String var13x = recoveredText$32();
         MutableText var24x = Text.literal(var13x);
         Module var14x = var1x;
         String var15x = var14x.getName();
         MutableText var28x = Text.literal(var15x);
         Formatting var17x = Formatting.GRAY;
         MutableText var16x = var28x;
         MutableText var19x = var16x.formatted(var17x);
         MutableText var18x = var24x;
         MutableText var25x = var18x.append((Text)var19x);
         String var21x = recoveredText$33();
         MutableText var20x = var25x;
         MutableText var26x = var20x.append(var21x);
         MessageSignatureData var23x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var22x = var26x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var22x, var23x);
         return 1;
      };
      RequiredArgumentBuilder var76 = var110;
      ArgumentBuilder var79 = var76.executes(var77);
      LiteralArgumentBuilder var78 = var101;
      ArgumentBuilder var81 = var78.then(var79);
      LiteralArgumentBuilder var80 = var10000;
      var10000 = (LiteralArgumentBuilder)var80.then(var81);
      String var82 = recoveredText$16();
      LiteralArgumentBuilder var102 = MioType0758.literal(var82);
      Command var84 = var0 -> {
         try {
            Keyboard var5x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard;
            String var1x = var5x.getClipboard();
            short var42x = 3969;
            int var7x = 1801347793;
            MioType0151 var6x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
            MioType0028 var41x = var6x.m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf(var7x);
            short var10001x = -5040;
            int var10x = 1367573633;
            String var9x = var1x;
            MioType0028 var8x = var41x;
            MioType0028.MioType0029 var3x = var8x.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(
               var9x, var10x
            );
            MioType0028.MioType0029 var11x = var3x;
            Module var4x = var11x.a();
            MioType0028.MioType0029 var12x = var3x;
            JsonObject var14x = var12x.b();
            Module var13x = var4x;
            var13x.fromJson(var14x);
            String var15x = recoveredText$26();
            MutableText var43x = Text.literal(var15x);
            Module var16x = var4x;
            String var17x = var16x.getName();
            MutableText var46x = Text.literal(var17x);
            Formatting var19x = Formatting.GRAY;
            MutableText var18x = var46x;
            MutableText var21x = var18x.formatted(var19x);
            MutableText var20x = var43x;
            MutableText var44x = var20x.append((Text)var21x);
            String var23x = recoveredText$27();
            MutableText var22x = var44x;
            MutableText var45x = var22x.append(var23x);
            MessageSignatureData var25x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var24x = var45x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24x, var25x);
         } catch (Exception var39x) {
            String var26x = recoveredText$28();
            MutableText var2x = Text.literal(var26x);
            StackTraceElement var28x = var39x.getStackTrace()[0];
            String var10000x = var28x.toString();
            String var30x = recoveredText$29();
            String var29x = var10000x;
            if (!var29x.contains(var30x) && !(var39x instanceof IllegalArgumentException)) {
               String var34x = recoveredText$31();
               MutableText var33x = var2x;
               var2x = var33x.append(var34x);
            } else {
               String var32x = recoveredText$30();
               MutableText var31x = var2x;
               var2x = var31x.append(var32x);
            }

            MioType0941.MioEnum0942 var37x = MioType0941.MioEnum0942.MID;
            MessageSignatureData var36x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var35x = var2x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var35x, var36x, var37x);
            var39x.printStackTrace();
         }

         return 1;
      };
      LiteralArgumentBuilder var83 = var102;
      ArgumentBuilder var86 = var83.executes(var84);
      LiteralArgumentBuilder var85 = var10000;
      var85.then(var86);
      String var87 = recoveredText$17();
      LiteralArgumentBuilder var103 = MioType0758.literal(var87);
      Command var89 = var1x -> {
         int var4x = 1373334633;
         MioType0151 var3x = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt;
         MioType1276 var10000x = var3x.m$$I9WBgUum5paU6cy5bqiLkZZ5VzV1kwHB5vYmqmvUX5g97KvgS9dcXyRtLLyFTgJT4ulrrn3YMy2PbpzK9KLZaw03BQvfA0HVq(var4x);
         int var6x = -1188245241;
         MioType1276 var5x = var10000x;
         MioContract0763 var2x = var5x.m$$JarWb08B4AwalSN3MHaVHRAyLiNgbELNEZPlf7cECuqxaTw54FaziILIZimfUW7wXsXhMfQvYdb1hIdaQF4DTqoxvYwtVR9tG(var6x);
         if (var2x == null) {
            String var7x = recoveredText$25();
            MutableText var13x = Text.literal(var7x);
            MioType0941.MioEnum0942 var10x = MioType0941.MioEnum0942.MID;
            MessageSignatureData var9x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
            MutableText var8x = var13x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var8x, var9x, var10x);
            return 1;
         } else {
            Runnable var12x = () -> {
               MioContract0763 var3xx = var2x;
               PresetComponent var2xx = this;
               String var4xx = var2xx.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3xx);
               MutableText var10000xx = Text.literal(var4xx);
               MessageSignatureData var6xx = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var5xx = var10000xx;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var5xx, var6xx);
            };
            PresetComponent var11x = this;
            var11x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12x);
            return 1;
         }
      };
      LiteralArgumentBuilder var88 = var103;
      ArgumentBuilder var91 = var88.executes(var89);
      LiteralArgumentBuilder var90 = var1;
      var90.then(var91);
      Command var93 = var1x -> {
         Runnable var3x = () -> {
            MinecraftClient var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            MioType1353 var1xx = new MioType1353();
            MinecraftClient var0 = var10000x;
            var0.setScreen(var1xx);
         };
         PresetComponent var2x = this;
         var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
         return 1;
      };
      LiteralArgumentBuilder var92 = var1;
      var92.executes(var93);
   }

   private String m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract0763 var1) {
      String var16;
      switch (var1) {
         case MioContract0763.MioType0766 var4:
            MioContract0763.MioType0766 var9 = var4;
            var16 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9.a())
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$18());
            break;
         case MioContract0763.MioType0765 var5:
            MioContract0763.MioType0765 var10 = var5;
            var16 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10.b())
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$19());
            break;
         case MioContract0763.MioType0764 var6:
            MioContract0763.MioType0764 var11 = var6;
            MioType0962 var17 = var11.b();
            int var13 = 1995417875;
            MioType0962 var12 = var17;
            var16 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var12.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g(var13)
               )
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$20());
            break;
         case MioContract0763.MioType0767 var7:
            MioContract0763.MioType0767 var14 = var7;
            var16 = var14.b();
            MioContract0763.MioType0767 var15 = var7;
            var16 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15.c())
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$21());
            break;
         default:
            throw new MatchException(null, null);
      }

      return var16;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0962 var1, Predicate var2) {
      ModuleManager var6 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var7 = (List)var6.getRegistry();
      Iterator var3 = var7.iterator();

      while (true) {
         Iterator var8 = var3;
         if (!var8.hasNext()) {
            return;
         }

         Iterator var9 = var3;
         Module var4 = (Module)var9.next();
         if (!(var4 instanceof MioType1768)) {
            Module var11 = var4;
            Predicate var10 = var2;
            if (var10.test(var11)) {
               try {
                  int var13 = -2137711710;
                  MioType0962 var12 = var1;
                  JsonObject var14 = var12.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl(var13);
                  JsonObject var10001 = var14.getAsJsonObject();
                  Module var15 = var4;
                  String var17 = var15.getConfigName();
                  JsonObject var16 = var10001;
                  JsonElement var19 = var16.get(var17);
                  Module var18 = var4;
                  var18.fromJson(var19);
               } catch (Exception var20) {
               }
            }
         }
      }
   }

   private String m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Predicate var1, int var2) {
      ModuleManager var3 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var4 = (List)var3.getRegistry();
      Stream var10000 = var4.stream();
      Predicate var6 = var1;
      Stream var5 = var10000;
      var10000 = var5.filter(var6);
      Function<Module, String> lambdaLocal8 = MioType1695::getName;
      Stream var7 = var10000;
      var10000 = var7.map(lambdaLocal8);
      String var9 = recoveredText$22();
      Collector var11 = Collectors.joining(var9);
      Stream var10 = var10000;
      return ((java.lang.String) (java.lang.Object) (var10.collect(var11)));
   }

   private CompletableFuture m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
      CommandContext var1, SuggestionsBuilder var2
   ) {
      MioType0118 var3 = new MioType0118();
      SuggestionsBuilder var6 = var2;
      CommandContext<?> var5 = var1;
      MioType0118 var4 = var3;
      return var4.listSuggestions(var5, var6);
   }

   public static void m$$SYQpIgXiifEgPMRGw4c09y8EwDL32PPqsacLg3dGmNEbj9Il4LAQYo21Wzc0peaSWi0wJ2EdZoVyN2V6aoVmu1SZPhkBjQCmI() {
      MutableText var0 = Text.empty();
      String var5 = recoveredText$23();
      MutableText var4 = var0;
      var4.append(var5);
      ModuleManager var6 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
      List var7 = (List)var6.getRegistry();
      Iterator var1 = var7.iterator();

      while (true) {
         Iterator var8 = var1;
         if (!var8.hasNext()) {
            byte var33 = -2;
            MutableText var32 = var0;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var32, var33);
            return;
         }

         Iterator var9 = var1;
         Module var2 = (Module)var9.next();
         Module var10 = var2;
         Keybind var3 = var10.getKeybind();
         int var12 = 18387197;
         Keybind var11 = var3;
         if (!var11.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var12)) {
            String var14 = "\n";
            MutableText var13 = var0;
            var13.append(var14);
            Module var15 = var2;
            String var17 = var15.getName();
            MutableText var16 = var0;
            var16.append(var17);
            String var19 = recoveredText$24();
            MutableText var18 = var0;
            var18.append(var19);
            Keybind var20 = var3;
            String var22 = var20.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
            MutableText var21 = var0;
            var21.append(var22);
            String var24 = " ";
            MutableText var23 = var0;
            var23.append(var24);
            int var26 = -789644938;
            Keybind var25 = var3;
            Keybind.MioEnum1293 var27 = var25.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var26);
            String var10001 = var27.getName();
            int var29 = -574663222;
            String var28 = var10001;
            Text var31 = MioType0941.m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(var28, var29);
            MutableText var30 = var0;
            var30.append(var31);
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "preset";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "config";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "cfg";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "category";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "save";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "rename";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "load";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "specific";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "module_category";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Category";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "modules";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "export";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "module";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "import";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "undo";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "Restored config before loading \u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return "Restored state before saving \u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "Restored deleted preset \u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "Restored name \u0001 for \u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$22() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$23() {
      return "Preset binds: ";
   }

   // $VF: synthetic method
   private static String recoveredText$24() {
      return " - ";
   }

   // $VF: synthetic method
   private static String recoveredText$25() {
      return "Nothing to undo.";
   }

   // $VF: synthetic method
   private static String recoveredText$26() {
      return "Successfully loaded ";
   }

   // $VF: synthetic method
   private static String recoveredText$27() {
      return " config from your clipboard";
   }

   // $VF: synthetic method
   private static String recoveredText$28() {
      return "Failed to load module config";
   }

   // $VF: synthetic method
   private static String recoveredText$29() {
      return "Base64";
   }

   // $VF: synthetic method
   private static String recoveredText$30() {
      return " due to invalid input";
   }

   // $VF: synthetic method
   private static String recoveredText$31() {
      return " due to an unknown reason";
   }

   // $VF: synthetic method
   private static String recoveredText$32() {
      return "Successfully copied ";
   }

   // $VF: synthetic method
   private static String recoveredText$33() {
      return " config to your clipboard";
   }

   // $VF: synthetic method
   private static String recoveredText$34() {
      return "Preset list: ";
   }

   // $VF: synthetic method
   private static String recoveredText$35() {
      return "Preset \u0001 for \u0001 has been loaded.";
   }

   // $VF: synthetic method
   private static String recoveredText$36() {
      return "Preset \u0001 has been loaded.";
   }

   // $VF: synthetic method
   private static String recoveredText$37() {
      return "The name of \u0001 has been set to \u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$38() {
      return "Preset \u0001 has been deleted.";
   }

   // $VF: synthetic method
   private static String recoveredText$39() {
      return "Preset \u0001 has been saved.";
   }
}
