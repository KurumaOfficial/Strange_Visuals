package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Command Safe",
   b = "Подтверждение опасных команд (/suicide, /clear и др.)",
   c = kz.UTILITIES,
   d = "Перехватывает команды `/suicide`, `/esuicide`, `/clear`, `/ci` и `/eci`, если их отправить без аргументов, в том числе набранные в русской раскладке. Команда до сервера не уходит: в чат выводится предупреждение, что `/suicide` и `/esuicide` убьют персонажа, а остальные очистят инвентарь. Чтобы выполнить команду, отправьте её повторно в короткий срок. Настроек нет. Команды с аргументами модуль не распознаёт и они проходят без подтверждения."
)
public class lj extends kA {
   private static final Pattern c;
   private final Map<String, sm> d;

   public lj() {
      this.compiled$init$5e8b4fb4$1364();
   }

   @EventHandler
   private native void a(bS var1);

   static {
      NativeMethodLookup.lookup(lj.class, 1275);
      compiled$clinit$5e8b4fb4();
   }
}
