package me.mioclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.ShulkerBoxScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType1202 extends ShulkerBoxScreen implements MioContract1416 {
   private static boolean m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh;
   private final Screen m$$gsoxDnmzUg9wDTfGCjdIeqIkYqE3QoQLxtczMK8X79nnHCNmLYz7XiaBQYADAcpA82KTn5Z8bm6lqVNkco86GiPf8UhTmyvmR;

   public MioType1202(ShulkerBoxScreenHandler var1, PlayerInventory var2, Text var3, Screen var4) {
      super(var1, var2, var3);
      this.m$$gsoxDnmzUg9wDTfGCjdIeqIkYqE3QoQLxtczMK8X79nnHCNmLYz7XiaBQYADAcpA82KTn5Z8bm6lqVNkco86GiPf8UhTmyvmR = var4;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = true;
      super.render(var1, var2, var3, var4);
      m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh = false;
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(double var1, double var3, int var5) {
      return false;
   }

   public boolean keyPressed(KeyInput var1) {
      KeyInput var2 = var1;
      if (var2.key() == 256) {
         Screen var4 = this.m$$gsoxDnmzUg9wDTfGCjdIeqIkYqE3QoQLxtczMK8X79nnHCNmLYz7XiaBQYADAcpA82KTn5Z8bm6lqVNkco86GiPf8UhTmyvmR;
         MinecraftClient var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         var3.setScreen(var4);
         return true;
      } else {
         return super.keyPressed(var1);
      }
   }

   public static boolean m$$zQTkxwL5JbBaWu8HvCbdDPdrvsCsFuWfDDXuoamMtXrtjKHGUqUM77E2ePTHRBymL3AfRaZCCHu30vzKVivJEDOMF0j7D1sTk(int var0) {
      return m$$TOyDq8jGlw8L5lGqBYVcCpOmtVHcqUOPE5Sau0QvHgI5vNprIRDkbZhnRR4aRuTYQkoIeAr18OzT1h6XtSdEXXHQxdLf9hTQh;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
