package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class BindComponent extends MioType0758 {
   private Module m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3;

   public BindComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$1();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$2();
      MioType1490 var4 = new MioType1490();
      String var3 = var10002;
      RequiredArgumentBuilder var40 = MioType0758.argument(var3, var4);
      String var10003 = recoveredText$3();
      MioType1190 var6 = new MioType1190();
      String var5 = var10003;
      RequiredArgumentBuilder var45 = MioType0758.argument(var5, var6);
      Command var8 = var1x -> {
         String var10001x = recoveredText$2();
         Class<Module> var6x = Module.class;
         String var5x = var10001x;
         CommandContext<?> var4x = var1x;
         Module var2x = var4x.getArgument(var5x, var6x);
         var10001x = recoveredText$3();
         Class<Keybind> var9x = Keybind.class;
         String var8x = var10001x;
         CommandContext<?> var7x = var1x;
         Keybind var3x = var7x.getArgument(var8x, var9x);
         Keybind var12x = var3x;
         Module var11x = var2x;
         BindComponent var10x = this;
         var10x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11x, var12x);
         return 1;
      };
      RequiredArgumentBuilder var7 = var45;
      ArgumentBuilder var10 = var7.executes(var8);
      RequiredArgumentBuilder var9 = var40;
      RequiredArgumentBuilder var41 = (RequiredArgumentBuilder)var9.then(var10);
      Command var12 = var1x -> {
         String var2x = recoveredText$11();
         MutableText var10000x = Text.literal(var2x);
         MessageSignatureData var4x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var3x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var3x, var4x);
         String var10002x = recoveredText$2();
         Class<Module> var7x = Module.class;
         String var6x = var10002x;
         CommandContext<?> var5x = var1x;
         this.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3 = var5x.getArgument(var6x, var7x);
         MioType0530 var10x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var9x = () -> {
            BindComponent var2xx = this;
            MioType0280 var1xx = MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
            var1xx.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2xx);
         };
         MioType0530 var8x = var10x;
         var8x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9x);
         return 1;
      };
      RequiredArgumentBuilder var11 = var41;
      ArgumentBuilder var14 = var11.executes(var12);
      LiteralArgumentBuilder var13 = var10001;
      ArgumentBuilder var16 = var13.then(var14);
      LiteralArgumentBuilder var15 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var15.then(var16);
      String var17 = recoveredText$4();
      var10001 = MioType0758.literal(var17);
      var10002 = recoveredText$2();
      MioType1490 var19 = new MioType1490();
      String var18 = var10002;
      RequiredArgumentBuilder var43 = MioType0758.argument(var18, var19);
      Command var21 = var1x -> {
         String var10001x = recoveredText$2();
         Class<Module> var5x = Module.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         Module var2x = var3x.getArgument(var4x, var5x);
         short var10000x = -2861;
         Function<Keybind, Keybind> var10002x = var0 -> {
            byte var2xx = -1;
            Keybind var1xx = var0;
            return var1xx.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2xx);
         };
         int var8x = -1386210521;
         Function<Keybind, Keybind> lambdaLocal7 = var10002x;
         Module var6x = var2x;
         var6x.modifyKeybind(lambdaLocal7, var8x);
         String var9x = recoveredText$7();
         MutableText var20x = Text.literal(var9x);
         Module var10x = var2x;
         String var23x = var10x.getName();
         int var13x = 748611929;
         String var12x = var23x;
         BindComponent var11x = this;
         MutableText var15x = var11x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12x, var13x);
         MutableText var14x = var20x;
         MutableText var21x = var14x.append((Text)var15x);
         String var17x = recoveredText$10();
         MutableText var16x = var21x;
         MutableText var22x = var16x.append(var17x);
         MessageSignatureData var19x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var18x = var22x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18x, var19x);
         return 1;
      };
      RequiredArgumentBuilder var20 = var43;
      ArgumentBuilder var23 = var20.executes(var21);
      LiteralArgumentBuilder var22 = var10001;
      var10001 = (LiteralArgumentBuilder)var22.then(var23);
      String var24 = recoveredText$5();
      LiteralArgumentBuilder var44 = MioType0758.literal(var24);
      Command var26 = var0 -> {
         ModuleManager var3x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var4x = (List)var3x.getRegistry();
         Iterator var1x = var4x.iterator();

         while (true) {
            Iterator var5x = var1x;
            if (!var5x.hasNext()) {
               String var10x = recoveredText$9();
               MutableText var10000x = Text.literal(var10x);
               MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
               MutableText var11x = var10000x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
               return 1;
            }

            Iterator var6x = var1x;
            Module var2x = (Module)var6x.next();
            Function<Keybind, Keybind> var10001x = var0x -> {
               byte var2xx = -1;
               Keybind var1xx = var0x;
               return var1xx.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2xx);
            };
            int var9x = -1386210521;
            Function<Keybind, Keybind> lambdaLocal8 = var10001x;
            Module var7x = var2x;
            var7x.modifyKeybind(lambdaLocal8, var9x);
         }
      };
      LiteralArgumentBuilder var25 = var44;
      ArgumentBuilder var28 = var25.executes(var26);
      LiteralArgumentBuilder var27 = var10001;
      ArgumentBuilder var30 = var27.then(var28);
      LiteralArgumentBuilder var29 = var10000;
      var10000 = (LiteralArgumentBuilder)var29.then(var30);
      String var31 = recoveredText$6();
      var10001 = MioType0758.literal(var31);
      Command var33 = var0 -> {
         PresetComponent.m$$SYQpIgXiifEgPMRGw4c09y8EwDL32PPqsacLg3dGmNEbj9Il4LAQYo21Wzc0peaSWi0wJ2EdZoVyN2V6aoVmu1SZPhkBjQCmI();
         return 1;
      };
      LiteralArgumentBuilder var32 = var10001;
      ArgumentBuilder var35 = var32.executes(var33);
      LiteralArgumentBuilder var34 = var10000;
      var34.then(var35);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1009 var1) {
      MioType1009 var3 = var1;
      int var10002 = var3.m$$8bQKA5It4UctDUlrWqVL8QtYMPwg4qRTybN0DcsJZph2PArR2vSygRgSFFEpqjCHoQsEsDK5ltEzzMUr0SzHVN7zhCgzNIyKR();
      Module var4 = this.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3;
      Keybind var10003 = var4.getKeybind();
      int var6 = -789644938;
      Keybind var5 = var10003;
      Keybind.MioEnum1293 var13 = var5.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var6);
      MioType1009 var7 = var1;
      Keybind var2 = new Keybind(var10002, var13, var7.m$$ho5odzwcjYWHGhAoqmdAhe5oQ639MGfArysesHJEqwJIR1ycyfMJfS3FEzLqavXiYFCIi14mgl6QatprqoFBwxoCxepAMMa5G());
      Keybind var10 = var2;
      Module var9 = this.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3;
      BindComponent var8 = this;
      var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
      this.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3 = null;
      BindComponent var12 = this;
      MioType0280 var11 = MioContract1416.m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var11.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var12);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Module var1, Keybind var2) {
      short var10000 = -2860;
      Function<Keybind, Keybind> var10002 = var1x -> {
         int var3x = -1423410056;
         Keybind var2x = var2;
         int var5x = var2x.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var3x);
         Keybind var4x = var1x;
         Keybind var10000x = var4x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var5x);
         int var7x = -235941614;
         Keybind var6x = var2;
         boolean var10001 = var6x.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var7x);
         int var10x = -60701936;
         boolean var9x = var10001;
         Keybind var8x = var10000x;
         return var8x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9x, var10x);
      };
      int var5 = -1386210521;
      Function<Keybind, Keybind> lambdaLocal4 = var10002;
      Module var3 = var1;
      var3.modifyKeybind(lambdaLocal4, var5);
      String var6 = recoveredText$7();
      MutableText var28 = Text.literal(var6);
      Module var7 = var1;
      String var32 = var7.getName();
      int var10 = 748611929;
      String var9 = var32;
      BindComponent var8 = this;
      MutableText var12 = var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, var10);
      MutableText var11 = var28;
      MutableText var29 = var11.append((Text)var12);
      String var14 = recoveredText$8();
      MutableText var13 = var29;
      MutableText var30 = var13.append(var14);
      int var16 = -1423410056;
      Keybind var15 = var2;
      int var33 = var15.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var16);
      int var18 = -235941614;
      Keybind var17 = var2;
      boolean var20 = var17.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var18);
      int var19 = var33;
      String var34 = MioType1213.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var19, var20);
      int var23 = 748611929;
      String var22 = var34;
      BindComponent var21 = this;
      MutableText var25 = var21.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var22, var23);
      MutableText var24 = var30;
      MutableText var31 = var24.append((Text)var25);
      MessageSignatureData var27 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
      MutableText var26 = var31;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26, var27);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "bind";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "set";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "module";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "key";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "clear";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "all";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "list";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "Bind for ";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return " has been set to ";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Bind for all modules has been reset";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return " has been reset";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Press a key";
   }
}
