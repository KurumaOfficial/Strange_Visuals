package pulse;

import aethereal.NativeMethodLookup;

@kB(
   a = "Render Tweaks",
   b = "Отключает различные элементы рендеринга",
   c = kz.VISUALS,
   d = "Убирает выбранные визуальные помехи: дождь, тряску экрана при уроне, огонь на экране, анимацию тотема, скорборд, боссбар, чёрные сердца иссушителя, пузырьки воздуха, свечение игроков и ванильные значки эффектов зелий в углу экрана. Выбор делается в списке `Твики`; по умолчанию включены все пункты, кроме скорборда, боссбара и эффектов зелий. Работает только при включённом модуле, а без выбранных пунктов ничего не меняется."
)
public class mR extends kA {
   private static final String[] c;
   private final qG d;

   public mR() {
      this.compiled$init$5e8b4fbb$1480();
   }

   public native boolean p();

   public native boolean q();

   public native boolean r();

   public native boolean s();

   public native boolean t();

   public native boolean u();

   public native boolean v();

   public native boolean w();

   public native boolean x();

   public native boolean y();

   static {
      NativeMethodLookup.lookup(mR.class, 1387);
      compiled$clinit$5e8b4fbb();
   }
}
