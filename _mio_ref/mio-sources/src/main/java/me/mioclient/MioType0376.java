package me.mioclient;

import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public class MioType0376 extends ConfirmScreen {
   public MioType0376(Runnable var1) {
      super(new MioType0376.MioType0377(var1), Text.literal(recoveredText$0()), Text.literal(recoveredText$1()));
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Confirm Disconnect";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Are you sure that you want to disconnect?";
   }

   private record MioType0377(Runnable a) implements BooleanConsumer, MioContract1416 {
      @Override
      public void accept(boolean var1) {
         Object var3 = null;
         MinecraftClient var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
         var2.setScreen((Screen)var3);
         if (var1) {
            Runnable var4 = this.a;
            var4.run();
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
