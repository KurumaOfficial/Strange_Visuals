package me.mioclient;

import java.util.List;
import net.minecraft.util.crash.CrashException;

public class MioType1323 extends MioType1579 {
   private int m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To = 0;

   public MioType1323(String var1, Keybind var2) {
      super(var1, MioEnum1688.QUEUE, var2);
   }

   @Override
   public void run() {
      List var7 = this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ;
      if (!var7.isEmpty()) {
         List var8 = this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ;
         this.m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To = this.m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To
            % var8.size();
         int var10 = this.m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To;
         List var9 = this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ;
         String var1 = (String)var9.get(var10);
         String var12 = ";";
         String var11 = var1;
         String[] var2 = var11.split(var12);

         for (String var6 : var2) {
            int var15 = -1303931282;
            String var14 = var6;
            MioType1323 var13 = this;
            var13.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var14, var15);
         }

         this.m$$GaRoDGTVqDAsIYesMumIfzizAHJm92qt0fi8iNvzAISe4dYS9JJWmMTqkiUa4b1TJk5wB8uOCIkIo8gKddKO04K6cIoT1f6To++;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
