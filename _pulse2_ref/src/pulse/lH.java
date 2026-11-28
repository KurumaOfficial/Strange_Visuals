package pulse;

import aethereal.NativeMethodLookup;
import java.util.Random;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Shift Tab",
   b = "Приседает на 1 удар в воздухе для гарантированного крита",
   c = kz.UTILITIES,
   d = "Во время прыжка, когда вы падаете и бьёте существо под прицелом, модуль на миг приседает, чтобы первый удар в воздухе гарантированно стал критическим. Работает только в воздухе и не в воде, на лестнице или верхом. Срабатывает один раз на прыжок и только на первый удар. Настроек нет. Если вы сами держите приседание, после срабатывания модуль вернёт это состояние."
)
public class lH extends kA {
   private static final Random c;
   private boolean d;
   private int g;
   private int h;
   private boolean i;
   private boolean j;
   private boolean k;
   private int l;
   private boolean m;

   public lH() {
      this.compiled$init$5e8b4f92$1399();
   }

   @EventHandler
   public native void a(cr var1);

   private native void p();

   @Override
   public native void f();

   private native boolean q();

   static {
      NativeMethodLookup.lookup(lH.class, 1312);
      compiled$clinit$5e8b4f92();
   }
}
