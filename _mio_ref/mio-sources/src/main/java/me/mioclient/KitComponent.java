package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class KitComponent extends MioType0758 {
   public KitComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String[] var2 = new String[]{recoveredText$1(), recoveredText$2()};
      RequiredArgumentBuilder var10001 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2);
      String var10002 = recoveredText$3();
      int var3 = -931208301;
      MioType0278 var5 = MioType0278.fancyString(var3);
      String var4 = var10002;
      RequiredArgumentBuilder var49 = MioType0758.argument(var4, var5);
      Command var7 = var0 -> {
         String var10001x = recoveredText$3();
         Class<String> var4x = String.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         String var1x = var2x.getArgument(var3x, var4x);
         short var10000 = -17663;
         int var7x = -442448555;
         String var6x = var1x;
         MioType0327 var5x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         var5x.m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(var6x, var7x);
         short var18x = -16224;
         int var10x = 925213440;
         String var9x = var1x;
         MioType0327 var8x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         var8x.m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(var9x, var10x);
         String var16x = recoveredText$16();
         Object[] var12x = new Object[]{var1x};
         String var11x = var16x;
         String var13x = var11x.formatted(var12x);
         MutableText var17x = Text.literal(var13x);
         MessageSignatureData var15x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var14x = var17x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var14x, var15x);
         return 1;
      };
      RequiredArgumentBuilder var6 = var49;
      ArgumentBuilder var9 = var6.executes(var7);
      RequiredArgumentBuilder var8 = var10001;
      ArgumentBuilder var11 = var8.then(var9);
      LiteralArgumentBuilder var10 = var1;
      var10.then(var11);
      String[] var12 = new String[]{recoveredText$4(), recoveredText$5(), recoveredText$6()};
      var10001 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
      var10002 = recoveredText$0();
      MioType0453 var14 = new MioType0453();
      String var13 = var10002;
      RequiredArgumentBuilder var51 = MioType0758.argument(var13, var14);
      Command var16 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1128> var4x = MioType1128.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         MioType1128 var1x = var2x.getArgument(var3x, var4x);
         short var10000 = -17633;
         MioType0327 var5x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         List var16x = (List)var5x.getRegistry();
         Predicate<MioType1128> lambdaLocal7 = var1xx -> {
            MioType1128 var2xx = var1x;
            String var10000x = var2xx.getName();
            MioType1128 var3xx = var1xx;
            String var5xx = var3xx.getName();
            String var4xx = var10000x;
            return var4xx.equalsIgnoreCase(var5xx);
         };
         List var6x = var16x;
         var6x.removeIf(lambdaLocal7);
         String var14x = recoveredText$15();
         Object[] var17x = new Object[1];
         MioType1128 var8x = var1x;
         var17x[0] = var8x.getName();
         Object[] var10x = var17x;
         String var9x = var14x;
         String var11x = var9x.formatted(var10x);
         MutableText var15x = Text.literal(var11x);
         MessageSignatureData var13x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var12x = var15x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var12x, var13x);
         return 1;
      };
      RequiredArgumentBuilder var15 = var51;
      ArgumentBuilder var18 = var15.executes(var16);
      RequiredArgumentBuilder var17 = var10001;
      ArgumentBuilder var20 = var17.then(var18);
      LiteralArgumentBuilder var19 = var1;
      var19.then(var20);
      String var21 = recoveredText$7();
      LiteralArgumentBuilder var47 = MioType0758.literal(var21);
      var10002 = recoveredText$0();
      MioType0453 var23 = new MioType0453();
      String var22 = var10002;
      RequiredArgumentBuilder var53 = MioType0758.argument(var22, var23);
      Command var25 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1128> var4x = MioType1128.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         MioType1128 var1x = var2x.getArgument(var3x, var4x);
         short var10000 = -17645;
         MioType0327 var17x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         MioType1128 var5x = var1x;
         String var10002x = var5x.getName();
         int var8x = 925213440;
         String var7x = var10002x;
         MioType0327 var6x = var17x;
         var6x.m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(var7x, var8x);
         String var15x = recoveredText$14();
         Object[] var18x = new Object[1];
         MioType1128 var9x = var1x;
         var18x[0] = var9x.getName();
         Object[] var11x = var18x;
         String var10x = var15x;
         String var12x = var10x.formatted(var11x);
         MutableText var16x = Text.literal(var12x);
         MessageSignatureData var14x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var13x = var16x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var13x, var14x);
         return 1;
      };
      RequiredArgumentBuilder var24 = var53;
      ArgumentBuilder var27 = var24.executes(var25);
      LiteralArgumentBuilder var26 = var47;
      ArgumentBuilder var29 = var26.then(var27);
      LiteralArgumentBuilder var28 = var1;
      var28.then(var29);
      String var30 = recoveredText$8();
      LiteralArgumentBuilder var48 = MioType0758.literal(var30);
      var10002 = recoveredText$0();
      MioType0453 var32 = new MioType0453();
      String var31 = var10002;
      RequiredArgumentBuilder var55 = MioType0758.argument(var31, var32);
      String var10003 = recoveredText$3();
      int var33 = -931208301;
      MioType0278 var35 = MioType0278.fancyString(var33);
      String var34 = var10003;
      RequiredArgumentBuilder var56 = MioType0758.argument(var34, var35);
      Command var37 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1128> var7x = MioType1128.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         MioType1128 var1x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$3();
         Class<String> var10x = String.class;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         String var2x = var8x.getArgument(var9x, var10x);
         int var12x = 747664137;
         MioType0327 var11x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         boolean var3x = var11x.m$$VqkLMYxPANuqXlFEl9puS7SI2xd73fkxWdYVzd7SXuJonGle8e6wAc8RRnNsba0ajkXyS0lIDzjrQxy7rojSlRdyj30d0XUuo(var12x) == var1x;
         MioType0327 var13x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         List var10000 = (List)var13x.getRegistry();
         Predicate<MioType1128> lambdaLocal15 = var1xx -> {
            MioType1128 var2xx = var1x;
            String var10000x = var2xx.getName();
            MioType1128 var3xx = var1xx;
            String var5xx = var3xx.getName();
            String var4xx = var10000x;
            return var4xx.equalsIgnoreCase(var5xx);
         };
         List var14x = var10000;
         var14x.removeIf(lambdaLocal15);
         MioType1128 var4x = new MioType1128(var2x);
         int var17x = -968382808;
         MioType1128 var16x = var1x;
         Map var37x = var16x.m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(var17x);
         int var19x = -968382808;
         MioType1128 var18x = var4x;
         Map var20x;
         BiConsumer<Integer, MioType1128.MioType1129> lambdaLocal22 = (var20x = var18x.m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(
            var19x
         ))::put;
         Map var21x = var37x;
         var21x.forEach(lambdaLocal22);
         MioType0327 var23x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         var10000 = (List)var23x.getRegistry();
         MioType1128 var25x = var4x;
         List var24x = var10000;
         var24x.add(var25x);
         if (var3x) {
            MioType0327 var39x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
            MioType1128 var26x = var4x;
            var10001x = var26x.getName();
            int var29x = 925213440;
            String var28x = var10001x;
            MioType0327 var27x = var39x;
            var27x.m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(var28x, var29x);
         }

         String var40x = recoveredText$13();
         Object[] var45x = new Object[2];
         MioType1128 var30x = var1x;
         var45x[0] = var30x.getName();
         MioType1128 var31x = var4x;
         var45x[1] = var31x.getName();
         Object[] var33x = var45x;
         String var32x = var40x;
         String var34x = var32x.formatted(var33x);
         MutableText var41x = Text.literal(var34x);
         MessageSignatureData var36x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var35x = var41x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var35x, var36x);
         return 1;
      };
      RequiredArgumentBuilder var36 = var56;
      ArgumentBuilder var39 = var36.executes(var37);
      RequiredArgumentBuilder var38 = var55;
      ArgumentBuilder var41 = var38.then(var39);
      LiteralArgumentBuilder var40 = var48;
      ArgumentBuilder var43 = var40.then(var41);
      LiteralArgumentBuilder var42 = var1;
      var42.then(var43);
      Command var45 = var0 -> {
         int var5x = 747664137;
         MioType0327 var4x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         MioType1128 var1x = var4x.m$$VqkLMYxPANuqXlFEl9puS7SI2xd73fkxWdYVzd7SXuJonGle8e6wAc8RRnNsba0ajkXyS0lIDzjrQxy7rojSlRdyj30d0XUuo(var5x);
         String var10000;
         if (var1x == null) {
            var10000 = recoveredText$9();
         } else {
            MioType1128 var6x = var1x;
            var10000 = var6x.getName();
         }

         String var2x = var10000;
         MioType0327 var7x = MioClient.m$$js1dBJWwuPHd0JKwyoHmjVn9NZouiA3iO3C2TQzHXxD48qN6Bqd0GLuX7tXkg2LYNssNhoDoFSfPqsRYPaWrC7GmKisaBFKgl;
         List var8x = (List)var7x.getRegistry();
         Stream var28x = var8x.stream();
         Predicate<MioType1128> lambdaLocal10 = var1xx -> var1xx != var1x;
         Stream var9x = var28x;
         Stream var29x = var9x.filter(lambdaLocal10);
         Function<MioType1128, String> lambdaLocal12 = MioType1128::getName;
         Stream var11x = var29x;
         Stream var30x = var11x.map(lambdaLocal12);
         String var13x = recoveredText$10();
         Collector var15x = Collectors.joining(var13x);
         Stream var14x = var30x;
         String var3x = ((java.lang.String) (java.lang.Object) (var14x.collect(var15x)));
         var10000 = recoveredText$11();
         Object[] var17x = new Object[]{var2x};
         String var16x = var10000;
         String var18x = var16x.formatted(var17x);
         MutableText var32x = Text.literal(var18x);
         MessageSignatureData var20x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var19x = var32x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var19x, var20x);
         var10000 = recoveredText$12();
         Object[] var22x = new Object[]{var3x};
         String var21x = var10000;
         String var23x = var21x.formatted(var22x);
         MutableText var34x = Text.literal(var23x);
         int var25x = -627233106;
         byte var24x = -2;
         MessageSignatureData var27x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var24x, var25x
         );
         MutableText var26x = var34x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26x, var27x);
         return 1;
      };
      LiteralArgumentBuilder var44 = var1;
      var44.executes(var45);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "kit";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "save";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "delete";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "del";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "load";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "rename";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "None";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Kit selected: %s";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "Kits available: %s.";
   }

   // $VF: synthetic method
   private static String recoveredText$13() {
      return "Kit %s has been renamed to %s";
   }

   // $VF: synthetic method
   private static String recoveredText$14() {
      return "Kit %s has been loaded";
   }

   // $VF: synthetic method
   private static String recoveredText$15() {
      return "Kit %s has been removed";
   }

   // $VF: synthetic method
   private static String recoveredText$16() {
      return "Kit %s has been saved";
   }
}
