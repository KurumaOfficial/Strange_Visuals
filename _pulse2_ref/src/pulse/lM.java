package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Tape Mouse",
   b = "Автокликер",
   c = kz.UTILITIES,
   d = "Автокликер: сам нажимает кнопку мыши с заданной задержкой, пока модуль включён. `Кнопка мыши` - «Левая» атакует или ломает то, на что смотришь, «Правая» использует предмет в руке. `Задержка (тики)` - пауза между нажатиями от 1 до 100, по умолчанию 10. Пока игрок использует предмет, например ест или натягивает лук, клик не отправляется. Клавиша не нужна, работает сразу после включения."
)
public class lM extends kA {
   private final qH c;
   private final qG d;
   private int g;

   public lM() {
      this.compiled$init$5e8b4f97$1405();
   }

   @EventHandler
   public native void a(cr var1);

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lM.class, 1318);
   }
}
