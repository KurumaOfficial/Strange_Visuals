package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Auto Eat",
   b = "Автоматически ест еду при указанном голоде",
   c = kz.UTILITIES,
   d = "В режиме `Еда` модуль ищет съедобное в первых девяти слотах хотбара, когда голод ниже порога, берёт его в руку и ест, а после возвращает прежний предмет и вашу кнопку использования. В режиме `Команда` в чат отправляется `/feed`, по одному разу, пока голод не восстановится; команду меняет настройка `Команда`. Порог задаётся настройкой `Кушать, если голод меньше`. Итог команды решает сервер."
)
public class la extends kA {
   private final qG c;
   private final qD d;
   private final qH g;
   private boolean h;
   private int i;
   private boolean j;
   private boolean k;

   public la() {
      this.compiled$init$5e8b4fab$1354();
   }

   @EventHandler
   public native void a(cr var1);

   private native boolean a(ItemStack var1);

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(la.class, 1265);
   }
}
