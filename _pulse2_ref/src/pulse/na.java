package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "World Particles",
   b = "Частицы вокруг игрока: классические и звёзды",
   c = kz.VISUALS,
   d = "Частицы вокруг игрока в двух стилях, их можно включить вместе. `Классические`: тип частиц выбирается в `Тип частиц`, а `Режим физики` задаёт, как они двигаются. `Звёзды`: звёздочки вокруг игрока и искры вдоль летящих снарядов, если в `Источники` выбран вариант «Снаряды». Цвет задаёт `Цвет`, при нулевой прозрачности частиц не видно. При выборе слабого уровня ПК их число снижается автоматически. Команд в чат не шлёт."
)
public class na extends kA {
   private static final float c = 0.005F;
   private static final String d = "Классические";
   private static final String g = "Звёзды";
   private static final String h = "Мир";
   private static final String i = "Снаряды";
   private final qG j;
   private final qJ k;
   private final qG l;
   private final qH m;
   private final qG n;
   private final qH o;
   private final qH p;
   private final qH q;
   private final qH r;
   private final qH s;
   private final qH t;
   private final qH u;
   private final qz v;
   private final qH w;
   private final qJ x;
   private final qG y;
   private final qH z;
   private final qJ A;
   private final qL B;
   private long C;

   public na() {
      this.compiled$init$5e8b4fe9$1495();
   }

   private native iY p();

   private native int q();

   private native int b(int var1);

   private static native float a(float var0, float var1);

   private static native int a(int var0, int var1);

   @EventHandler
   public native void a(bW var1);

   private native void r();

   @EventHandler
   public native void a(cr var1);

   private native void s();

   @Override
   public native void a(jb.a var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(na.class, 1401);
   }
}
