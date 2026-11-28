package pulse;

import aethereal.NativeMethodLookup;
import java.util.Optional;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;

@kB(
   a = "Item Swap",
   b = "Автоматически меняет предмет в левой руке при нажатии клавиши",
   c = kz.UTILITIES,
   d = "Меняет предмет в левой руке по нажатию `Кнопка свапа`. Если в ней уже лежит предмет из `Менять с`, он заменится на `Менять на`, иначе наоборот; `Сфера` - голова игрока, `Тотем` - тотем бессмертия. Предмет из хотбара берётся сразу, из основного инвентаря переносится с короткой блокировкой ввода. Если нужного предмета нет, выводится «Не найден предмет для свапа!». Не работает, пока открыт любой экран. Клавишу нужно назначить самому."
)
public class lz extends kA {
   private static final int c = 2;
   private final qG d;
   private final qG g;
   private final qF h;
   private boolean i;
   private boolean j;
   private int k;
   private int l;
   private boolean m;
   private int n;
   private int o;
   private String p;
   private int q;
   private int r;
   private int s;

   public lz() {
      this.compiled$init$5e8b4fc4$1388();
   }

   @EventHandler
   public native void a(cb var1);

   @EventHandler
   public native void a(cr var1);

   @EventHandler
   public native void a(bZ var1);

   private native void r();

   private native boolean a(String var1);

   private native Optional<Integer> b(Predicate<ItemStack> var1);

   @Override
   public native void e();

   @Override
   public native void f();

   static {
      NativeMethodLookup.lookup(lz.class, 1301);
   }
}
