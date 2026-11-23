package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import net.minecraft.item.Item;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.HoverEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.Texts;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.HoverEvent.ShowText;

public final class TradeComponent extends MioType0758 {
   public TradeComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$2();
      int var3 = -931208301;
      MioType0278 var5 = MioType0278.fancyString(var3);
      String var4 = var10002;
      RequiredArgumentBuilder var91 = MioType0758.argument(var4, var5);
      String var10003 = recoveredText$3();
      int var7 = -415048510;
      DefaultedRegistry var6 = Registries.ITEM;
      ArgumentType var9 = MioType1484.registry((Registry)var6, var7);
      String var8 = var10003;
      RequiredArgumentBuilder var100 = MioType0758.argument(var8, var9);
      String var10004 = recoveredText$4();
      int var11 = -415048510;
      DefaultedRegistry var10 = Registries.ITEM;
      ArgumentType var13 = MioType1484.registry((Registry)var10, var11);
      String var12 = var10004;
      RequiredArgumentBuilder var104 = MioType0758.argument(var12, var13);
      String var10005 = recoveredText$5();
      byte var15 = 64;
      byte var14 = 1;
      IntegerArgumentType var17 = IntegerArgumentType.integer(var14, var15);
      String var16 = var10005;
      RequiredArgumentBuilder var108 = MioType0758.argument(var16, var17);
      Command var19 = this::m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i;
      RequiredArgumentBuilder var18 = var108;
      ArgumentBuilder var21 = var18.executes(var19);
      RequiredArgumentBuilder var20 = var104;
      RequiredArgumentBuilder var105 = (RequiredArgumentBuilder)var20.then(var21);
      Command var23 = this::m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i;
      RequiredArgumentBuilder var22 = var105;
      ArgumentBuilder var25 = var22.executes(var23);
      RequiredArgumentBuilder var24 = var100;
      ArgumentBuilder var27 = var24.then(var25);
      RequiredArgumentBuilder var26 = var91;
      RequiredArgumentBuilder var92 = (RequiredArgumentBuilder)var26.then(var27);
      Command var29 = this::m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD;
      RequiredArgumentBuilder var28 = var92;
      ArgumentBuilder var31 = var28.executes(var29);
      LiteralArgumentBuilder var30 = var10001;
      ArgumentBuilder var33 = var30.then(var31);
      LiteralArgumentBuilder var32 = var1;
      var32.then(var33);
      String var34 = recoveredText$6();
      var10001 = MioType0758.literal(var34);
      var10002 = recoveredText$0();
      int var36 = 1502807697;
      MioType1525 var35 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
      MioType0250 var38 = MioType0250.simple(var35, var36);
      String var37 = var10002;
      RequiredArgumentBuilder var94 = MioType0758.argument(var37, var38);
      Command var40 = this::m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf;
      RequiredArgumentBuilder var39 = var94;
      ArgumentBuilder var42 = var39.executes(var40);
      LiteralArgumentBuilder var41 = var10001;
      ArgumentBuilder var44 = var41.then(var42);
      LiteralArgumentBuilder var43 = var1;
      var43.then(var44);
      String var45 = recoveredText$7();
      var10001 = MioType0758.literal(var45);
      var10002 = recoveredText$0();
      int var47 = 1502807697;
      MioType1525 var46 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
      MioType0250 var49 = MioType0250.simple(var46, var47);
      String var48 = var10002;
      RequiredArgumentBuilder var96 = MioType0758.argument(var48, var49);
      Command var51 = this::m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO;
      RequiredArgumentBuilder var50 = var96;
      ArgumentBuilder var53 = var50.executes(var51);
      LiteralArgumentBuilder var52 = var10001;
      ArgumentBuilder var55 = var52.then(var53);
      LiteralArgumentBuilder var54 = var1;
      var54.then(var55);
      String var56 = recoveredText$8();
      var10001 = MioType0758.literal(var56);
      var10002 = recoveredText$0();
      int var58 = 1502807697;
      MioType1525 var57 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
      MioType0250 var60 = MioType0250.simple(var57, var58);
      String var59 = var10002;
      RequiredArgumentBuilder var98 = MioType0758.argument(var59, var60);
      String var61 = recoveredText$9();
      LiteralArgumentBuilder var101 = MioType0758.literal(var61);
      Command var63 = this::m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR;
      LiteralArgumentBuilder var62 = var101;
      ArgumentBuilder var65 = var62.executes(var63);
      RequiredArgumentBuilder var64 = var98;
      RequiredArgumentBuilder var99 = (RequiredArgumentBuilder)var64.then(var65);
      var10003 = recoveredText$10();
      MioType1150 var67 = new MioType1150();
      String var66 = var10003;
      RequiredArgumentBuilder var103 = MioType0758.argument(var66, var67);
      var10004 = recoveredText$11();
      IntegerArgumentType var69 = IntegerArgumentType.integer();
      String var68 = var10004;
      RequiredArgumentBuilder var107 = MioType0758.argument(var68, var69);
      Command var71 = this::m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq;
      RequiredArgumentBuilder var70 = var107;
      ArgumentBuilder var73 = var70.executes(var71);
      RequiredArgumentBuilder var72 = var103;
      ArgumentBuilder var75 = var72.then(var73);
      RequiredArgumentBuilder var74 = var99;
      ArgumentBuilder var77 = var74.then(var75);
      LiteralArgumentBuilder var76 = var10001;
      ArgumentBuilder var79 = var76.then(var77);
      LiteralArgumentBuilder var78 = var1;
      var78.then(var79);
      String var80 = recoveredText$12();
      var10001 = MioType0758.literal(var80);
      Command var82 = this::m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb;
      LiteralArgumentBuilder var81 = var10001;
      ArgumentBuilder var84 = var81.executes(var82);
      LiteralArgumentBuilder var83 = var1;
      var83.then(var84);
      Command var86 = var1x -> {
         MioType0164 var3x = new MioType0164();
         TradeComponent var2x = this;
         return var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
      };
      LiteralArgumentBuilder var85 = var1;
      var85.executes(var86);
   }

   private int m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(CommandContext var1) {
      String var10001 = recoveredText$2();
      Class<String> var5 = String.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      String var2 = var3.getArgument(var4, var5);
      MioType0284 var7 = new MioType0284(var2);
      TradeComponent var6 = this;
      return var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
   }

   private int m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1625> var5 = MioType1625.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      MioType1625 var2 = var3.getArgument(var4, var5);
      MioType0284 var7 = new MioType0284(var2);
      TradeComponent var6 = this;
      return var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
   }

   private int m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(CommandContext var1) {
      String var10001 = recoveredText$2();
      Class<String> var9 = String.class;
      String var8 = var10001;
      CommandContext<?> var7 = var1;
      String var2 = var7.getArgument(var8, var9);
      var10001 = recoveredText$3();
      Class<Item> var12 = Item.class;
      String var11 = var10001;
      CommandContext<?> var10 = var1;
      Item var3 = var10.getArgument(var11, var12);
      var10001 = recoveredText$4();
      Class<Item> var15 = Item.class;
      String var14 = var10001;
      CommandContext<?> var13 = var1;
      Item var4 = var13.getArgument(var14, var15);

      int var5;
      try {
         var10001 = recoveredText$5();
         Class<Integer> var18 = Integer.class;
         String var17 = var10001;
         CommandContext<?> var16 = var1;
         Integer var19 = var16.getArgument(var17, var18);
         var5 = var19;
      } catch (IllegalArgumentException var27) {
         var5 = 64;
      }

      MioType1625 var6 = new MioType1625(var2, var3, var4, var5, new ArrayList());
      short var10000 = 12545;
      MioType1625 var21 = var6;
      MioType1525 var20 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
      var20.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var21);
      String var28 = recoveredText$13();
      Object[] var23 = new Object[]{var2};
      String var22 = var28;
      String var24 = var22.formatted(var23);
      MutableText var29 = Text.literal(var24);
      MessageSignatureData var26 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var25 = var29;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var25, var26);
      return 1;
   }

   private int m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1625> var5 = MioType1625.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      MioType1625 var2 = var3.getArgument(var4, var5);
      short var10000 = 12558;
      MioType1625 var7 = var2;
      MioType1525 var6 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
      var6.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7);
      String var14 = recoveredText$14();
      Object[] var16 = new Object[1];
      MioType1625 var8 = var2;
      var16[0] = var8.a();
      Object[] var10 = var16;
      String var9 = var14;
      String var11 = var9.formatted(var10);
      MutableText var15 = Text.literal(var11);
      MessageSignatureData var13 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var12 = var15;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var12, var13);
      return 1;
   }

   private int m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1625> var5 = MioType1625.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      MioType1625 var2 = var3.getArgument(var4, var5);
      short var10000 = 12574;
      MioType1625 var6 = var2;
      List var7 = var6.e();
      var7.clear();
      String var14 = recoveredText$15();
      Object[] var16 = new Object[1];
      MioType1625 var8 = var2;
      var16[0] = var8.a();
      Object[] var10 = var16;
      String var9 = var14;
      String var11 = var9.formatted(var10);
      MutableText var15 = Text.literal(var11);
      MessageSignatureData var13 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var12 = var15;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var12, var13);
      return 1;
   }

   private int m$$tn53MVl2LS6AEj4ZxUds7nAxLeC3Hczip1QY3KWoXeJR8J1XMKHCmNhe5thf5ciZpN62XLFKT9xXqUDMltvIlvkQFFOxHYOIq(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1625> var7 = MioType1625.class;
      String var6 = var10001;
      CommandContext<?> var5 = var1;
      MioType1625 var2 = var5.getArgument(var6, var7);
      var10001 = recoveredText$10();
      Class<String> var10 = String.class;
      String var9 = var10001;
      CommandContext<?> var8 = var1;
      String var3 = var8.getArgument(var9, var10);
      var10001 = recoveredText$11();
      Class<Integer> var13 = Integer.class;
      String var12 = var10001;
      CommandContext<?> var11 = var1;
      Integer var14 = var11.getArgument(var12, var13);
      int var4 = var14;
      short var10000 = 12550;
      MioType1625 var15 = var2;
      List var29 = var15.e();
      MioType1021 var17 = new MioType1021(var3, var4);
      List var16 = var29;
      var16.add(var17);
      String var25 = recoveredText$16();
      Object[] var30 = new Object[]{var3, null, null};
      int var18 = var4;
      var30[1] = var18;
      MioType1625 var19 = var2;
      var30[2] = var19.a();
      Object[] var21 = var30;
      String var20 = var25;
      String var22 = var20.formatted(var21);
      MutableText var26 = Text.literal(var22);
      MessageSignatureData var24 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var23 = var26;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var23, var24);
      return 1;
   }

   private int m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(CommandContext var1) {
      MioType1525 var4 = MioClient.m$$DmOqBvlnx26EAWqyhF4YVm7kTkuKdMMGRUVbAKy63dc02KVe01pXVoYnQkPwsolnpVer0ylAVsjrnezCj1cxgMAA3GN5uB9UG;
      List var5 = (List)var4.getRegistry();
      Stream var10000 = var5.stream();
      Function<MioType1625, Text> lambdaLocal7 = this::m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM;
      Stream var6 = var10000;
      Stream var8 = var6.map(lambdaLocal7);
      List var2 = var8.toList();
      List var9 = var2;
      if (var9.isEmpty()) {
         String var10 = recoveredText$17();
         MutableText var22 = Text.literal(var10);
         byte var12 = -1;
         MutableText var11 = var22;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11, var12);
         return 1;
      } else {
         MutableText var3 = Text.empty();
         String var14 = recoveredText$18();
         MutableText var13 = var3;
         var13.append(var14);
         String var15 = recoveredText$19();
         MutableText var17 = Text.literal(var15);
         List var16 = var2;
         Text var19 = Texts.join(var16, (Text)var17);
         MutableText var18 = var3;
         var18.append(var19);
         byte var21 = -1;
         MutableText var20 = var3;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var20, var21);
         return 1;
      }
   }

   private Text m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1625 var1) {
      int var6 = -1547762605;
      String var10000 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var6);
      MioType1625 var7 = var1;
      String var2 = new MioType1511()
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7.a())
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$20());
      MioType1625 var8 = var1;
      String var9 = var8.a();
      MutableText var3 = Text.literal(var9);
      String var10 = recoveredText$21();
      ShowText var4 = new ShowText(Text.literal(var10));
      RunCommand var5 = new RunCommand(var2);
      UnaryOperator<Style> lambdaLocal12 = var2x -> {
         HoverEvent var4x = var4;
         Style var3x = var2x;
         Style var10000x = var3x.withHoverEvent(var4x);
         ClickEvent var6x = var5;
         Style var5x = var10000x;
         return var5x.withClickEvent(var6x);
      };
      MutableText var11 = var3;
      var11.styled(lambdaLocal12);
      return var3;
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "trade";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "new";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "from";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "to";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "max_price";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "edit";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "enchant";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "enchantment";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "lvl";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Trade %s has been created";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Trade %s has been deleted";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Trade %s enchants has been cleared";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Added enchantment %s with level %d to %s trade";
   }

   // $VF: synthetic method
   private static String recoveredText$17() {
      return "You don't have any trades yet.";
   }

   // $VF: synthetic method
   private static String recoveredText$18() {
      return "Trades list: ";
   }

   // $VF: synthetic method
   private static String recoveredText$19() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$20() {
      return "\u0001trade edit \u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$21() {
      return "Click to edit";
   }
}
