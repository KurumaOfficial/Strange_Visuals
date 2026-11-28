package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "Armor HUD",
   b = "Отображает броню рядом с хотбаром",
   c = kz.HUD,
   d = "Показывает иконки надетой брони рядом с хотбаром, вместе с прочностью каждой части. Работает без условий: ни сервер, ни ранг не проверяются. Главные настройки: `Вертикально` ставит броню столбиком вместо ряда, `Фон` убирает подложку и оставляет одни иконки, `Размытие фона` размывает картинку под элементом, `Прочность` выбирает вид прочности: `Полоска`, `Цифры` (сколько осталось), `Проценты` или `Скрыть`, `Масштаб` меняет размер от 0.8 до 2.0. Если перетащить элемент в зону у края экрана, он сам выстраивается столбиком."
)
public class kD extends kA {
   public final qz c;
   public final qz d;
   public static final int g = 0;
   public static final int h = 1;
   public static final int i = 2;
   public static final int j = 3;
   public final qG k;
   public final qz l;
   public final qz m;
   private final qH o;
   public static boolean n;

   public kD() {
      this.compiled$init$5e8b4f6f$1326();
   }

   static {
      NativeMethodLookup.lookup(kD.class, 1240);
      compiled$clinit$5e8b4f6f();
   }
}
