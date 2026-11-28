package pulse;

import aethereal.NativeMethodLookup;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Auto Tool",
   b = "Берёт из хотбара лучший инструмент для блока, который вы ломаете",
   c = kz.UTILITIES,
   d = "Когда вы начинаете ломать блок, модуль берёт из хотбара (слоты 1–9) предмет, которым блок сломается быстрее всего, с учётом чар «Эффективность». Отпустили кнопку атаки — в руку возвращается прежний слот (`Возвращать слот`). `Не менять оружие` оставляет в руке меч, булаву и трезубец, чтобы промах по блоку в бою не сбил удар. `Беречь инструменты` не берёт инструменты, у которых прочности осталось не больше `Запас прочности`. В творческом режиме не работает, в чат ничего не пишет."
)
public class lh extends kA {
   private final qz c;
   private final qz d;
   private final qz g;
   private final qH h;
   private int i;
   private int j;

   public lh() {
      this.compiled$init$5e8b4fb2$1362();
   }

   @EventHandler
   public native void a(bQ var1);

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(cs var1);

   private native boolean a(ItemStack var1);

   private static native boolean b(ItemStack var0);

   private native void p();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lh.class, 1273);
   }
}
