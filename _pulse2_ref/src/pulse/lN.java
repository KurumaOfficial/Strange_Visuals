package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.UUID;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Totem Tracker",
   b = "Отслеживает потерю тотемов у атакованных сущностей",
   c = kz.UTILITIES,
   d = "Пишет в чат, когда у игрока, которого вы недавно атаковали, сработал тотем бессмертия. Сообщение содержит ник и отметку, зачарован ли тотем: галочка или крестик. Модуль учитывает только тех, кого вы атаковали незадолго до потери тотема, и не отслеживает вас самих. Настроек нет, достаточно его включить."
)
public class lN extends kA {
   private final Map<UUID, sm> c;
   private static final long d = 5000L;
   private int g;

   public lN() {
      this.compiled$init$5e8b4f98$1406();
   }

   @EventHandler
   public native void a(bP var1);

   @EventHandler
   public native void a(cq var1);

   private native void p();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lN.class, 1319);
   }
}
