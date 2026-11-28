package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.chat.Component;

@kB(
   a = "Auto Leave",
   b = "Автоматический выход при обнаружении игроков",
   c = kz.UTILITIES,
   d = "Работает только в обычном мире, не в одиночной игре, и только на анархических серверах, где в шапке списка игроков написано «Анархия-N». Сам отправляет команду `/near max` и читает ответ радара: если рядом оказывается игрок, которого нет в друзьях, по `Режим отключения` он либо выходит с сервера, либо отправляет `/hub` и пишет причину в чат. Если сервер сообщает, что команда на перезарядке, модуль ждёт её окончания. Друзья выход не вызывают."
)
public class ld extends kA {
   private final qG c;
   private final Map<Integer, Long> d;
   private boolean g;
   private boolean h;
   private boolean i;
   private int j;
   private long k;
   private long l;
   private final Pattern m;
   private final Pattern n;
   private final Pattern o;
   private final Pattern p;
   private Component q;
   private boolean r;
   private int s;

   public ld() {
      this.compiled$init$5e8b4fae$1358();
   }

   @Override
   public native void e();

   @Override
   public native void f();

   @EventHandler
   private native void a(cs var1);

   @EventHandler
   private native void a(cr var1);

   @EventHandler
   public native void a(cf var1);

   private native void s();

   public native int p();

   public native boolean q();

   static {
      NativeMethodLookup.lookup(ld.class, 1269);
   }
}
