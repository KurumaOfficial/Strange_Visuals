package me.mioclient;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import me.mioclient.mixin.MioContract1926;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import org.lwjgl.glfw.GLFW;

public class MioType1186 extends ConfirmScreen {
   public MioType1186() {
      super(new MioType1186.MioType1187(), Text.literal(recoveredText$0()), Text.literal(recoveredText$1()));
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Confirm Game Close";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Are you sure that you want to close minecraft?";
   }

   private static final class MioType1187 implements BooleanConsumer, MioContract1416 {
      @Override
      public void accept(boolean var1) {
         if (!((MioContract1926)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh).mio$isDisconnecting()) {
            Object var3 = null;
            MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            var2.setScreen((Screen)var3);
         }

         if (var1) {
            MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            var4.stop();
         } else {
            MinecraftClient var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Window var6 = var5.getWindow();
            long var10000 = var6.getHandle();
            boolean var9 = false;
            long var7 = var10000;
            GLFW.glfwSetWindowShouldClose(var7, var9);
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
