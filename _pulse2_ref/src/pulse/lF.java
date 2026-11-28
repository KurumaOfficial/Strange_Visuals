package pulse;

import aethereal.NativeMethodLookup;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "RW Helper",
   b = "Автоматически закрывает меню сервера или фильтрует запрещенные сообщения в чате",
   c = kz.UTILITIES,
   d = "Два независимых пункта. `Закрывать меню` сразу закрывает служебное окно сервера, которое появляется в первые секунды после входа. `Фильтр запрещенных слов` не отправляет ваше сообщение в чат, если в нём есть названия читов, клиентов и некоторых серверов, и пишет в чат предупреждение. Входящие сообщения модуль не трогает. Если ваше сообщение не ушло, причина в фильтре."
)
public class lF extends kA {
   private final qz c;
   private final qz d;
   private static final Pattern g;

   public lF() {
      this.compiled$init$5e8b4f90$1397();
   }

   @EventHandler
   private native void a(cf var1);

   static {
      NativeMethodLookup.lookup(lF.class, 1310);
      compiled$clinit$5e8b4f90();
   }
}
