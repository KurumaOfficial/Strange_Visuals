package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "TNT Timer",
   b = "Иконка динамита и время до взрыва, когда рядом опасное ТНТ",
   c = kz.HUD,
   d = "Когда рядом с игроком стоит опасный заряд ТНТ, на HUD появляется карточка с иконкой динамита и временем до взрыва; если зарядов несколько, рядом выводится их количество. Работает только в мире и только когда карточка включена в HUD. Опасность считается по обычному радиусу взрыва, поэтому на сервере с другой силой взрыва возможны расхождения. Настройки: `Размытие фона`, `Масштаб`."
)
public class kR extends kA {
   private static final double g = 8.0;
   public static final float c = 4.0F;
   public final qz d;
   private final qH h;
   private float i;
   private int j;
   private long k;

   public kR() {
      this.compiled$init$5e8b4f7d$1344();
   }

   public native float p();

   public native int q();

   private native void r();

   static {
      NativeMethodLookup.lookup(kR.class, 1256);
   }
}
