package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class PrintComponent extends MioType0758 {
   public PrintComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      StringArgumentType var3 = StringArgumentType.greedyString();
      String var2 = var10001;
      RequiredArgumentBuilder var10 = MioType0758.argument(var2, var3);
      Command var5 = var0 -> {
         InGameHud var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.inGameHud;
         ChatHud var10000x = var1x.getChatHud();
         String var10002 = recoveredText$1();
         Class<String> var4x = String.class;
         String var3x = var10002;
         CommandContext<?> var2x = var0;
         String var5x = var2x.getArgument(var3x, var4x);
         Text var10001x = Text.of(var5x);
         double var14 = Math.random();
         long var6x = 4666723172467343360L;
         int var15 = (int)(var14 * 10000.0);
         int var9x = -627233106;
         int var8x = var15;
         MessageSignatureData var16 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var8x, var9x
         );
         MessageIndicator var13 = MioType0941.m$$mNYHjJfAbif8fI3LWbuoLy97jbNbuUJDp7Ynryo2psxBiqne5dDUqCGZ0Fywsxs1Y9O6rIdtaeDuWYhPDSWEJpOs6Bs9xuVtS;
         MessageSignatureData var12 = var16;
         Text var11 = var10001x;
         ChatHud var10x = var10000x;
         var10x.addMessage(var11, var12, var13);
         return 1;
      };
      RequiredArgumentBuilder var4 = var10;
      ArgumentBuilder var7 = var4.executes(var5);
      LiteralArgumentBuilder var6 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var6.then(var7);
      Command var9 = var0 -> {
         String var1x = recoveredText$2();
         MutableText var10000x = Text.literal(var1x);
         MioType0941.MioEnum0942 var4x = MioType0941.MioEnum0942.LOW;
         MessageSignatureData var3x = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var2x = var10000x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var2x, var3x, var4x);
         return 1;
      };
      LiteralArgumentBuilder var8 = var10000;
      var8.executes(var9);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "print";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "message";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Please enter a message to print.";
   }
}
