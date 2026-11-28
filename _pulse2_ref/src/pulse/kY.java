package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Queue;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Command",
   b = "Автоотправка своих команд, у каждой свой интервал",
   c = kz.UTILITIES,
   d = "Сам отправляет в чат команды и сообщения из своего списка `Команды`. У каждой записи свой интервал, поэтому разные команды можно слать с разной частотой. Строка со слешем уходит как команда, без слеша - обычным сообщением в чат, удобно для объявлений. Пустые строки пропускаются. Пока открыт ClickGUI, ничего не отправляется. Серверных условий в коде нет. Какие последствия у команды (деньги, выход с сервера), решает сама введённая команда."
)
public class kY extends kA {
   private static final long c = 1000L;
   private final qB d;
   private final Map<qB.a, Long> g;
   private final Queue<String> h;
   private long i;

   public kY() {
      this.compiled$init$5e8b4f84$1352();
   }

   @Override
   public native void e();

   @EventHandler
   private native void a(cr var1);

   private native void a(long var1);

   private native String a(String var1);

   private native void b(String var1);

   static {
      NativeMethodLookup.lookup(kY.class, 1263);
   }
}
