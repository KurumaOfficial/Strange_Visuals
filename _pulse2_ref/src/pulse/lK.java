package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Sprint",
   b = "Автоматически включает режим бега",
   c = kz.UTILITIES,
   d = "Держит клавишу бега нажатой, как только игрок появился в мире, поэтому бегать можно без отдельного нажатия. Настроек нет, команд в чат не шлёт и денег не тратит."
)
public class lK extends kA {
   @EventHandler
   public native void a(cr var1);

   static {
      NativeMethodLookup.lookup(lK.class, 1316);
   }
}
