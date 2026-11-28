package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Motion Blur",
   b = "Размытие мира при движении камеры",
   c = kz.VISUALS,
   d = "Размывает картинку мира при движении камеры, а рука и интерфейс остаются резкими. Сила задаётся настройкой `Сила` от 1 до 100, по умолчанию 50: больше - заметнее размытие. Размытие сбрасывается при смене мира. Серверных условий, рангов и других модулей в коде не требуется."
)
public class mN extends kA {
   private final qH c;

   public mN() {
      this.compiled$init$5e8b4fb7$1476();
   }

   public native float p();

   @Override
   public native void f();

   @EventHandler
   public native void a(cs var1);

   static {
      NativeMethodLookup.lookup(mN.class, 1384);
   }
}
