package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class DefaultsComponent extends MioType0758 {
   public DefaultsComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      Command var3 = var1x -> {
         BooleanConsumer var10002 = var1xx -> {
            if (var1xx) {
               ModuleManager var6x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
               List var7 = (List)var6x.getRegistry();
               Iterator var2xx = var7.iterator();

               while (true) {
                  Iterator var8 = var2xx;
                  if (!var8.hasNext()) {
                     Runnable var25 = () -> {
                        String var0 = recoveredText$3();
                        MutableText var10000 = Text.literal(var0);
                        MessageSignatureData var2xxx = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
                        MutableText var1xxx = var10000;
                        MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var1xxx, var2xxx);
                     };
                     DefaultsComponent var24 = this;
                     var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25);
                     break;
                  }

                  Iterator var9 = var2xx;
                  Module var3xx = (Module)var9.next();
                  int var11 = 2029360860;
                  Module var10 = var3xx;
                  List var12 = var10.getRegistry(var11);
                  Iterator var4x = var12.iterator();

                  while (true) {
                     Iterator var13 = var4x;
                     if (!var13.hasNext()) {
                        if (var3xx instanceof UIModule) {
                           Keybind var10001 = new Keybind(344, Keybind.MioEnum1293.TOGGLE, false);
                           int var18 = 1900125258;
                           Keybind var17 = var10001;
                           Module var16 = var3xx;
                           var16.setKeybind(var17, var18);
                        } else {
                           int var21 = 1900125258;
                           Keybind var20 = Keybind.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt;
                           Module var19 = var3xx;
                           var19.setKeybind(var20, var21);
                        }

                        if (!(var3xx instanceof FontsModule) && !(var3xx instanceof BlurModule)) {
                           boolean var23 = false;
                           Module var22 = var3xx;
                           var22.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var23);
                        }
                        break;
                     }

                     Iterator var14 = var4x;
                     MioType0042 var5x = (MioType0042)var14.next();
                     MioType0042 var15 = var5x;
                     var15.reset();
                  }
               }
            }

            Object var27 = null;
            MinecraftClient var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            var26.setScreen((Screen)var27);
         };
         String var3x = recoveredText$1();
         Text var10003 = Text.of(var3x);
         String var4 = recoveredText$2();
         ConfirmScreen var2x = new ConfirmScreen(var10002, var10003, Text.of(var4));
         Runnable var6 = () -> {
            ConfirmScreen var2xx = var2x;
            MinecraftClient var1xx = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            var1xx.setScreen((Screen)var2xx);
         };
         DefaultsComponent var5 = this;
         var5.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
         return 1;
      };
      LiteralArgumentBuilder var2 = var1;
      var2.executes(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "defaults";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Reset to defaults.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Continue?";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "All modules have been reset to defaults.";
   }
}
