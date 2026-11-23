package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.crash.CrashException;

public final class WaitComponent extends MioType0758 {
   private final List m$$xvcI09HHhw3m8iD9yAz2yql1kvSrlGH1bZg3X9It7nUJgxfBXT8dmt15HqQl2Jr3FWMNS3FRk0vfgGtDT6HvCOJ1vDLR2bmEj = new ArrayList();
   private boolean hook;
   private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;

   public WaitComponent() {
      super(recoveredText$0());
      WaitComponent var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$1();
      byte var2 = 0;
      IntegerArgumentType var4 = IntegerArgumentType.integer(var2);
      String var3 = var10001;
      RequiredArgumentBuilder var9 = MioType0758.argument(var3, var4);
      Command var6 = var1x -> {
         String var10002 = recoveredText$1();
         Class<Integer> var4x = Integer.class;
         String var3x = var10002;
         CommandContext<?> var2x = var1x;
         Integer var5x = var2x.getArgument(var3x, var4x);
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = var5x;
         this.hook = true;
         return 1;
      };
      RequiredArgumentBuilder var5 = var9;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var1;
      var7.then(var8);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0974 var1) {
      if (this.hook) {
         List var10000 = this.m$$xvcI09HHhw3m8iD9yAz2yql1kvSrlGH1bZg3X9It7nUJgxfBXT8dmt15HqQl2Jr3FWMNS3FRk0vfgGtDT6HvCOJ1vDLR2bmEj;
         MioType0974 var2 = var1;
         String var4 = var2.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r();
         List var3 = var10000;
         var3.add(var4);
         MioType0974 var5 = var1;
         var5.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO();
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0755 var1) {
      if (this.hook) {
         this.hook = false;
         ArrayList var2 = new ArrayList(this.m$$xvcI09HHhw3m8iD9yAz2yql1kvSrlGH1bZg3X9It7nUJgxfBXT8dmt15HqQl2Jr3FWMNS3FRk0vfgGtDT6HvCOJ1vDLR2bmEj);
         List var3 = this.m$$xvcI09HHhw3m8iD9yAz2yql1kvSrlGH1bZg3X9It7nUJgxfBXT8dmt15HqQl2Jr3FWMNS3FRk0vfgGtDT6HvCOJ1vDLR2bmEj;
         var3.clear();
         MioType0530 var10000 = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
         Runnable var10001 = () -> {
            ArrayList var3x = var2;
            Iterator var1x = var3x.iterator();

            while (true) {
               Iterator var4x = var1x;
               if (!var4x.hasNext()) {
                  return;
               }

               Iterator var5x = var1x;
               String var2x = (String)var5x.next();
               int var7 = -1231381188;
               String var6x = var2x;
               MioType1681.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6x, var7);
            }
         };
         int var6 = this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK;
         Runnable var5 = var10001;
         MioType0530 var4 = var10000;
         var4.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "wait";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "ticks";
   }
}
