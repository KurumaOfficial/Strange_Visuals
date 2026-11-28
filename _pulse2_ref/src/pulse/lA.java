package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Lock Slot",
   b = "Блокирует выбрасывание предметов из выбранных слотов",
   c = kz.UTILITIES,
   d = "Не даёт выбросить предметы из выбранных слотов хотбара (`Заблокированные слоты`, слоты с 1 по 9) или из всего хотбара сразу через `Блокировать весь хотбар`. При этом список слотов скрывается. Переключатель `Блокировать сферы & талисманы` защищает головы игроков с текстурой и зачарованные тотемы бессмертия, в том числе в левой руке. Других настроек нет."
)
public class lA extends kA {
   private final qz c;
   private final qG d;
   private final qz g;

   public lA() {
      this.compiled$init$5e8b4f8b$1389();
   }

   public native boolean b(int var1);

   public native void c(int var1);

   @EventHandler
   public native void a(bV var1);

   static {
      NativeMethodLookup.lookup(lA.class, 1302);
   }
}
