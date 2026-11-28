package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;

@kB(
   a = "Inventory HUD",
   b = "Отображает содержимое инвентаря на экране",
   c = kz.HUD,
   d = "Показывает содержимое инвентаря прямо на экране, чтобы не открывать его каждый раз. По умолчанию модуль уже включён. Настройки: `Масштаб` от 0.8 до 2.0, `Общий фон` даёт подложку под всем блоком (включена по умолчанию), `Фон слотов` даёт подложку под каждой ячейкой (по умолчанию выключена). Условий по серверу или рангу нет, за игрока ничего не делает."
)
public class kL extends kA {
   private final qH c;
   private final qz d;
   private final qz g;

   public kL() {
      this.compiled$init$5e8b4f77$1335();
   }

   @Generated
   public native qH p();

   @Generated
   public native qz q();

   @Generated
   public native qz r();

   static {
      NativeMethodLookup.lookup(kL.class, 1249);
   }
}
