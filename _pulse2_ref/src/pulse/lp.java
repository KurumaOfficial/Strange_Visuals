package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Fast Exp",
   b = "Ускоряет использование бутылочек опыта",
   c = kz.UTILITIES,
   d = "Ускоряет бросок бутылочек опыта. Пока зажата клавиша использования предмета и в руке есть бутылочка опыта, модуль бросает их подряд, без пауз между бросками. Работает с обеих рук. Настроек нет. Если держать клавишу без бутылочки в руках, ничего не происходит."
)
public class lp extends kA {
   @EventHandler
   private native void a(cr var1);

   static {
      NativeMethodLookup.lookup(lp.class, 1284);
   }
}
