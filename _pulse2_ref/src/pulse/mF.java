package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "Hand Animations",
   b = "Анимации рук от первого лица в стиле Bedrock",
   c = kz.VISUALS,
   d = "Заменяет обычную руку от первого лица на плавные анимации в стиле Bedrock. `Скорость анимаций` меняет темп. `Покачивание при ходьбе`, `Инерция рук` и `Броня на руках` включают отдельные эффекты, `Огонь на руках` по умолчанию выключен. Осмотр предмета открывается клавишей `Осмотр предмета` (по умолчанию I), осмотр меча клавишей `Осмотр меча` (по умолчанию G); клавиши можно поменять в настройках модуля."
)
public class mF extends kA {
   public final qH c;
   public final qz d;
   public final qz g;
   public final qz h;
   public final qz i;
   public final qF j;
   public final qF k;

   public mF() {
      this.compiled$init$5e8b4faf$1461();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(mF.class, 1369);
   }
}
