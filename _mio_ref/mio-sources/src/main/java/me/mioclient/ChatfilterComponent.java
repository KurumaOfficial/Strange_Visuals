package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class ChatfilterComponent extends MioType0758 {
   public ChatfilterComponent() {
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
      RequiredArgumentBuilder var33 = MioType0758.argument(var4, var5);
      String var10003 = recoveredText$3();
      StringArgumentType var7 = StringArgumentType.greedyString();
      String var6 = var10003;
      RequiredArgumentBuilder var36 = MioType0758.argument(var6, var7);
      Command var9 = var0 -> {
         String var10001x = recoveredText$2();
         Class<String> var5x = String.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         String var1x = var3x.getArgument(var4x, var5x);
         var10001x = recoveredText$3();
         Class<String> var8x = String.class;
         String var7x = var10001x;
         CommandContext<?> var6x = var0;
         String var2x = var6x.getArgument(var7x, var8x);
         int var11x = -557319944;
         String var10x = var1x;
         MioType1451 var9x = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
         if (var9x.m$$eAJUY5JOplAfYZ4ihjw0LFo38J5EZy6bVSYJnxQ9buw0KKe37i2r6DTduAZSw3VaQiHk5PumEJWYlwZfwr5sD9V0WRzTnPBZ8(var10x, var11x)) {
            String var10000x = recoveredText$8();
            Object[] var13x = new Object[]{var1x};
            String var12x = var10000x;
            String var14x = var12x.formatted(var13x);
            Text var31x = Text.of(var14x);
            int var16x = -627233106;
            int var15x = -3469856;
            MessageSignatureData var35x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var15x, var16x
            );
            MioType0941.MioEnum0942 var19x = MioType0941.MioEnum0942.MID;
            MessageSignatureData var18x = var35x;
            Text var17x = var31x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17x, var18x, var19x);
         } else {
            int var23x = -1910496538;
            String var22x = var2x;
            String var21x = var1x;
            MioType1451 var20x = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
            var20x.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var21x, var22x, var23x);
            String var32x = recoveredText$9();
            Object[] var25x = new Object[]{var1x};
            String var24x = var32x;
            String var26x = var24x.formatted(var25x);
            Text var33x = Text.of(var26x);
            int var28x = -627233106;
            int var27x = -3469857;
            MessageSignatureData var30x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var27x, var28x
            );
            Text var29x = var33x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29x, var30x);
         }

         return 1;
      };
      RequiredArgumentBuilder var8 = var36;
      ArgumentBuilder var11 = var8.executes(var9);
      RequiredArgumentBuilder var10 = var33;
      ArgumentBuilder var13 = var10.then(var11);
      LiteralArgumentBuilder var12 = var10001;
      ArgumentBuilder var15 = var12.then(var13);
      LiteralArgumentBuilder var14 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var14.then(var15);
      String var16 = recoveredText$4();
      var10001 = MioType0758.literal(var16);
      var10002 = recoveredText$2();
      MioType0967 var18 = new MioType0967();
      String var17 = var10002;
      RequiredArgumentBuilder var35 = MioType0758.argument(var17, var18);
      Command var20 = var0 -> {
         String var10001x = recoveredText$2();
         Class<MioType0248> var4x = MioType0248.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         MioType0248 var1x = var2x.getArgument(var3x, var4x);
         short var10000x = 13455;
         MioType0248 var6x = var1x;
         MioType1451 var5x = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
         var5x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x);
         String var15x = recoveredText$7();
         Object[] var17x = new Object[1];
         MioType0248 var7x = var1x;
         var17x[0] = var7x.a();
         Object[] var9x = var17x;
         String var8x = var15x;
         String var10x = var8x.formatted(var9x);
         Text var16x = Text.of(var10x);
         int var12x = -627233106;
         int var11x = -3469858;
         MessageSignatureData var14x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var11x, var12x
         );
         Text var13x = var16x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13x, var14x);
         return 1;
      };
      RequiredArgumentBuilder var19 = var35;
      ArgumentBuilder var22 = var19.executes(var20);
      LiteralArgumentBuilder var21 = var10001;
      ArgumentBuilder var24 = var21.then(var22);
      LiteralArgumentBuilder var23 = var10000;
      var10000 = (LiteralArgumentBuilder)var23.then(var24);
      String var25 = recoveredText$5();
      var10001 = MioType0758.literal(var25);
      Command var27 = var0 -> {
         String var10000x = recoveredText$6();
         Object[] var10001x = new Object[1];
         int var6x = -806358491;
         MioType1451 var5x = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
         int var7x = var5x.m$$N2tp3BBHUIFCO7WMYmipoKeCCnUMi9o56r9iV4GRhlu5sqxxH9P8qhZ6NveMB7bjLh3mDQTn3mohMNDhIh9AxtXLMvvLAyMWc(var6x);
         var10001x[0] = var7x;
         Object[] var9x = var10001x;
         String var8x = var10000x;
         String var10x = var8x.formatted(var9x);
         Text var25x = Text.of(var10x);
         int var12x = -627233106;
         int var11x = -3569855;
         MessageSignatureData var14x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var11x, var12x
         );
         Text var13x = var25x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13x, var14x);
         int var1x = -3469852;
         int var16x = -815959035;
         MioType1451 var15x = MioClient.m$$EIE8tGAidvp80PSI1iHW84Ve00wNinTwpagVGBvTQ7TTRZmvkNQUOi7JRP9xKArPamc0d8bfzdzVvHDrX40T50dCkkWNklE1j;
         List var2x = var15x.m$$mExr5CCSuV9GwHYCqplWcCT1QTHk3ou8xgHjXjxCiNrUEZlDIqYr94Jm3wxNPPQUjYQfL1g6PrYSAjaDKoLB1CbQ7w7fBBdjL(var16x);
         List var17x = var2x;
         Iterator var3x = var17x.iterator();

         while (true) {
            Iterator var18x = var3x;
            if (!var18x.hasNext()) {
               return 1;
            }

            Iterator var19x = var3x;
            String var4x = (String)var19x.next();
            String var20x = var4x;
            Text var26x = Text.of(var20x);
            var1x++;
            int var22x = -627233106;
            int var21x = var1x;
            MessageSignatureData var24x = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
               var21x, var22x
            );
            Text var23x = var26x;
            MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23x, var24x);
         }
      };
      LiteralArgumentBuilder var26 = var10001;
      ArgumentBuilder var29 = var26.executes(var27);
      LiteralArgumentBuilder var28 = var10000;
      var28.then(var29);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "chatfilter";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "add";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "id";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "filter";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "%d chat filter(s)";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Chat filter \"%s\" has been removed.";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Chat filter \"%s\" already exists.";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Chat filter \"%s\" has been added.";
   }
}
