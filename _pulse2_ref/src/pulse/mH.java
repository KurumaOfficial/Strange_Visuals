package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Color;

@kB(
   a = "Hit Color",
   b = "Изменяет цвет сущностей при получении урона",
   c = kz.VISUALS,
   d = "Окрашивает игроков и мобов в выбранный цвет при получении урона, как в Lunar Client. Цвет задаётся настройкой `Цвет` или берётся из цвета клиента. Сила окраски равна прозрачности выбранного цвета: 100% даёт сплошную заливку, около 40%, как по умолчанию, даёт лёгкий оттенок. Отдельного ползунка силы нет. Переключатель `Броня` красит и броню. Работает только при включённом модуле."
)
public class mH extends kA {
   public static final int c = -1291911168;
   private static final Color d;
   private final qL g;
   private final qz h;

   public mH() {
      this.compiled$init$5e8b4fb1$1464();
   }

   public native Color p();

   public native float q();

   public native boolean r();

   public native int s();

   public native int b(int var1);

   private static native int a(int var0, int var1, float var2);

   public static native int t();

   static {
      NativeMethodLookup.lookup(mH.class, 1372);
      compiled$clinit$5e8b4fb1();
   }
}
