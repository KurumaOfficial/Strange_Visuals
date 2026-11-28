package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "Animations",
   b = "Анимации интерфейса",
   c = kz.VISUALS,
   d = "Плавные анимации интерфейса: появление таба (списка игроков), чата, хотбара и смена перспективы при переключении вида от первого и третьего лица. Каждую можно включить отдельно: `Анимация таба`, `Анимация чата`, `Анимация хотбара`, `Анимация перспективы`. Для включённой анимации появляется своя настройка `Длительность` в миллисекундах. Серверных условий и других модулей не требует."
)
public class mp extends kA {
   private final qJ m;
   public final qz c;
   public final qH d;
   private final qJ n;
   public final qz g;
   public final qH h;
   private final qJ o;
   public final qz i;
   public final qH j;
   private final qJ p;
   public final qz k;
   public final qH l;
   private static ng q;
   private static nc r;
   private static ne s;
   private static nf t;

   public mp() {
      this.compiled$init$5e8b4fd9$1443();
   }

   public static native ng p();

   public static native nc q();

   public static native ne r();

   public static native nf s();

   static {
      NativeMethodLookup.lookup(mp.class, 1352);
   }
}
