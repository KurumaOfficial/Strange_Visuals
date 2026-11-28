package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;

@kB(
   a = "Free Look",
   b = "Позволяет поворачивать камеру независимо от игрока",
   c = kz.UTILITIES,
   d = "Позволяет смотреть по сторонам, не поворачивая персонажа. Пока клавиша `Кнопка FreeLook` зажата (по умолчанию Left Alt), камера переходит на вид от третьего лица сзади и вращается отдельно от игрока. Если клавиша не назначена, модуль не работает. Не работает, когда открыт экран, например инвентарь или чат. `Режим активации`: «Удержание» - пока держишь клавишу, или «Переключение» - нажатием включается и выключается. Выключение модуля возвращает прежний вид."
)
public class lr extends kA {
   public final qG c;
   public final qF d;
   public static boolean g;
   public static float h;
   public static float i;
   private CameraType j;
   private boolean k;
   private boolean l;

   public lr() {
      this.compiled$init$5e8b4fbc$1375();
   }

   @EventHandler
   public native void a(cr var1);

   private native void p();

   private native void q();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lr.class, 1287);
      compiled$clinit$5e8b4fbc();
   }
}
