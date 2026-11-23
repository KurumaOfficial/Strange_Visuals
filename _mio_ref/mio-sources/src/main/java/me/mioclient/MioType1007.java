package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.awt.Color;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.command.CommandSource;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.registry.Registry;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.text.HoverEvent.ShowText;
import net.minecraft.util.Formatting;
import org.jetbrains.annotations.NotNull;

public final class MioType1007 extends MioType0758 {
   private static NotificationsModule m$$00iihy4JrTKRHrUt9QL03HLUtUfCPZlLq0Q6OWW4WgwJuzR27lQFxBO4gwREf7TxIpSogxF3ZPf1c4gYMUcOVPTyj3XSAPoJY;
   private final Module m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;

   public MioType1007(Module var1) {
      super(var1.getName());
      this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0 = var1;
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$0();
      BoolArgumentType var3 = BoolArgumentType.bool();
      String var2 = var10001;
      RequiredArgumentBuilder var54 = MioType0758.argument(var2, var3);
      SuggestionProvider var5 = (var0, var1x) -> {
         SuggestionsBuilder var2x = var1x;
         return var2x.buildFuture();
      };
      RequiredArgumentBuilder var4 = var54;
      RequiredArgumentBuilder var55 = var4.suggests(var5);
      Command var7 = var1x -> {
         Module var10000x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002x = recoveredText$0();
         Class<Boolean> var4x = Boolean.class;
         String var3x = var10002x;
         CommandContext<?> var2x = var1x;
         Boolean var5x = var2x.getArgument(var3x, var4x);
         boolean var7x = var5x;
         Module var6x = var10000x;
         var6x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7x);
         return 1;
      };
      RequiredArgumentBuilder var6 = var55;
      ArgumentBuilder var9 = var6.executes(var7);
      LiteralArgumentBuilder var8 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var8.then(var9);
      var10001 = recoveredText$1();
      MioType0379 var11 = new MioType0379(this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0);
      String var10 = var10001;
      RequiredArgumentBuilder var57 = MioType0758.argument(var10, var11);
      String[] var12 = new String[]{recoveredText$2()};
      RequiredArgumentBuilder var10002 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
      SuggestionProvider var14 = this::m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8;
      RequiredArgumentBuilder var13 = var10002;
      var10002 = var13.suggests(var14);
      Command var16 = var1x -> {
         Module var10001x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002x = recoveredText$1();
         int var7x = -1894229731;
         String var6x = var10002x;
         Module var5x = var10001x;
         CommandContext<?> var4x = var1x;
         MioType0042 var2x = MioType0379.getOption(var4x, var5x, var6x, var7x);
         if (var2x instanceof MioType0708 var3x) {
            MioType0708 var8x = var3x;
            Set var9x = (Set)var8x.getValue();
            var9x.clear();
            int var11x = 199708397;
            MioType0708 var10x = var3x;
            var10x.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(var11x);
            NotificationsModule var10000x = (NotificationsModule)NativeBridge.module(NotificationsModule.class);
            int var13x = 1640308537;
            NotificationsModule var12x = var10000x;
            if (var12x.m$$7CWUYc5twDhFIRYJQbbdMiH9krmT04wSpKOOnHm6jWcjZAgWaPfUXQXTkGJqW2DkyQNQD1UWB3Ea6xsZVV7pUsfpQLloJNwbe(var13x)) {
               Module var14x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
               String var15x = var14x.getName();
               MutableText var30x = Text.literal(var15x);
               String var16x = " ";
               MutableText var33x = Text.literal(var16x);
               MioType0042 var17x = var2x;
               String var19x = var17x.getName();
               MutableText var18x = var33x;
               MutableText var34x = var18x.append(var19x);
               UnaryOperator<Style> lambdaLocal21 = var0 -> {
                  Formatting var2xx = Formatting.GRAY;
                  Style var1xx = var0;
                  return var1xx.withFormatting(var2xx);
               };
               MutableText var20x = var34x;
               MutableText var23x = var20x.styled(lambdaLocal21);
               MutableText var22x = var30x;
               MutableText var31x = var22x.append((Text)var23x);
               String var25x = recoveredText$17();
               MutableText var24x = var31x;
               MutableText var32x = var24x.append(var25x);
               Module var26x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
               MessageSignatureData var35x = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var26x
               );
               MioType0941.MioEnum0942 var29x = MioType0941.MioEnum0942.LOW;
               MessageSignatureData var28x = var35x;
               MutableText var27x = var32x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var27x, var28x, var29x);
            }
         }

         return 1;
      };
      RequiredArgumentBuilder var15 = var10002;
      ArgumentBuilder var18 = var15.executes(var16);
      RequiredArgumentBuilder var17 = var57;
      RequiredArgumentBuilder var58 = (RequiredArgumentBuilder)var17.then(var18);
      String var65 = recoveredText$3();
      MioType0902 var20 = new MioType0902(
         this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0, recoveredText$1()
      );
      String var19 = var65;
      var10002 = MioType0758.argument(var19, var20);
      Command var22 = var1x -> {
         Module var10001x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002x = recoveredText$1();
         int var11x = -1894229731;
         String var10x = var10002x;
         Module var9x = var10001x;
         CommandContext<?> var8x = var1x;
         MioType0042 var2x = MioType0379.getOption(var8x, var9x, var10x, var11x);
         String var77 = recoveredText$3();
         Class<String> var14x = String.class;
         String var13x = var77;
         CommandContext<?> var12x = var1x;
         String var3x = var12x.getArgument(var13x, var14x);

         try {
            Formatting var4x = null;
            if (var2x instanceof MioType1310 var5x) {
               int var16x = 781981758;
               MioType1310 var15x = var5x;
               Registry var17x = var15x.m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(var16x);
               MioContract1524 var6x = MioContract1524.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var17x
               );
               String var19x = var3x;
               MioContract1524 var18x = var6x;
               Collection var7x = var18x.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var19x);
               Collection var20x = var7x;
               if (!var20x.isEmpty()) {
                  Collection var21x = var7x;
                  Stream var70 = var21x.stream();
                  Predicate<MioType0458> lambdaLocal23 = var1xx -> {
                     int var3xx = -2025440148;
                     MioType0458 var2xx = var1xx;
                     String var10001xx = var2xx.m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w(var3xx);
                     int var6xx = -645512800;
                     String var5xx = var10001xx;
                     MioType1310 var4xx = var5x;
                     return var4xx.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var5xx, var6xx);
                  };
                  Stream var22x = var70;
                  if (var22x.anyMatch(lambdaLocal23)) {
                     Consumer<MioType0458> lambdaLocal25 = var1xx -> {
                        int var3xx = -2025440148;
                        MioType0458 var2xx = var1xx;
                        String var10001xx = var2xx.m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w(var3xx);
                        int var6xx = -1490738194;
                        String var5xx = var10001xx;
                        MioType1310 var4xx = var5x;
                        var4xx.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var5xx, var6xx);
                     };
                     Collection var24x = var7x;
                     var24x.forEach(lambdaLocal25);
                     var4x = Formatting.RED;
                  } else {
                     Consumer<MioType0458> lambdaLocal27 = var1xx -> {
                        int var3xx = -2025440148;
                        MioType0458 var2xx = var1xx;
                        String var10001xx = var2xx.m$$eLdRobYVUfMv4Y93qgorZyyT10FhoBNAOsbeQXToFhShfqWqaXaffNCTX1h8UNzZIcrsFIJp4wOanqyBvT1F8amdhcH1y0M9w(var3xx);
                        int var6xx = 239948166;
                        String var5xx = var10001xx;
                        MioType1310 var4xx = var5x;
                        var4xx.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var5xx, var6xx);
                     };
                     Collection var26x = var7x;
                     var26x.forEach(lambdaLocal27);
                     var4x = Formatting.GREEN;
                  }
               }
            }

            if (var4x == null) {
               String var29x = var3x;
               MioType0042 var28x = var2x;
               var28x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var29x);
            }

            MioType0042 var31x = var2x;
            MioType1007 var30x = this;
            Object var66x = var30x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var31x);
            if (var2x instanceof MioType0708 var67x) {
               if (var4x == null) {
                  int var34x = -645512800;
                  String var33x = var3x;
                  MioType0708 var32x = var67x;
                  var4x = var32x.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var33x, var34x)
                     ? Formatting.GREEN
                     : Formatting.RED;
               }

               Formatting var68x = var4x;
               String var35x = var3x;
               MutableText var71 = Text.literal(var35x);
               UnaryOperator<Style> lambdaLocal37 = var1xx -> {
                  Formatting var3xx = var68x;
                  Style var2xx = var1xx;
                  return var2xx.withFormatting(var3xx);
               };
               MutableText var36x = var71;
               var66x = var36x.styled(lambdaLocal37);
            }

            NotificationsModule var72 = (NotificationsModule)NativeBridge.module(NotificationsModule.class);
            int var39x = 1640308537;
            NotificationsModule var38x = var72;
            if (var38x.m$$7CWUYc5twDhFIRYJQbbdMiH9krmT04wSpKOOnHm6jWcjZAgWaPfUXQXTkGJqW2DkyQNQD1UWB3Ea6xsZVV7pUsfpQLloJNwbe(var39x)) {
               Module var40x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
               String var41x = var40x.getName();
               MutableText var73 = Text.literal(var41x);
               String var42x = " ";
               MutableText var79 = Text.literal(var42x);
               MioType0042 var43x = var2x;
               String var45x = var43x.getName();
               MutableText var44x = var79;
               MutableText var80 = var44x.append(var45x);
               UnaryOperator<Style> lambdaLocal47 = var0 -> {
                  Formatting var2xx = Formatting.GRAY;
                  Style var1xx = var0;
                  return var1xx.withFormatting(var2xx);
               };
               MutableText var46x = var80;
               MutableText var49x = var46x.styled(lambdaLocal47);
               MutableText var48x = var73;
               MutableText var74 = var48x.append((Text)var49x);
               String var51x = recoveredText$15();
               MutableText var50x = var74;
               MutableText var75 = var50x.append(var51x);
               Object var53x = var66x;
               MutableText var52x = var75;
               MutableText var76 = var52x.append((Text)var53x);
               Module var54x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
               MessageSignatureData var81 = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  var54x
               );
               MioType0941.MioEnum0942 var57x = MioType0941.MioEnum0942.LOW;
               MessageSignatureData var56x = var81;
               MutableText var55x = var76;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var55x, var56x, var57x);
            }
         } catch (Throwable var65x) {
            String var58x = recoveredText$16();
            MutableText var10000x = Text.literal(var58x);
            String var60x = var3x;
            MutableText var59x = var10000x;
            var10000x = var59x.append(var60x);
            Module var61x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
            MessageSignatureData var78 = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var61x
            );
            MioType0941.MioEnum0942 var64x = MioType0941.MioEnum0942.HIGH;
            MessageSignatureData var63x = var78;
            MutableText var62x = var10000x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var62x, var63x, var64x);
         }

         return 1;
      };
      RequiredArgumentBuilder var21 = var10002;
      ArgumentBuilder var24 = var21.executes(var22);
      RequiredArgumentBuilder var23 = var58;
      RequiredArgumentBuilder var59 = (RequiredArgumentBuilder)var23.then(var24);
      String var25 = recoveredText$4();
      LiteralArgumentBuilder var67 = MioType0758.literal(var25);
      Command var27 = var1x -> {
         Module var10001x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002x = recoveredText$1();
         int var6x = -1894229731;
         String var5x = var10002x;
         Module var4x = var10001x;
         CommandContext<?> var3x = var1x;
         MioType0042 var2x = MioType0379.getOption(var3x, var4x, var5x, var6x);
         MioType0042 var7x = var2x;
         var7x.reset();
         return 1;
      };
      LiteralArgumentBuilder var26 = var67;
      ArgumentBuilder var29 = var26.executes(var27);
      RequiredArgumentBuilder var28 = var59;
      RequiredArgumentBuilder var60 = (RequiredArgumentBuilder)var28.then(var29);
      Command var31 = var1x -> {
         Module var10001x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002x = recoveredText$1();
         int var6x = -1894229731;
         String var5x = var10002x;
         Module var4x = var10001x;
         CommandContext<?> var3x = var1x;
         MioType0042 var2x = MioType0379.getOption(var3x, var4x, var5x, var6x);
         Module var7x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var8x = var7x.getName();
         MutableText var10000x = Text.literal(var8x);
         String var9x = " ";
         MutableText var29x = Text.literal(var9x);
         MioType0042 var10x = var2x;
         String var12x = var10x.getName();
         MutableText var11x = var29x;
         MutableText var30x = var11x.append(var12x);
         UnaryOperator<Style> lambdaLocal14 = var0 -> {
            Formatting var2xx = Formatting.GRAY;
            Style var1xx = var0;
            return var1xx.withFormatting(var2xx);
         };
         MutableText var13x = var30x;
         MutableText var16x = var13x.styled(lambdaLocal14);
         MutableText var15x = var10000x;
         var10000x = var15x.append((Text)var16x);
         String var18x = recoveredText$15();
         MutableText var17x = var10000x;
         var10000x = var17x.append(var18x);
         MioType0042 var20x = var2x;
         MioType1007 var19x = this;
         Text var22x = var19x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var20x);
         MutableText var21x = var10000x;
         var10000x = var21x.append(var22x);
         Module var23x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         MessageSignatureData var25x = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23x);
         MutableText var24x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var24x, var25x);
         return 1;
      };
      RequiredArgumentBuilder var30 = var60;
      ArgumentBuilder var33 = var30.executes(var31);
      LiteralArgumentBuilder var32 = var10000;
      var10000 = (LiteralArgumentBuilder)var32.then(var33);
      String var34 = recoveredText$5();
      LiteralArgumentBuilder var61 = MioType0758.literal(var34);
      String var68 = recoveredText$0();
      BoolArgumentType var36 = BoolArgumentType.bool();
      String var35 = var68;
      var10002 = MioType0758.argument(var35, var36);
      Command var38 = var1x -> {
         Module var10000x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002x = recoveredText$0();
         Class<Boolean> var4x = Boolean.class;
         String var3x = var10002x;
         CommandContext<?> var2x = var1x;
         Boolean var5x = var2x.getArgument(var3x, var4x);
         boolean var7x = var5x;
         Module var6x = var10000x;
         var6x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7x);
         return 1;
      };
      RequiredArgumentBuilder var37 = var10002;
      ArgumentBuilder var40 = var37.executes(var38);
      LiteralArgumentBuilder var39 = var61;
      LiteralArgumentBuilder var62 = (LiteralArgumentBuilder)var39.then(var40);
      Command var42 = var1x -> {
         String var2x = recoveredText$11();
         MutableText var10000x = Text.literal(var2x);
         Module var3x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var4x = var3x.getName();
         MutableText var10001x = Text.literal(var4x);
         UnaryOperator<Style> lambdaLocal6 = var0 -> {
            Formatting var2xx = Formatting.GRAY;
            Style var1xx = var0;
            return var1xx.withFormatting(var2xx);
         };
         MutableText var5x = var10001x;
         MutableText var8x = var5x.styled(lambdaLocal6);
         MutableText var7x = var10000x;
         var10000x = var7x.append((Text)var8x);
         String var10x = recoveredText$12();
         MutableText var9x = var10000x;
         var10000x = var9x.append(var10x);
         Module var11x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var12x = var11x.isToggled() ? recoveredText$13() : recoveredText$14();
         var10001x = Text.literal(var12x);
         UnaryOperator<Style> lambdaLocal14 = var1xx -> {
            Module var2xx = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
            Style var10000xx;
            if (var2xx.isToggled()) {
               Formatting var4xx = Formatting.GREEN;
               Style var3xx = var1xx;
               var10000xx = var3xx.withFormatting(var4xx);
            } else {
               Formatting var6x = Formatting.RED;
               Style var5xx = var1xx;
               var10000xx = var5xx.withFormatting(var6x);
            }

            return var10000xx;
         };
         MutableText var13x = var10001x;
         MutableText var16x = var13x.styled(lambdaLocal14);
         MutableText var15x = var10000x;
         var10000x = var15x.append((Text)var16x);
         Module var17x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         MessageSignatureData var19x = MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17x);
         MutableText var18x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18x, var19x);
         return 1;
      };
      LiteralArgumentBuilder var41 = var62;
      ArgumentBuilder var44 = var41.executes(var42);
      LiteralArgumentBuilder var43 = var10000;
      var10000 = (LiteralArgumentBuilder)var43.then(var44);
      Command var46 = var1x -> {
         MutableText var2x = Text.empty();
         int var14x = -1462875794;
         MioType1007 var13x = this;
         MutableText var3x = var13x.m$$r40u8UGCB4wpaOz0iDt6bs5qDub4N9YmbEk8tmyS7aGNmxl63xMFijVPFPmRJrz39unvffAxqjid0cJyvERPfqPBPDKSt5r6v(var14x);
         MutableText var16x = var3x;
         MutableText var15x = var2x;
         MutableText var10000x = var15x.append((Text)var16x);
         String var10001x = recoveredText$8();
         Object[] var10002x = new Object[2];
         Module var17x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         Keybind var18x = var17x.getKeybind();
         var10002x[0] = var18x.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT();
         Module var19x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         Keybind var10005 = var19x.getKeybind();
         int var21x = -789644938;
         Keybind var20x = var10005;
         Keybind.MioEnum1293 var22x = var20x.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var21x);
         var10002x[1] = var22x.getName();
         Object[] var24x = var10002x;
         String var23x = var10001x;
         String var26x = var23x.formatted(var24x);
         MutableText var25x = var10000x;
         var25x.append(var26x);
         int var28x = 2029360860;
         Module var27x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         List var29x = var27x.getRegistry(var28x);
         Iterator var4x = var29x.iterator();

         while (true) {
            Iterator var30x = var4x;
            if (!var30x.hasNext()) {
               MessageSignatureData var74 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var73 = var2x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var73, var74);
               return 1;
            }

            Iterator var31x = var4x;
            MioType0042 var5x = (MioType0042)var31x.next();
            MioType0042 var32x = var5x;
            String var33x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32x.getName())
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$9());
            MutableText var6x = Text.literal(var33x);
            switch (var5x) {
               case MioType0394 var9x:
                  MioType0394 var35x = var9x;
                  Enum var36x = (Enum)var35x.getValue();
                  String var37x = MioType0674.m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(
                     var36x.name()
                  );
                  MutableText var81 = Text.literal(var37x);
                  Formatting var39x = Formatting.GRAY;
                  MutableText var38x = var81;
                  MutableText var41x = var38x.formatted(var39x);
                  MutableText var40x = var6x;
                  var40x.append((Text)var41x);
                  break;
               case MioType0708 var10x:
                  var10001x = recoveredText$6();
                  int var43x = 541447612;
                  MioType0708 var42x = var10x;
                  Set var45x = var42x.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var43x);
                  String var44x = var10001x;
                  String var46x = String.join(var44x, var45x);
                  MutableText var80 = Text.literal(var46x);
                  Formatting var48x = Formatting.GRAY;
                  MutableText var47x = var80;
                  MutableText var50x = var47x.formatted(var48x);
                  MutableText var49x = var6x;
                  var49x.append((Text)var50x);
                  break;
               case MioType1595 var11x:
                  int var52x = 1583572641;
                  MioType1595 var51x = var11x;
                  String var12x = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var51x.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var52x),
                     !var11x.m$$yRAkuKtAstSgAXfNHKqsxPgKB6kXtzp1HyPM5YmcfIzddfRqnp1p2nTSUQruhi6zhalyNdVQnhyz149jHkIkpNLGZQ8T8e1i0
                  );
                  String var53x = var12x;
                  MutableText var78 = Text.literal(var53x);
                  UnaryOperator<Style> lambdaLocal55 = var1xx -> {
                     int var3xx = 1583572641;
                     MioType1595 var2xx = var11x;
                     Color var4xx = var2xx.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var3xx);
                     int var6xx = var4xx.hashCode();
                     Style var5xx = var1xx;
                     return var5xx.withColor(var6xx);
                  };
                  MutableText var54x = var78;
                  MutableText var57x = var54x.styled(lambdaLocal55);
                  MutableText var56x = var6x;
                  var56x.append((Text)var57x);
                  break;
               default:
                  MioType0042 var58x = var5x;
                  Object var59x = var58x.getValue();
                  String var60x = var59x.toString();
                  MutableText var77 = Text.literal(var60x);
                  Formatting var62x = Formatting.GRAY;
                  MutableText var61x = var77;
                  MutableText var64x = var61x.formatted(var62x);
                  MutableText var63x = var6x;
                  var63x.append((Text)var64x);
            }

            int var65x = -1547762605;
            String var76 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var65x);
            Module var66x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
            String var67x = var66x.getName();
            var10001x = var67x.toLowerCase();
            MioType0042 var68x = var5x;
            String var75 = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var68x.getName())
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001x)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var76)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$10());
            UnaryOperator<Style> lambdaLocal70 = var1xx -> {
               SuggestCommand var3xx = new SuggestCommand(var75);
               Style var2xx = var1xx;
               return var2xx.withClickEvent((ClickEvent)var3xx);
            };
            MutableText var69x = var6x;
            var69x.styled(lambdaLocal70);
            MutableText var72 = var6x;
            MutableText var71 = var2x;
            var71.append((Text)var72);
         }
      };
      LiteralArgumentBuilder var45 = var10000;
      var45.executes(var46);
      String var47 = recoveredText$4();
      LiteralArgumentBuilder var63 = MioType0758.literal(var47);
      Command var49 = var1x -> {
         int var5x = 2029360860;
         Module var4x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         List var6x = var4x.getRegistry(var5x);
         Iterator var2x = var6x.iterator();

         while (true) {
            Iterator var7x = var2x;
            if (!var7x.hasNext()) {
               return 1;
            }

            Iterator var8x = var2x;
            MioType0042 var3x = (MioType0042)var8x.next();
            MioType0042 var9x = var3x;
            var9x.reset();
         }
      };
      LiteralArgumentBuilder var48 = var63;
      ArgumentBuilder var51 = var48.executes(var49);
      LiteralArgumentBuilder var50 = var1;
      var50.then(var51);
   }

   @NotNull
   private MutableText m$$r40u8UGCB4wpaOz0iDt6bs5qDub4N9YmbEk8tmyS7aGNmxl63xMFijVPFPmRJrz39unvffAxqjid0cJyvERPfqPBPDKSt5r6v(int var1) {
      Module var3 = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
      String var4 = var3.getName();
      MutableText var2 = Text.literal(var4);
      UnaryOperator<Style> lambdaLocal6 = var1x -> {
         Supplier<Integer> lambdaLocal3 = () -> {
            Module var1xx = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
            Integer var10000;
            if (var1xx.isToggled()) {
               Formatting var2xx = Formatting.GREEN;
               var10000 = var2xx.getColorValue();
            } else {
               Formatting var3x = Formatting.RED;
               var10000 = var3x.getColorValue();
            }

            return var10000;
         };
         Style var2x = var1x;
         return MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x, lambdaLocal3);
      };
      MutableText var5 = var2;
      var5.styled(lambdaLocal6);
      UnaryOperator<Style> lambdaLocal8 = var1x -> {
         Module var2x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10003 = var2x.getDescription();
         String var4x = "\n";
         String var3x = var10003;
         String var5x = var3x.split(var4x)[0];
         ShowText var7x = new ShowText(Text.literal(var5x));
         Style var6x = var1x;
         return var6x.withHoverEvent((HoverEvent)var7x);
      };
      MutableText var7 = var2;
      var7.styled(lambdaLocal8);
      UnaryOperator<Style> lambdaLocal10 = var1x -> {
         int var2x = -1547762605;
         String var10003 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var2x);
         Module var3x = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         RunCommand var5x = new RunCommand(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x.getName())
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10003)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7())
         );
         Style var4x = var1x;
         return var4x.withClickEvent((ClickEvent)var5x);
      };
      MutableText var9 = var2;
      var9.styled(lambdaLocal10);
      return var2;
   }

   private CompletableFuture m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
      CommandContext var1, SuggestionsBuilder var2
   ) {
      try {
      me.mioclient.portable.SourceExceptions.<com.mojang.brigadier.exceptions.CommandSyntaxException>declared();

         Module var10001 = this.m$$IOcJDYggiE3YL8TraYFMqwQpRg0jUC0NtNYfWxOEJbaXXVBHps8kE3H3UlTsakPLoAuPy36OsFVbE1lGOvC989StmstaoWsy0;
         String var10002 = recoveredText$1();
         int var7 = -1894229731;
         String var6 = var10002;
         Module var5 = var10001;
         CommandContext<?> var4 = var1;
         MioType0042 var3 = MioType0379.getOption(var4, var5, var6, var7);
         if (var3 instanceof MioType0708) {
            String[] var10000 = new String[]{recoveredText$2()};
            SuggestionsBuilder var9 = var2;
            String[] var8 = var10000;
            return CommandSource.suggestMatching(var8, var9);
         }
      } catch (CommandSyntaxException var10) {
      }

      return Suggestions.empty();
   }

   private Text m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0042 var1) {
      MioType0042 var6 = var1;
      Object var7 = var6.getValue();
      String var8 = var7.toString();
      MutableText var2 = Text.literal(var8);
      if (var1 instanceof MioType1595 var3) {
         int var10 = 1583572641;
         MioType1595 var9 = var3;
         String var11 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var9.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var10), true
         );
         MutableText var10000 = Text.literal(var11);
         UnaryOperator<Style> lambdaLocal13 = var1x -> {
            MioType0042 var2x = var1;
            int var4x = var2x.getValue().hashCode();
            Style var3x = var1x;
            return var3x.withColor(var4x);
         };
         MutableText var12 = var10000;
         var2 = var12.styled(lambdaLocal13);
      } else if (var1 instanceof MioType0708 var4) {
         int var15 = 541447612;
         MioType0708 var14 = var4;
         Set var26 = var14.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var15);
         String var16 = recoveredText$6();
         MutableText var10001 = Text.literal(var16);
         UnaryOperator<Style> lambdaLocal18 = var0 -> {
            Formatting var2x = Formatting.GRAY;
            Style var1x = var0;
            return var1x.withFormatting(var2x);
         };
         MutableText var17 = var10001;
         var10001 = var17.styled(lambdaLocal18);
         Function<String, Text> lambdaLocal21 = Text::literal;
         MutableText var20 = var10001;
         Set var19 = var26;
         var2 = Texts.join(var19, (Text)var20, lambdaLocal21);
      } else if (var1 instanceof MioType1613 var5) {
         MioType1613 var22 = var5;
         MioType0478 var27 = (MioType0478)var22.getValue();
         int var24 = 301791371;
         MioType0478 var23 = var27;
         String var25 = var23.getName(var24);
         var2 = Text.literal(var25);
      }

      return var2;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "state";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "setting";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "value";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "reset";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Enabled";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "\u0001toggle \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return " [%s - %s]";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "\n\u0001: ";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "\u0001\u0001 \u0001 ";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Module ";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return " is ";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "enabled";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "disabled";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return ": ";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Invalid value: ";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return ": Cleared";
   }
}
