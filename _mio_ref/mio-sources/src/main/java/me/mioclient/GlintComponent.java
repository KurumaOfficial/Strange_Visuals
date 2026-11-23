package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Set;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class GlintComponent extends MioType0758 {
   public GlintComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$0();
      MioType1228 var3 = new MioType1228(MioType1140.MioEnum1141.class, recoveredText$1());
      String var2 = var10001;
      RequiredArgumentBuilder var19 = MioType0758.argument(var2, var3);
      String var4 = recoveredText$2();
      LiteralArgumentBuilder var10002 = MioType0758.literal(var4);
      Command var6 = this::m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6;
      LiteralArgumentBuilder var5 = var10002;
      ArgumentBuilder var8 = var5.executes(var6);
      RequiredArgumentBuilder var7 = var19;
      RequiredArgumentBuilder var20 = (RequiredArgumentBuilder)var7.then(var8);
      String var21 = recoveredText$3();
      int var10 = -415048510;
      DefaultedRegistry var9 = Registries.ITEM;
      ArgumentType var12 = MioType1484.registry((Registry)var9, var10);
      String var11 = var21;
      RequiredArgumentBuilder var22 = MioType0758.argument(var11, var12);
      Command var14 = this::m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k;
      RequiredArgumentBuilder var13 = var22;
      ArgumentBuilder var16 = var13.executes(var14);
      RequiredArgumentBuilder var15 = var20;
      ArgumentBuilder var18 = var15.then(var16);
      LiteralArgumentBuilder var17 = var1;
      var17.then(var18);
   }

   private int m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1140.MioEnum1141> var5 = MioType1140.MioEnum1141.class;
      String var4 = var10001;
      CommandContext<?> var3 = var1;
      MioType1140.MioEnum1141 var2 = var3.getArgument(var4, var5);
      short var10000 = 15613;
      MioType1140.MioEnum1141 var7 = var2;
      MioType1140 var6 = MioClient.m$$9F9WOjQoJ18cgOgbhGqOMsQn5XJ4umCz0rmHvjlML1lclP3BUzHUeHr26QTVYY8Yh2G92Kncmbr76TnK7WTiDwMjy7lxCVtqq;
      MioType1310 var8 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      Set var9 = (Set)var8.getValue();
      var9.clear();
      String var10 = recoveredText$4();
      MutableText var21 = Text.literal(var10);
      MioType1140.MioEnum1141 var11 = var2;
      String var10002 = var11.getName();
      int var14 = 748611929;
      String var13 = var10002;
      GlintComponent var12 = this;
      MutableText var16 = var12.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var13, var14);
      MutableText var15 = var21;
      MutableText var22 = var15.append((Text)var16);
      String var18 = recoveredText$5();
      MutableText var17 = var22;
      MutableText var23 = var17.append(var18);
      MessageSignatureData var20 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var19 = var23;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var19, var20);
      return 1;
   }

   private int m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(CommandContext var1) {
      String var10001 = recoveredText$0();
      Class<MioType1140.MioEnum1141> var7 = MioType1140.MioEnum1141.class;
      String var6 = var10001;
      CommandContext<?> var5 = var1;
      MioType1140.MioEnum1141 var2 = var5.getArgument(var6, var7);
      var10001 = recoveredText$3();
      Class<Item> var10 = Item.class;
      String var9 = var10001;
      CommandContext<?> var8 = var1;
      Item var3 = var8.getArgument(var9, var10);
      Item var11 = var3;
      ItemStack var12 = var11.getDefaultStack();
      Text var13 = var12.getName();
      String var4 = var13.getString();
      MioType1140.MioEnum1141 var16 = var2;
      Item var15 = var3;
      MioType1140 var14 = MioClient.m$$9F9WOjQoJ18cgOgbhGqOMsQn5XJ4umCz0rmHvjlML1lclP3BUzHUeHr26QTVYY8Yh2G92Kncmbr76TnK7WTiDwMjy7lxCVtqq;
      if (var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16)) {
         String var17 = recoveredText$6();
         MutableText var10000 = Text.literal(var17);
         int var20 = 748611929;
         String var19 = var4;
         GlintComponent var18 = this;
         MutableText var22 = var18.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var19, var20);
         MutableText var21 = var10000;
         var10000 = var21.append((Text)var22);
         String var24 = recoveredText$7();
         MutableText var23 = var10000;
         var10000 = var23.append(var24);
         MioType1140.MioEnum1141 var25 = var2;
         String var10002 = var25.getName();
         int var28 = 748611929;
         String var27 = var10002;
         GlintComponent var26 = this;
         MutableText var30 = var26.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var27, var28);
         MutableText var29 = var10000;
         var10000 = var29.append((Text)var30);
         String var32 = "\"";
         MutableText var31 = var10000;
         var10000 = var31.append(var32);
         MessageSignatureData var34 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var33 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var33, var34);
      } else {
         String var35 = recoveredText$8();
         MutableText var57 = Text.literal(var35);
         int var38 = 748611929;
         String var37 = var4;
         GlintComponent var36 = this;
         MutableText var40 = var36.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var37, var38);
         MutableText var39 = var57;
         var57 = var39.append((Text)var40);
         String var42 = recoveredText$9();
         MutableText var41 = var57;
         var57 = var41.append(var42);
         MioType1140.MioEnum1141 var43 = var2;
         String var63 = var43.getName();
         int var46 = 748611929;
         String var45 = var63;
         GlintComponent var44 = this;
         MutableText var48 = var44.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var45, var46);
         MutableText var47 = var57;
         var57 = var47.append((Text)var48);
         String var50 = "\"";
         MutableText var49 = var57;
         var57 = var49.append(var50);
         MessageSignatureData var52 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var51 = var57;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var51, var52);
      }

      return 1;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "glint";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Glint";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "item";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Glint list \"";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "\" has been cleared";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Added ";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return " to glint list \"";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Removed ";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return " from glint list \"";
   }
}
