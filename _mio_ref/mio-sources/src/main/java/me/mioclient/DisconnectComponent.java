package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.ClientConnection;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class DisconnectComponent extends MioType0758 {
   public DisconnectComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1()};
      DisconnectComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = recoveredText$2();
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      Command var4 = var1x -> {
         DisconnectComponent var2x = this;
         if (!var2x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            int var3x = -1515139996;
            IllegalDisconnectModule.m$$yp4Fve3U9kLF2YCrA9Jidg7UIiYrMxxAJ5oUqK6DiSvxLWENxvrbrHmpPen6BaOHWryElJeyQ5e2NAlK5jwxKPVkBzyl8kLjR(var3x);
         }

         return 1;
      };
      LiteralArgumentBuilder var3 = var10001;
      ArgumentBuilder var6 = var3.executes(var4);
      LiteralArgumentBuilder var5 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var5.then(var6);
      Command var8 = var1x -> {
         DisconnectComponent var2x = this;
         if (!var2x.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            ClientPlayNetworkHandler var3x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
            ClientConnection var10000x = var3x.getConnection();
            String var4x = recoveredText$3();
            Text var6x = Text.of(var4x);
            ClientConnection var5x = var10000x;
            var5x.disconnect(var6x);
         }

         return 1;
      };
      LiteralArgumentBuilder var7 = var10000;
      var7.executes(var8);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "disconnect";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "dc";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "illegal";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Disconnected";
   }
}
