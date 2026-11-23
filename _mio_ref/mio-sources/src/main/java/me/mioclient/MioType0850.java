package me.mioclient;

import java.util.Iterator;
import java.util.List;

public class MioType0850 extends MioType1579 {
   public MioType0850(String var1, Keybind var2) {
      super(var1, MioEnum1688.SIMPLE, var2);
   }

   @Override
   public void run() {
      List var3 = this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ;
      Iterator var1 = var3.iterator();

      while (true) {
         Iterator var4 = var1;
         if (!var4.hasNext()) {
            return;
         }

         Iterator var5 = var1;
         String var2 = (String)var5.next();
         int var8 = -1303931282;
         String var7 = var2;
         MioType0850 var6 = this;
         var6.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var7, var8);
      }
   }
}
