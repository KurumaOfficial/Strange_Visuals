package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Invest",
   b = "Автоматически инвестирует деньги в клан при превышении порога",
   c = kz.UTILITIES,
   d = "Сам отправляет в чат команду `/clan invest` с суммой из настройки `Порог суммы`, когда монет на балансе становится больше этой суммы. Баланс берётся из скорборда по строке, где написано «монет», поэтому без этой строки модуль не работает. Во время PvP он молчит. Тратит игровые деньги: вкладывает в клан именно сумму порога. Повторно не отправляет, пока баланс не изменится. По умолчанию порог 50 000 000."
)
public class lc extends kA {
   private final qD c;
   private final Pattern d;
   private long g;
   private int h;

   public lc() {
      this.compiled$init$5e8b4fad$1357();
   }

   @EventHandler
   private native void a(cr var1);

   private native long p();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lc.class, 1268);
   }
}
