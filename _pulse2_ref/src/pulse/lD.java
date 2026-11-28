package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "PVP Safe",
   b = "Блокирует опасные команды в PVP режиме",
   c = kz.UTILITIES,
   d = "В режиме боя блокирует опасные команды, которые уводят игрока в другой режим или с сервера: `/hub`, `/lobby`, `/logout`, `/an`, `/grief`, `/limbo` и их варианты с русской раскладкой. Первая отправка такой команды не проходит, в чат выводится вопрос о подтверждении. Повторно отправить ту же команду в течение нескольких секунд, и она уйдёт. Настроек нет, вне режима боя команды не трогает."
)
public class lD extends kA {
   private final Pattern c;
   private final Map<String, sm> d;

   public lD() {
      this.compiled$init$5e8b4f8e$1393();
   }

   @EventHandler
   private native void a(bS var1);

   @EventHandler
   private native void a(cr var1);

   static {
      NativeMethodLookup.lookup(lD.class, 1306);
   }
}
