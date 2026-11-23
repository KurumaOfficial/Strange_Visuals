package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class PrefixComponent extends MioType0758 {
   public PrefixComponent() {
      super(recoveredText$0());
      PrefixComponent var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$0();
      int var2 = -931208301;
      MioType0278 var4 = MioType0278.fancyString(var2);
      String var3 = var10001;
      RequiredArgumentBuilder var11 = MioType0758.argument(var3, var4);
      Command var6 = var1x -> {
         String var10001x = recoveredText$0();
         Class<String> var5x = String.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         String var2x = var3x.getArgument(var4x, var5x);
         short var10000x = -26610;
         int var7x = 1028849294;
         String var6x = var2x;
         MioType1681.m$$XGRpdJ4oObUNJZTjDuozDm6tpwTMwMqUX4XO7j4fGq1mJX9hLKASOU6Xp1dyRVhGTup0RSXIBOvyPB8f8A7NnQfFQDkdWQUNB(var6x, var7x);
         String var8x = recoveredText$2();
         MutableText var17 = Text.literal(var8x);
         int var9x = -1547762605;
         String var10002 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var9x);
         int var12 = 748611929;
         String var11x = var10002;
         PrefixComponent var10x = this;
         MutableText var14 = var10x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var11x, var12);
         MutableText var13 = var17;
         MutableText var18 = var13.append((Text)var14);
         byte var16 = -1;
         MutableText var15 = var18;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var15, var16);
         return 1;
      };
      RequiredArgumentBuilder var5 = var11;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var7.then(var8);
      Command var10 = var1x -> {
         String var2x = recoveredText$1();
         MutableText var10000x = Text.literal(var2x);
         int var3x = -1547762605;
         String var10002 = MioType1681.m$$PozEFBiGKqTESvkodqjWWaDSjVcStkgq0OQ6ZpIio2RNoxx9bqJGmjaDmHNVslBwyoWOZCgzinLb50ygfG4sLdRvwn8I1zKHz(var3x);
         int var6x = 748611929;
         String var5x = var10002;
         PrefixComponent var4x = this;
         MutableText var8x = var4x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var5x, var6x);
         MutableText var7x = var10000x;
         var10000x = var7x.append((Text)var8x);
         byte var10x = -1;
         MutableText var9x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var9x, var10x);
         return 1;
      };
      LiteralArgumentBuilder var9 = var10000;
      var9.executes(var10);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "prefix";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "The current prefix is ";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Prefix set to ";
   }
}
