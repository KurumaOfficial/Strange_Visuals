package me.mioclient;

import com.mojang.brigadier.StringReader;
import net.minecraft.util.crash.CrashException;

public final class MioType1294 {
   private MioType1294() {
   }

   public static String readString(StringReader var0, int var1) {
      try {

      StringReader var4 = var0;
      if (!var4.canRead()) {
         return "";
      }

      StringReader var5 = var0;
      char var2 = var5.peek();
      char var6 = var2;
      if (StringReader.isQuotedStringStart(var6)) {
         StringReader var7 = var0;
         var7.skip();
         char var9 = var2;
         StringReader var8 = var0;
         return var8.readStringUntil(var9);
      }

      StringReader var10 = var0;
      int var3 = var10.getCursor();

      while (true) {
         StringReader var11 = var0;
         if (!var11.canRead()) {
            break;
         }

         StringReader var12 = var0;
         char var13 = var12.peek();
         if (m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13)) {
            break;
         }

         StringReader var14 = var0;
         var14.read();
      }

      StringReader var15 = var0;
      String var10000 = var15.getString();
      StringReader var16 = var0;
      int var19 = var16.getCursor();
      int var18 = var3;
      String var17 = var10000;
      return var17.substring(var18, var19);
   
      } catch (Throwable $sourceException43) {
         throw me.mioclient.portable.SourceExceptions.<RuntimeException>propagate($sourceException43);
      }
}

   private static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(char var0) {
      return var0 == ' ' || var0 == '\t';
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
