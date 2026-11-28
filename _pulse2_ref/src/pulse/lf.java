package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Reconnect",
   b = "Автоматически перезаходит на последнюю известную анархию",
   c = kz.UTILITIES,
   d = "Запоминает номер анархии, на которой был игрок, по шапке списка игроков «Анархия-N». Если игрок оказался вне анархии, шапка не показывает номер, и модуль сам отправляет команду `/anN` с последним запомненным номером, чтобы вернуть игрока на ту же анархию. Работает только на анархиях. Настроек нет. Если номер в шапке не виден, запомнить его и вернуться не получится."
)
public class lf extends kA {
   private sm c;
   private int d;

   public lf() {
      this.compiled$init$5e8b4fb0$1360();
   }

   @EventHandler
   public native void a(cr var1);

   public native boolean p();

   public native int q();

   static {
      NativeMethodLookup.lookup(lf.class, 1271);
   }
}
