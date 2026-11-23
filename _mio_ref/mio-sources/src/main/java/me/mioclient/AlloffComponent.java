package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class AlloffComponent extends MioType0758 {
   private final Set m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF = new HashSet();

   public AlloffComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      Command var3 = var1x -> {
         Set var4x = this.m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF;
         var4x.clear();
         ModuleManager var5x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var6x = (List)var5x.getRegistry();
         Iterator var2x = var6x.iterator();

         while (true) {
            Iterator var7x = var2x;
            if (!var7x.hasNext()) {
               Runnable var14 = () -> {
                  String var1xx = recoveredText$5();
                  MutableText var10000 = Text.literal(var1xx);
                  Set var2xx = this.m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF;
                  int var3xx = var2xx.size();
                  String var10002 = String.valueOf(var3xx);
                  int var6xx = 748611929;
                  String var5xx = var10002;
                  AlloffComponent var4xx = this;
                  MutableText var8xx = var4xx.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     var5xx, var6xx
                  );
                  MutableText var7xx = var10000;
                  var10000 = var7xx.append((Text)var8xx);
                  String var10x = recoveredText$4();
                  MutableText var9x = var10000;
                  var10000 = var9x.append(var10x);
                  MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  MutableText var11x = var10000;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
               };
               AlloffComponent var13 = this;
               var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14);
               return 1;
            }

            Iterator var8x = var2x;
            Module var3x = (Module)var8x.next();
            if (!(var3x instanceof MioType1768)) {
               Module var9 = var3x;
               if (var9.isToggled()) {
                  Module var10 = var3x;
                  var10.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
                  Module var12 = var3x;
                  Set var11 = this.m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF;
                  var11.add(var12);
               }
            }
         }
      };
      LiteralArgumentBuilder var2 = var1;
      var2.executes(var3);
      String[] var4 = new String[]{recoveredText$1(), recoveredText$2()};
      RequiredArgumentBuilder var10001 = MioType0758.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      Command var6 = var1x -> {
         ModuleManager var4x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         List var5x = (List)var4x.getRegistry();
         Iterator var2x = var5x.iterator();

         while (true) {
            Iterator var6x = var2x;
            if (!var6x.hasNext()) {
               Runnable var13 = () -> {
                  String var1xx = recoveredText$3();
                  MutableText var10000 = Text.literal(var1xx);
                  Set var2xx = this.m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF;
                  int var3xx = var2xx.size();
                  String var10002 = String.valueOf(var3xx);
                  int var6xx = 748611929;
                  String var5xx = var10002;
                  AlloffComponent var4xx = this;
                  MutableText var8xx = var4xx.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     var5xx, var6xx
                  );
                  MutableText var7xx = var10000;
                  var10000 = var7xx.append((Text)var8xx);
                  String var10x = recoveredText$4();
                  MutableText var9x = var10000;
                  var10000 = var9x.append(var10x);
                  MessageSignatureData var12x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                  MutableText var11x = var10000;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var11x, var12x);
               };
               AlloffComponent var12 = this;
               var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
               return 1;
            }

            Iterator var7x = var2x;
            Module var3x = (Module)var7x.next();
            if (!(var3x instanceof MioType1768)) {
               Module var9 = var3x;
               Set var8x = this.m$$jFYVDukYnIfljWaxB9WISzrT3K8NEggkpSAw4sOUUeBL2DGHHW91ltdDFGQfLsZ5bjRXMLdAmpWs9BaWVdcpHwbM3hj93AcMF;
               boolean var11 = var8x.contains(var9);
               Module var10 = var3x;
               var10.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var11);
            }
         }
      };
      RequiredArgumentBuilder var5 = var10001;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var1;
      var7.then(var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "alloff";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "restore";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "backup";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Restored ";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return " modules.";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Disabled ";
   }
}
