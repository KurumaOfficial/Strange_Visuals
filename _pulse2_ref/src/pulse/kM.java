package pulse;

import aethereal.NativeMethodLookup;
import java.util.ArrayDeque;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Keystrokes",
   b = "Показывает нажатия WASD, кнопок мыши и пробела",
   c = kz.HUD,
   d = "Показывает на экране нажатия клавиш WASD, пробела и кнопок мыши. Настройки: `Кнопки мыши` - показывать ли кнопки мыши, `CPS` - счётчик кликов за последнюю секунду, он доступен только при включённых `Кнопках мыши`, `Пробел` - показывать ли пробел, `Размытие фона` и `Масштаб` от 0.8 до 2.0. Клики, сделанные в открытых меню, инвентаре или чате, не считаются. Модуль ничего не отправляет на сервер и не требует ни ранга, ни определённого сервера."
)
public class kM extends kA {
   private static final long i = 1000L;
   public final qz c;
   public final qz d;
   public final qz g;
   public final qz h;
   private final qH j;
   private final ArrayDeque<Long> k;
   private final ArrayDeque<Long> l;

   public kM() {
      this.compiled$init$5e8b4f78$1336();
   }

   @EventHandler
   private native void a(cd var1);

   @EventHandler
   private native void a(cb var1);

   private native void a(boolean var1, boolean var2);

   public native int p();

   public native int q();

   private static native int a(ArrayDeque<Long> var0);

   static {
      NativeMethodLookup.lookup(kM.class, 1250);
   }
}
