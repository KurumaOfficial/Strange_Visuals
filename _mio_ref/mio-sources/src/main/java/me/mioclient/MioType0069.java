package me.mioclient;

import java.util.List;
import me.mioclient.mixin.MioContract1970;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.AbstractParentElement;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

class MioType0069 implements MioContract1416, AfterInit {
   private final ChestStealerModule m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f;

   MioType0069(ChestStealerModule var1) {
      this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f = var1;
   }

   @Override
   public void afterInit(MinecraftClient var1, Screen var2, int var3, int var4) {
      if (var2 instanceof GenericContainerScreen || var2 instanceof ShulkerBoxScreen) {
         ChestStealerModule var13 = this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f;
         if (var13.isToggled()) {
            MioType0042 var14 = this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f.m$$k1ZYALy2vgd6JALo9DWwbBBh8szUdGuR240kApTL6eG4wcf4cpxmlNEBoUrBltFSCWlqZFLc8zhl39UXW6N6wmuxht3uDyuSV;
            Boolean var15 = (Boolean)var14.getValue();
            if (var15) {
               Object var17 = null;
               ChestStealerModule var16 = this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f;
               var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((MioEnum1549)var17);
               int var5 = MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
               int var6 = (var2.width - ((MioContract1970)var2).getBgWidth()) / 2 - var5 - 2;
               int var7 = (var2.height - ((MioContract1970)var2).getBgHeight()) / 2;

               for (MioEnum1549 var11 : MioEnum1549.values()) {
                  MioEnum1549 var18 = var11;
                  String var19 = var18.getName();
                  Builder var12 = new Builder(Text.literal(var19), var3x -> {
                     int var5x = 1315461392;
                     ChestStealerModule var4x = this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f;
                     if (var11 == var4x.m$$vN8XWX3QSVtadEHioIxZwuxaRaHpq1BjsNKpzxDIguNLb3Qpmstnjj62jg6EeNoCjb2rczuutPlSdmC57iEsKcydVAorJXB4E(var5x)) {
                        MioType0530 var10000x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
                        Runnable var10001 = () -> {
                           Object var2xx = null;
                           Screen var1xx = var2;
                           ((AbstractParentElement)var1xx).setFocused((Element)var2xx);
                        };
                        byte var8 = 0;
                        Runnable var7x = var10001;
                        MioType0530 var6x = var10000x;
                        var6x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7x, var8);
                        Object var10 = null;
                        ChestStealerModule var9 = this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f;
                        var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((MioEnum1549)var10);
                     } else {
                        MioEnum1549 var12x = var11;
                        ChestStealerModule var11x = this.m$$EGdOR6qRRlzI2482kKgXtOq5BXajWD3Tz3WbVzuvscsk0NQ4uNOyaEEfdOStZQlrDFchrYnkqCaNumFcuBhJdlS0p27kSuN2f;
                        var11x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12x);
                     }
                  });
                  byte var24 = 15;
                  int var23 = var5;
                  int var22 = var7;
                  int var21 = var6;
                  Builder var20 = var12;
                  var20.dimensions(var21, var22, var23, var24);
                  var7 += 17;
                  Screen var25 = var2;
                  List var10000 = Screens.getButtons(var25);
                  Builder var26 = var12;
                  ButtonWidget var28 = var26.build();
                  List var27 = var10000;
                  var27.add(var28);
               }

               return;
            }
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
