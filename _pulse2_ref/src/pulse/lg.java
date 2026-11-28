package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Respawn",
   b = "Автоматически возрождает игрока после смерти",
   c = kz.UTILITIES,
   d = "После смерти сам нажимает кнопку возрождения на экране смерти, если включена `Авто возрождение` (включена по умолчанию). Если включить `Отправлять команду после возрождения` (выключена по умолчанию), в чат уйдёт команда из поля `Команда` (по умолчанию `/home`). Важно: эта команда отправляется после смерти и при выключенной галочке, поэтому её может увидеть и игрок, который эту галочку не включал. Серверов и рангов не проверяет."
)
public class lg extends kA {
   private final qz c;
   private final qz d;
   private final qD g;
   private boolean h;
   private boolean i;
   private int j;

   public lg() {
      this.compiled$init$5e8b4fb1$1361();
   }

   @EventHandler
   public native void a(ch var1);

   @EventHandler
   public native void a(cr var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lg.class, 1272);
   }
}
