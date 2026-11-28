package pulse;

import aethereal.NativeMethodLookup;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Elytra Swap",
   b = "Автоматически меняет нагрудник на элитры при падении",
   c = kz.UTILITIES,
   d = "Меняет нагрудник на элитры и обратно только по нажатию клавиши, которую нужно назначить в настройке `Кнопка свапа`. При падении модуль ничего сам не делает, несмотря на описание. Клавиша не срабатывает, пока открыт любой экран. Модуль сам открывает и закрывает инвентарь и пишет в action bar, если нет нагрудника или элитр. В креативе не работает. В чат команд не шлёт, денег не тратит."
)
public class lm extends kA {
   private final qF c;
   private boolean d;
   private int g;
   private boolean h;
   private int i;

   public lm() {
      this.compiled$init$5e8b4fb7$1367();
   }

   @EventHandler
   public native void a(cb var1);

   @EventHandler
   public native void a(cr var1);

   private native void b(int var1);

   private native Optional<Integer> q();

   private native Optional<Integer> r();

   private native boolean a(ItemStack var1);

   private native boolean s();

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lm.class, 1278);
   }
}
