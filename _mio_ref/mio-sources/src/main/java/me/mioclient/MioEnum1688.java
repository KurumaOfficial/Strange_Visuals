package me.mioclient;

import java.util.function.BiFunction;
import net.minecraft.util.crash.CrashException;

public enum MioEnum1688 implements MioContract1193 {
   SIMPLE("simple", MioType0850::new),
   QUEUE("queue", MioType1323::new),
   DOUBLE_TAP("double_tap", MioType0561::new),
   HOLD("hold", MioType1572::new);

   private final String m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR;
   private final BiFunction<String, Keybind, MioType1579> m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N;

   MioEnum1688(String var3, BiFunction<String, Keybind, MioType1579> var4) {
      this.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR = var3;
      this.m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N = var4;
   }

   public static MioEnum1688 m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(String var0) {
      for (MioEnum1688 var4 : values()) {
         MioEnum1688 var5 = var4;
         String var10000 = var5.getName();
         String var7 = var0;
         String var6 = var10000;
         if (var6.equalsIgnoreCase(var7)) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public String getName() {
      return this.m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR;
   }

   public MioType1579 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, Keybind var2) {
      Keybind var5 = var2;
      String var4 = var1;
      BiFunction var3 = this.m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N;
      return (MioType1579)var3.apply(var4, var5);
   }

   // $VF: synthetic method
   private static MioEnum1688[] m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8() {
      return new MioEnum1688[]{SIMPLE, QUEUE, DOUBLE_TAP, HOLD};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
