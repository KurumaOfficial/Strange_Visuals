package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class AliasComponent extends MioType0758 {
   public AliasComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      AliasComponent.MioEnum0507 var3 = AliasComponent.MioEnum0507.MODULE;
      AliasComponent var2 = this;
      ArgumentBuilder var5 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
      LiteralArgumentBuilder var4 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var4.then(var5);
      AliasComponent.MioEnum0507 var7 = AliasComponent.MioEnum0507.PLAYER;
      AliasComponent var6 = this;
      ArgumentBuilder var9 = var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      LiteralArgumentBuilder var8 = var10000;
      var8.then(var9);
   }

   private ArgumentBuilder m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(AliasComponent.MioEnum0507 var1) {
      AliasComponent.MioEnum0507 var2 = var1;
      String var3 = var2.name();
      String var4 = var3.toLowerCase();
      LiteralArgumentBuilder var10000 = MioType0758.literal(var4);
      String var5 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var5);
      String var10002 = recoveredText$2();
      ArgumentType var7 = var1.m$$n3q04O1udwKHkxGrNwuvHbFZjdLEncoUWNfJjlzvLFcDgP0meCRYKpR2TELv6uYtc4MstjOnTC4ucQBDQPlDrW764sS2jW6Vn;
      String var6 = var10002;
      RequiredArgumentBuilder var30 = MioType0758.argument(var6, var7);
      String var10003 = recoveredText$0();
      int var8 = -931208301;
      MioType0278 var10 = MioType0278.fancyString(var8);
      String var9 = var10003;
      RequiredArgumentBuilder var33 = MioType0758.argument(var9, var10);
      Command var12 = var2x -> {
         String var10001x = recoveredText$0();
         Class<String> var8x = String.class;
         String var7x = var10001x;
         CommandContext<?> var6x = var2x;
         String var3x = var6x.getArgument(var7x, var8x);
         String var4x;
         if (var1 == AliasComponent.MioEnum0507.MODULE) {
            var10001x = recoveredText$2();
            Class<Module> var11x = Module.class;
            String var10x = var10001x;
            CommandContext<?> var9x = var2x;
            Module var5x = var9x.getArgument(var10x, var11x);
            String var14x = var3x;
            Module var13x = var5x;
            MioType0667 var12x = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
            var12x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13x, var14x);
            Module var15x = var5x;
            var4x = var15x.getName();
         } else {
            var10001x = recoveredText$2();
            Class<String> var18x = String.class;
            String var17x = var10001x;
            CommandContext<?> var16x = var2x;
            var4x = var16x.getArgument(var17x, var18x);
            String var21x = var3x;
            String var20x = var4x;
            MioType0667 var19x = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
            var19x.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var20x, var21x);
         }

         String var22x = recoveredText$4();
         MutableText var10000x = Text.literal(var22x);
         int var25x = 748611929;
         String var24x = var4x;
         AliasComponent var23x = this;
         MutableText var27x = var23x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var24x, var25x);
         MutableText var26x = var10000x;
         var10000x = var26x.append((Text)var27x);
         String var29x = recoveredText$6();
         MutableText var28x = var10000x;
         var10000x = var28x.append(var29x);
         int var32x = 748611929;
         String var31x = var3x;
         AliasComponent var30x = this;
         MutableText var34 = var30x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var31x, var32x);
         MutableText var33x = var10000x;
         var10000x = var33x.append((Text)var34);
         String var36 = ".";
         MutableText var35 = var10000x;
         var10000x = var35.append(var36);
         MessageSignatureData var38 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var37 = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var37, var38);
         return 1;
      };
      RequiredArgumentBuilder var11 = var33;
      ArgumentBuilder var14 = var11.executes(var12);
      RequiredArgumentBuilder var13 = var30;
      ArgumentBuilder var16 = var13.then(var14);
      LiteralArgumentBuilder var15 = var10001;
      ArgumentBuilder var18 = var15.then(var16);
      LiteralArgumentBuilder var17 = var10000;
      var10000 = (LiteralArgumentBuilder)var17.then(var18);
      String var19 = recoveredText$3();
      var10001 = MioType0758.literal(var19);
      var10002 = recoveredText$2();
      ArgumentType var21 = var1.m$$n3q04O1udwKHkxGrNwuvHbFZjdLEncoUWNfJjlzvLFcDgP0meCRYKpR2TELv6uYtc4MstjOnTC4ucQBDQPlDrW764sS2jW6Vn;
      String var20 = var10002;
      RequiredArgumentBuilder var32 = MioType0758.argument(var20, var21);
      Command var23 = var2x -> {
         String var3x;
         if (var1 == AliasComponent.MioEnum0507.MODULE) {
            String var10001x = recoveredText$2();
            Class<Module> var7x = Module.class;
            String var6x = var10001x;
            CommandContext<?> var5x = var2x;
            Module var4x = var5x.getArgument(var6x, var7x);
            int var10x = 845849511;
            Module var9x = var4x;
            MioType0667 var8x = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
            var8x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9x, var10x);
            Module var11x = var4x;
            var3x = var11x.getName();
         } else {
            String var30x = recoveredText$2();
            Class<String> var14x = String.class;
            String var13x = var30x;
            CommandContext<?> var12x = var2x;
            var3x = var12x.getArgument(var13x, var14x);
            int var17x = -823126403;
            String var16x = var3x;
            MioType0667 var15x = MioClient.m$$1vXOB7U1XUJyItMYrFeUseQ2EuWtqWdySegbAkf3DYPVLNWyMsAOABMWQUZD98PcqzIzvAjmFGnTd8B0dAJ3zDTbKInaRMcSj;
            var15x.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var16x, var17x);
         }

         String var18x = recoveredText$4();
         MutableText var10000x = Text.literal(var18x);
         int var21x = 748611929;
         String var20x = var3x;
         AliasComponent var19x = this;
         MutableText var23x = var19x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var20x, var21x);
         MutableText var22x = var10000x;
         var10000x = var22x.append((Text)var23x);
         String var25x = recoveredText$5();
         MutableText var24x = var10000x;
         var10000x = var24x.append(var25x);
         MessageSignatureData var27x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var26x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26x, var27x);
         return 1;
      };
      RequiredArgumentBuilder var22 = var32;
      ArgumentBuilder var25 = var22.executes(var23);
      LiteralArgumentBuilder var24 = var10001;
      ArgumentBuilder var27 = var24.then(var25);
      LiteralArgumentBuilder var26 = var10000;
      return var26.then(var27);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "alias";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "set";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "target";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "remove";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Alias for ";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return " has been removed.";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return " has been set to ";
   }

   private enum MioEnum0507 {
      MODULE(new MioType1490()),
      PLAYER(new MioType1679());

      private final ArgumentType m$$n3q04O1udwKHkxGrNwuvHbFZjdLEncoUWNfJjlzvLFcDgP0meCRYKpR2TELv6uYtc4MstjOnTC4ucQBDQPlDrW764sS2jW6Vn;

      MioEnum0507(ArgumentType var3) {
         this.m$$n3q04O1udwKHkxGrNwuvHbFZjdLEncoUWNfJjlzvLFcDgP0meCRYKpR2TELv6uYtc4MstjOnTC4ucQBDQPlDrW764sS2jW6Vn = var3;
      }

      // $VF: synthetic method
      private static AliasComponent.MioEnum0507[] m$$lJDM9iZSyhvVbJtIROVdJLiHETFfoGDR8Q3VvpjO71yxC8srjS7jY1vRSHKQKiC4PiAldZyC8zayPaAQxZSLRpNeRKlcbewIG() {
         return new AliasComponent.MioEnum0507[]{MODULE, PLAYER};
      }
   }
}
