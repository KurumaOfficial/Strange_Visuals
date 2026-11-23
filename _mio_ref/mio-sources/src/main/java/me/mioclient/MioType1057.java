package me.mioclient;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.thread.ThreadExecutor;

final class MioType1057 implements MioContract0092 {
   private final List m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH;
   private final Queue m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK;

   MioType1057() {
      ArrayList var1 = new ArrayList();
      this.m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH = Collections.synchronizedList(var1);
      this.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK = new ArrayDeque();
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Runnable var1, int var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      MioType1778 var4 = new MioType1778(var1, var2);
      MinecraftClient var5 = var3;
      if (((ThreadExecutor)var5).isOnThread()) {
         MioType1778 var7 = var4;
         MioType1057 var6 = this;
         var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      } else {
         Runnable var9 = () -> {
            MioType1778 var3x = var4;
            MioType1057 var2x = this;
            var2x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x);
         };
         MinecraftClient var8 = var3;
         ((ThreadExecutor)var8).executeSync(var9);
      }
   }

   @Override
   public void run() {
      synchronized (this.m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH) {
         while (true) {
            Queue var3 = this.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK;
            if (var3.isEmpty()) {
               List var10 = this.m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH;
               Predicate<MioType1778> lambdaLocal8 = MioType1778::m$$bm6OLiFw2rw149kryM695XZitNPVzKeN4lV1xrusD6v8PYOtR8Hp3SoJIvbTj6iCUSPzakdP03vJDcFBu11egxE2B9Kno599k;
               List var7 = var10;
               var7.removeIf(lambdaLocal8);
               return;
            }

            List var10000 = this.m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH;
            Queue var4 = this.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK;
            MioType1778 var6 = (MioType1778)var4.poll();
            List var5 = var10000;
            var5.add(var6);
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1778 var1) {
      synchronized (this.m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH) {
         MioType1778 var5 = var1;
         Queue var4 = this.m$$NoSk12IrsyugncbqZs0YMZ97FB73OehiMGoxQYbPAaMQcn3Qv7XNXmQeRShc82vpZLATNmMyAqqCjusuNfaZOBdmdobjWJ7hK;
         var4.add(var5);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
