package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;

@kB(
   a = "Cooldowns HUD",
   b = "Отображает кулдауны предметов на экране",
   c = kz.HUD,
   d = "Показывает на экране кулдауны предметов: иконку, название, полоску оставшегося времени и само время. Отдельных условий нет: сервер, ранг и предметы в инвентаре не проверяются, команд в чат модуль не шлёт. Настройки: `Заголовок` - строка с иконкой и названием над списком, `Названия предметов` - выключает подписи и оставляет полоску, иконку и время, `Полоска времени` и `Размытие фона`. `Масштаб` меняет размер от 0.8 до 2.0."
)
public class kF extends kA {
   public final qz c;
   public final qz d;
   public final qz g;
   public final qz h;
   private final qH i;

   public kF() {
      this.compiled$init$5e8b4f71$1328();
   }

   @Generated
   public native qz p();

   @Generated
   public native qz q();

   @Generated
   public native qz r();

   @Generated
   public native qz s();

   @Generated
   public native qH t();

   static {
      NativeMethodLookup.lookup(kF.class, 1242);
   }
}
