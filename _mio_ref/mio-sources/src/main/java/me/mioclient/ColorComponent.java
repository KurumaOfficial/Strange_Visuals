package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.awt.Color;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.block.Block;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public final class ColorComponent extends MioType0758 {
   public ColorComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$2();
      int var4 = -415048510;
      DefaultedRegistry var3 = Registries.BLOCK;
      ArgumentType var6 = MioType1484.registry((Registry)var3, var4);
      String var5 = var10002;
      RequiredArgumentBuilder var28 = MioType0758.argument(var5, var6);
      String var7 = recoveredText$3();
      LiteralArgumentBuilder var10003 = MioType0758.literal(var7);
      String var10004 = recoveredText$4();
      MioType0338 var9 = new MioType0338();
      String var8 = var10004;
      RequiredArgumentBuilder var31 = MioType0758.argument(var8, var9);
      Command var11 = this::m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT;
      RequiredArgumentBuilder var10 = var31;
      ArgumentBuilder var13 = var10.executes(var11);
      LiteralArgumentBuilder var12 = var10003;
      ArgumentBuilder var15 = var12.then(var13);
      RequiredArgumentBuilder var14 = var28;
      RequiredArgumentBuilder var29 = (RequiredArgumentBuilder)var14.then(var15);
      String var16 = recoveredText$5();
      var10003 = MioType0758.literal(var16);
      Command var18 = this::m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr;
      LiteralArgumentBuilder var17 = var10003;
      ArgumentBuilder var20 = var17.executes(var18);
      RequiredArgumentBuilder var19 = var29;
      ArgumentBuilder var22 = var19.then(var20);
      LiteralArgumentBuilder var21 = var10001;
      var10001 = (LiteralArgumentBuilder)var21.then(var22);
      Command var24 = this::m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5;
      LiteralArgumentBuilder var23 = var10001;
      ArgumentBuilder var26 = var23.executes(var24);
      LiteralArgumentBuilder var25 = var1;
      var25.then(var26);
   }

   private int m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(CommandContext var1) {
      String var10001 = recoveredText$2();
      Class<Block> var7 = Block.class;
      String var6 = var10001;
      CommandContext<?> var5 = var1;
      Block var2 = var5.getArgument(var6, var7);
      var10001 = recoveredText$4();
      Class<Color> var10 = Color.class;
      String var9 = var10001;
      CommandContext<?> var8 = var1;
      Color var3 = var8.getArgument(var9, var10);
      Color var13 = var3;
      Block var12 = var2;
      MioType1095 var11 = MioClient.m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt;
      var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
      MutableText var4 = Text.empty();
      var10001 = recoveredText$6();
      Object[] var10002 = new Object[1];
      int var15 = -195150373;
      Block var14 = var2;
      var10002[0] = m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var14, var15);
      Object[] var17 = var10002;
      String var16 = var10001;
      String var19 = var16.formatted(var17);
      MutableText var18 = var4;
      var18.append(var19);
      String var20 = MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, true);
      MutableText var32 = Text.literal(var20);
      Color var21 = var3;
      int var23 = var21.hashCode();
      MutableText var22 = var32;
      MutableText var25 = var22.withColor(var23);
      MutableText var24 = var4;
      var24.append((Text)var25);
      String var27 = ".";
      MutableText var26 = var4;
      var26.append(var27);
      byte var29 = -1;
      MutableText var28 = var4;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var28, var29);
      return 1;
   }

   private int m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(CommandContext var1) {
      String var10001 = recoveredText$2();
      Class<Block> var6 = Block.class;
      String var5 = var10001;
      CommandContext<?> var4 = var1;
      Block var2 = var4.getArgument(var5, var6);
      short var10000 = -306;
      Object var9 = null;
      Block var8 = var2;
      MioType1095 var7 = MioClient.m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt;
      var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, (Color)var9);
      String var17 = recoveredText$7();
      Object[] var18 = new Object[1];
      int var11 = -195150373;
      Block var10 = var2;
      var18[0] = m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var10, var11);
      Object[] var13 = var18;
      String var12 = var17;
      String var14 = var12.formatted(var13);
      MutableText var3 = Text.literal(var14);
      byte var16 = -1;
      MutableText var15 = var3;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var15, var16);
      return 1;
   }

   private int m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(CommandContext var1) {
      MutableText var2 = Text.empty();
      int var7 = 785041704;
      MioType1095 var6 = MioClient.m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt;
      Map var8 = var6.m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0(var7);
      int var3 = var8.size();
      String var4 = var3 == 1 ? "" : "s";
      String var5 = var3 == 0 ? "" : ":";
      String var10001 = recoveredText$8();
      Object[] var10002 = new Object[3];
      int var9 = var3;
      var10002[0] = var9;
      var10002[1] = var4;
      var10002[2] = var5;
      Object[] var11 = var10002;
      String var10 = var10001;
      String var13 = var10.formatted(var11);
      MutableText var12 = var2;
      var12.append(var13);
      int var15 = 785041704;
      MioType1095 var14 = MioClient.m$$0tCdtTX37HC9xopoxJvSrwvzmUnTQmjHpBvp0geV2ca6eIp43nTGPeZo5fUEB92nW9gWzWexLroyb5nOvsnWypLmIQrpppdLt;
      Map var10000 = var14.m$$CfylhCixqrLxzm2z7dR5fjioY36FJB35QCXqjdGOcDG3Mqx78NQc1AMVGd3GudAKQjzq5ufEayCAIyXsHXjddgS076wQ7lWf0(var15);
      BiConsumer<Block, Color> lambdaLocal17 = (var1x, var2x) -> {
         String var3x = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x, false);
         String var5x = "\n";
         MutableText var4x = var2;
         var4x.append(var5x);
         int var7x = -195150373;
         Block var6x = var1x;
         String var8x = m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var6x, var7x);
         MutableText var10001x = Text.literal(var8x);
         Formatting var10x = Formatting.GRAY;
         MutableText var9x = var10001x;
         MutableText var12x = var9x.formatted(var10x);
         MutableText var11x = var2;
         var11x.append((Text)var12x);
         String var14x = recoveredText$9();
         MutableText var13x = var2;
         var13x.append(var14x);
         String var15x = var3x;
         var10001x = Text.literal(var15x);
         Color var16x = var2x;
         int var18x = var16x.hashCode();
         MutableText var17x = var10001x;
         MutableText var20 = var17x.withColor(var18x);
         MutableText var19x = var2;
         var19x.append((Text)var20);
      };
      Map var16 = var10000;
      var16.forEach(lambdaLocal17);
      byte var19 = -1;
      MutableText var18 = var2;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18, var19);
      return 1;
   }

   private static String m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(Block var0, int var1) {
      Block var3 = var0;
      DefaultedRegistry var2 = Registries.BLOCK;
      Identifier var4 = var2.getId(var3);
      return var4.toShortTranslationKey();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "color";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "blocks";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "block";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "set";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "hex";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Set %s color to ";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Clear %s color.";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "%d block color%s%s";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return ": ";
   }
}
