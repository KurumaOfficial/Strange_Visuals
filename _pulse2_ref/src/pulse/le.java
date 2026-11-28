package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Potion",
   b = "Автоматически использует выбранные зелья",
   c = kz.UTILITIES,
   d = "Сам выбирает зелье из первых девяти слотов хотбара и пьёт его, когда у игрока нет нужного эффекта или он почти закончился. Настройки: `Невидимость` (включена по умолчанию) пьёт зелья невидимости, `Скорость` (выключена по умолчанию) пьёт зелья скорости. Пока пьёт, модуль переключает слот и нажимает кнопку использования, а потом возвращает прежний слот и состояние кнопки, как было у игрока. Тратит зелья из инвентаря. Серверов и рангов не проверяет."
)
public class le extends kA {
   private final qz c;
   private final qz d;
   private boolean g;
   private int h;
   private boolean i;

   public le() {
      this.compiled$init$5e8b4faf$1359();
   }

   @EventHandler
   public native void a(cr var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(le.class, 1270);
   }
}
