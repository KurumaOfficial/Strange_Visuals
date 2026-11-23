package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class DrawnComponent extends MioType0758 {
   public DrawnComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      MioType1490 var3 = new MioType1490();
      String var2 = var10001;
      RequiredArgumentBuilder var27 = MioType0758.argument(var2, var3);
      Command var5 = var0 -> {
         String var10001x = recoveredText$1();
         Class<Module> var4x = Module.class;
         String var3x = var10001x;
         CommandContext<?> var2x = var0;
         Module var1x = var2x.getArgument(var3x, var4x);
         Module var5x = var1x;
         boolean var15x = !var5x.isDrawn();
         int var8x = 11325847;
         boolean var7x = var15x;
         Module var6x = var1x;
         var6x.setDrawn(var7x, var8x);
         Module var9x = var1x;
         String var10000 = var9x.getName();
         Module var10x = var1x;
         String var11x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10x.isDrawn())
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10000)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
         MutableText var14x = Text.literal(var11x);
         MessageSignatureData var13x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var12x = var14x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var12x, var13x);
         return 1;
      };
      RequiredArgumentBuilder var4 = var27;
      ArgumentBuilder var7 = var4.executes(var5);
      LiteralArgumentBuilder var6 = var1;
      var6.then(var7);
      String var8 = recoveredText$2();
      LiteralArgumentBuilder var28 = MioType0758.literal(var8);
      String var10002 = recoveredText$3();
      BoolArgumentType var10 = BoolArgumentType.bool();
      String var9 = var10002;
      RequiredArgumentBuilder var31 = MioType0758.argument(var9, var10);
      Command var12 = var0 -> {
         String var10001x = recoveredText$3();
         Class<Boolean> var6x = Boolean.class;
         String var5x = var10001x;
         CommandContext<?> var4x = var0;
         Boolean var7x = var4x.getArgument(var5x, var6x);
         boolean var1x = var7x;
         ModuleManager var8x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var9x = (List)var8x.getRegistry();
         Iterator var2x = var9x.iterator();

         while (true) {
            Iterator var10x = var2x;
            if (!var10x.hasNext()) {
               String var15x = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1x)
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
               MutableText var10000 = Text.literal(var15x);
               MessageSignatureData var17x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var16x = var10000;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var16x, var17x);
               return 1;
            }

            Iterator var11x = var2x;
            Module var3x = (Module)var11x.next();
            int var14x = 11325847;
            boolean var13x = var1x;
            Module var12x = var3x;
            var12x.setDrawn(var13x, var14x);
         }
      };
      RequiredArgumentBuilder var11 = var31;
      ArgumentBuilder var14 = var11.executes(var12);
      LiteralArgumentBuilder var13 = var28;
      ArgumentBuilder var16 = var13.then(var14);
      LiteralArgumentBuilder var15 = var1;
      var15.then(var16);
      var10001 = recoveredText$4();
      MioType1228 var18 = new MioType1228(MioEnum1311.class, recoveredText$5());
      String var17 = var10001;
      RequiredArgumentBuilder var30 = MioType0758.argument(var17, var18);
      var10002 = recoveredText$3();
      BoolArgumentType var20 = BoolArgumentType.bool();
      String var19 = var10002;
      RequiredArgumentBuilder var33 = MioType0758.argument(var19, var20);
      Command var22 = var0 -> {
         String var10001x = recoveredText$4();
         Class<MioEnum1311> var7x = MioEnum1311.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var0;
         MioEnum1311 var1x = var5x.getArgument(var6x, var7x);
         var10001x = recoveredText$3();
         Class<Boolean> var10x = Boolean.class;
         String var9x = var10001x;
         CommandContext<?> var8x = var0;
         Boolean var11x = var8x.getArgument(var9x, var10x);
         boolean var2x = var11x;
         ModuleManager var12x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var13x = (List)var12x.getRegistry();
         Iterator var3x = var13x.iterator();

         while (true) {
            Iterator var14x = var3x;
            if (!var14x.hasNext()) {
               String var10000 = recoveredText$6();
               Object[] var31x = new Object[2];
               MioEnum1311 var21x = var1x;
               var31x[0] = var21x.getName();
               boolean var22x = var2x;
               var31x[1] = var22x;
               Object[] var24x = var31x;
               String var23x = var10000;
               String var28x = var23x.formatted(var24x);
               String var25x = var28x;
               MutableText var29x = Text.literal(var25x);
               MessageSignatureData var27x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var26x = var29x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26x, var27x);
               return 1;
            }

            Iterator var15x = var3x;
            Module var4x = (Module)var15x.next();
            int var17x = -595181626;
            Module var16x = var4x;
            if (var1x == var16x.getCategory(var17x)) {
               int var20x = 11325847;
               boolean var19x = var2x;
               Module var18x = var4x;
               var18x.setDrawn(var19x, var20x);
            }
         }
      };
      RequiredArgumentBuilder var21 = var33;
      ArgumentBuilder var24 = var21.executes(var22);
      RequiredArgumentBuilder var23 = var30;
      ArgumentBuilder var26 = var23.then(var24);
      LiteralArgumentBuilder var25 = var1;
      var25.then(var26);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "drawn";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "module";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "all";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "state";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "category";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Category";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Drawing for all %s modules has been set to %b.";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Drawing for all modules has been set to \u0001.";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "Drawing for \u0001 has been set to \u0001.";
   }
}
