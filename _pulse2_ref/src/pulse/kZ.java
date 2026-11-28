package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;

@kB(
   a = "Auto Duel",
   b = "Автоматически отправляет запросы на дуэли игрокам",
   c = kz.UTILITIES,
   d = "Сам отправляет команду `duel <ник>` игрокам из списка онлайна, по одному в секунду; подходят только ники из латиницы, цифр и подчёркивания. Когда открывается меню «Выбор набора», сам выбирает набор из настройки `Набор`, затем подтверждает «Настройка поединка». Если включена `Ставить деньги`, к команде добавляется `Сумма ставки`, и тратятся игровые деньги. Модуль выключается сам, когда начинается поединок или сервер пишет, что команды во время поединка запрещены."
)
public class kZ extends kA {
   private final qG c;
   private final qz d;
   private final qD g;
   private static final Pattern h;
   private final Set<String> i;
   private long j;
   private long k;
   private List<String> l;
   private long m;
   private String n;
   private boolean o;

   public kZ() {
      this.compiled$init$5e8b4f85$1353();
   }

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(cf var1);

   @EventHandler
   public native void a(cs var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(kZ.class, 1264);
      compiled$clinit$5e8b4f85();
   }
}
