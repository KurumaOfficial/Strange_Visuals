package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;

@kB(
   a = "Fake Player",
   b = "Спавнит фейк-игрока для тестирования",
   c = kz.UTILITIES,
   d = "Спавнит рядом с вами фейк-игрока для тестирования. Включить его в режимах КТ и PVP нельзя: в чат выводится сообщение о запрете. Модуль выключается сам при смене мира или сервера, а при выключении фейк-игрок убирается. Других настроек в модуле нет."
)
public class lY extends kA {
   private final lZ c;
   private final lX d;

   public lY() {
      this.compiled$init$5e8b4fa3$1424();
   }

   @Override
   public native void a(boolean var1);

   @Override
   public native void e();

   @Override
   public native void f();

   @EventHandler
   private native void a(bP var1);

   @EventHandler
   private native void a(cs var1);

   public native boolean a(Entity var1);

   static {
      NativeMethodLookup.lookup(lY.class, 1335);
   }
}
